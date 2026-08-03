package com.wesure.payroll.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class MockPayrollApi_Factory implements Factory<MockPayrollApi> {
  @Override
  public MockPayrollApi get() {
    return newInstance();
  }

  public static MockPayrollApi_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MockPayrollApi newInstance() {
    return new MockPayrollApi();
  }

  private static final class InstanceHolder {
    private static final MockPayrollApi_Factory INSTANCE = new MockPayrollApi_Factory();
  }
}
