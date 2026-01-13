package com.smartgarden.app.data.remote.thingsboard.api;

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
    "KotlinInternalInJava"
})
public final class ThingsBoardApiModule_Factory implements Factory<ThingsBoardApiModule> {
  @Override
  public ThingsBoardApiModule get() {
    return newInstance();
  }

  public static ThingsBoardApiModule_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ThingsBoardApiModule newInstance() {
    return new ThingsBoardApiModule();
  }

  private static final class InstanceHolder {
    private static final ThingsBoardApiModule_Factory INSTANCE = new ThingsBoardApiModule_Factory();
  }
}
