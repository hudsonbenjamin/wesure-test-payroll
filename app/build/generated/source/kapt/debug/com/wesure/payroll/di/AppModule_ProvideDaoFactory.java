package com.wesure.payroll.di;

import com.wesure.payroll.data.local.PayrollDao;
import com.wesure.payroll.data.local.PayrollDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideDaoFactory implements Factory<PayrollDao> {
  private final Provider<PayrollDatabase> databaseProvider;

  public AppModule_ProvideDaoFactory(Provider<PayrollDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PayrollDao get() {
    return provideDao(databaseProvider.get());
  }

  public static AppModule_ProvideDaoFactory create(Provider<PayrollDatabase> databaseProvider) {
    return new AppModule_ProvideDaoFactory(databaseProvider);
  }

  public static PayrollDao provideDao(PayrollDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDao(database));
  }
}
