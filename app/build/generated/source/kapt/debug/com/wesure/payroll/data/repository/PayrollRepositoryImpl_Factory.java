package com.wesure.payroll.data.repository;

import com.wesure.payroll.data.local.PayrollDao;
import com.wesure.payroll.data.remote.PayrollApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class PayrollRepositoryImpl_Factory implements Factory<PayrollRepositoryImpl> {
  private final Provider<PayrollDao> daoProvider;

  private final Provider<PayrollApi> apiProvider;

  public PayrollRepositoryImpl_Factory(Provider<PayrollDao> daoProvider,
      Provider<PayrollApi> apiProvider) {
    this.daoProvider = daoProvider;
    this.apiProvider = apiProvider;
  }

  @Override
  public PayrollRepositoryImpl get() {
    return newInstance(daoProvider.get(), apiProvider.get());
  }

  public static PayrollRepositoryImpl_Factory create(Provider<PayrollDao> daoProvider,
      Provider<PayrollApi> apiProvider) {
    return new PayrollRepositoryImpl_Factory(daoProvider, apiProvider);
  }

  public static PayrollRepositoryImpl newInstance(PayrollDao dao, PayrollApi api) {
    return new PayrollRepositoryImpl(dao, api);
  }
}
