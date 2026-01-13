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
public final class GetThingsBoardDevicesUseCase_Factory implements Factory<GetThingsBoardDevicesUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public GetThingsBoardDevicesUseCase_Factory(Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetThingsBoardDevicesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetThingsBoardDevicesUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new GetThingsBoardDevicesUseCase_Factory(repositoryProvider);
  }

  public static GetThingsBoardDevicesUseCase newInstance(ThingsBoardRepository repository) {
    return new GetThingsBoardDevicesUseCase(repository);
  }
}
