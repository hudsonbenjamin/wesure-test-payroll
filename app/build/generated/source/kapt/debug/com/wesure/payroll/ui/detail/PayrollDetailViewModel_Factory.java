package com.wesure.payroll.ui.detail;

import androidx.lifecycle.SavedStateHandle;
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
public final class PayrollDetailViewModel_Factory implements Factory<PayrollDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<PayrollRepository> repositoryProvider;

  public PayrollDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PayrollRepository> repositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PayrollDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), repositoryProvider.get());
  }

  public static PayrollDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<PayrollRepository> repositoryProvider) {
    return new PayrollDetailViewModel_Factory(savedStateHandleProvider, repositoryProvider);
  }

  public static PayrollDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      PayrollRepository repository) {
    return new PayrollDetailViewModel(savedStateHandle, repository);
  }
}
