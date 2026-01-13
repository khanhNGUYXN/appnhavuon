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
public final class CreateThingsBoardDeviceUseCase_Factory implements Factory<CreateThingsBoardDeviceUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public CreateThingsBoardDeviceUseCase_Factory(
      Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CreateThingsBoardDeviceUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CreateThingsBoardDeviceUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new CreateThingsBoardDeviceUseCase_Factory(repositoryProvider);
  }

  public static CreateThingsBoardDeviceUseCase newInstance(ThingsBoardRepository repository) {
    return new CreateThingsBoardDeviceUseCase(repository);
  }
}
