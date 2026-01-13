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
public final class DeleteThingsBoardDeviceUseCase_Factory implements Factory<DeleteThingsBoardDeviceUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public DeleteThingsBoardDeviceUseCase_Factory(
      Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DeleteThingsBoardDeviceUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static DeleteThingsBoardDeviceUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new DeleteThingsBoardDeviceUseCase_Factory(repositoryProvider);
  }

  public static DeleteThingsBoardDeviceUseCase newInstance(ThingsBoardRepository repository) {
    return new DeleteThingsBoardDeviceUseCase(repository);
  }
}
