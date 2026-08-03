package com.wesure.payroll.ui.list;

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
public final class PayrollListViewModel_Factory implements Factory<PayrollListViewModel> {
  private final Provider<PayrollRepository> repositoryProvider;

  public PayrollListViewModel_Factory(Provider<PayrollRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PayrollListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static PayrollListViewModel_Factory create(
      Provider<PayrollRepository> repositoryProvider) {
    return new PayrollListViewModel_Factory(repositoryProvider);
  }

  public static PayrollListViewModel newInstance(PayrollRepository repository) {
    return new PayrollListViewModel(repository);
  }
}
