package com.smartgarden.app.domain.usecase.thingsboard;

import com.smartgarden.app.domain.repository.ThingsBoardRepository;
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
    "KotlinInternalInJava"
})
public final class UpdateThingsBoardDeviceUseCase_Factory implements Factory<UpdateThingsBoardDeviceUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public UpdateThingsBoardDeviceUseCase_Factory(
      Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UpdateThingsBoardDeviceUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static UpdateThingsBoardDeviceUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new UpdateThingsBoardDeviceUseCase_Factory(repositoryProvider);
  }

  public static UpdateThingsBoardDeviceUseCase newInstance(ThingsBoardRepository repository) {
    return new UpdateThingsBoardDeviceUseCase(repository);
  }
}
