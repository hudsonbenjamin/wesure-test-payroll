package com.wesure.payroll.ui.create;

import com.wesure.payroll.data.repository.PayrollRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CreatePayrollViewModel_Factory implements Factory<CreatePayrollViewModel> {
  private final Provider<PayrollRepository> repositoryProvider;

  public CreatePayrollViewModel_Factory(Provider<PayrollRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CreatePayrollViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CreatePayrollViewModel_Factory create(
      Provider<PayrollRepository> repositoryProvider) {
    return new CreatePayrollViewModel_Factory(repositoryProvider);
  }

  public static CreatePayrollViewModel newInstance(PayrollRepository repository) {
    return new CreatePayrollViewModel(repository);
  }
}
