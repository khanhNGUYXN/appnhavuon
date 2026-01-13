package com.smartgarden.app.data.remote.thingsboard.repository;

import com.smartgarden.app.data.local.preferences.PreferencesManager;
import com.smartgarden.app.data.remote.thingsboard.api.ThingsBoardApiModule;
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
    "KotlinInternalInJava"
})
public final class ThingsBoardRepositoryImpl_Factory implements Factory<ThingsBoardRepositoryImpl> {
  private final Provider<ThingsBoardApiModule> apiModuleProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public ThingsBoardRepositoryImpl_Factory(Provider<ThingsBoardApiModule> apiModuleProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.apiModuleProvider = apiModuleProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public ThingsBoardRepositoryImpl get() {
    return newInstance(apiModuleProvider.get(), preferencesManagerProvider.get());
  }

  public static ThingsBoardRepositoryImpl_Factory create(
      Provider<ThingsBoardApiModule> apiModuleProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new ThingsBoardRepositoryImpl_Factory(apiModuleProvider, preferencesManagerProvider);
  }

  public static ThingsBoardRepositoryImpl newInstance(ThingsBoardApiModule apiModule,
      PreferencesManager preferencesManager) {
    return new ThingsBoardRepositoryImpl(apiModule, preferencesManager);
  }
}
