# Payroll Management (Android / Kotlin)

A simplified payroll management app: create payrolls, attach employees to
them, and review a wage/tax summary. Built with Kotlin and Jetpack Compose.

## How to Run

1. **Requirements**: Android Studio Koala (2024.1.1) or newer, JDK 17.
2. Clone the repo and open it in Android Studio (`File > Open`, select the
   project root).
3. Let Gradle sync (it will pull dependencies from Google/Maven Central —
   no other setup or API keys are required, since the backend is fully
   mocked).
4. Run the `app` configuration on an emulator or device (min SDK 24).
5. To run unit tests: `./gradlew test`, or right-click
   `PayrollTest.kt` in Android Studio.

There is no backend to stand up and no environment variables to configure —
the app is self-contained.

## Architecture

**Pattern**: MVVM + Repository, with a small domain layer for business rules.

```
ui/            Jetpack Compose screens + ViewModels (one package per screen)
data/model/    Plain domain models (Employee, Payroll) — hold the tax logic
data/local/    Room database, DAO, entities (source of truth for the UI)
data/remote/   PayrollApi interface + MockPayrollApi (simulated network)
data/repository/  Mediates between local + remote, exposes Flow to the UI
di/            Hilt modules wiring it all together
```

**Key decisions:**

- **Network abstraction, fully mocked.** `PayrollApi` is a plain suspend-fun
  interface (`fetchPayrolls`, `createPayroll`) returning `Result<T>`.
  `MockPayrollApi` is the only implementation, simulating latency with a
  short `delay()` and seeding the sample payroll from the spec. Because the
  repository depends only on the interface, a real Retrofit/Ktor client
  could be swapped in later without touching the UI or database code.

- **Offline-first via Room as the single source of truth.** The UI never
  reads directly from the network layer. `PayrollListScreen` and
  `PayrollDetailScreen` observe `Flow`s coming out of Room. Creating a
  payroll writes to Room first (so it's visible immediately, online or
  not), then makes a best-effort call to the mock API — any failure there
  is swallowed since the local write already succeeded. This is what makes
  the app fully usable offline: there is no code path where the UI is
  blocked on connectivity.

- **Tax logic lives in the domain model**, not the ViewModel or UI:
  `Employee.taxes` and `Employee.netTotal` are computed properties
  implementing the rule (5% tax if wages > 1000 and not exempt).
  `Payroll.totalWages/totalTaxes/totalNet` aggregate from the same source,
  so there's a single place to change the tax rule and one thing to unit
  test (see `PayrollTest.kt`, which asserts against the exact numbers from
  the spec's example).

- **Hilt** for DI (`AppModule` provides Room/DB, `BindingsModule` binds the
  API and repository interfaces to their implementations), keeping
  ViewModels and the repository unaware of concrete implementations.

- **Jetpack Compose + Navigation Compose** for the three screens (List →
  Create / List → Detail), each with its own `HiltViewModel` scoped to the
  navigation entry.

## What I'd improve with more time

- **Validation & UX polish**: inline error messages for invalid wage input
  (currently the Save button is just disabled), currency-aware input
  formatting, and a confirmation/undo on employee removal.
- **Editing existing payrolls**: right now payrolls are create-only; adding
  edit/delete would mean extending the repository and detail screen.
- **Proper sync strategy**: replace the "fire and forget" remote call in
  `createPayroll` with a durable outbox (e.g. WorkManager) that retries
  when connectivity returns, plus a `syncStatus` field per payroll so the
  UI can show "pending sync" state.
- **Currency handling**: wages are stored as `Double`; for real money I'd
  switch to a fixed-point/`BigDecimal` representation to avoid floating
  point rounding issues at scale.
- **Testing**: add ViewModel-level tests (state transitions in
  `CreatePayrollViewModel`) and a Room in-memory DB test for the DAO/
  repository, in addition to the existing domain-level `PayrollTest`.
- **Multi-module split**: for a larger app, I'd split `data`, `domain`, and
  `ui` into separate Gradle modules to enforce the dependency direction and
  speed up incremental builds.
