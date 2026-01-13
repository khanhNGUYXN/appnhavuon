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
public final class GetDeviceByIdUseCase_Factory implements Factory<GetDeviceByIdUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public GetDeviceByIdUseCase_Factory(Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetDeviceByIdUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetDeviceByIdUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new GetDeviceByIdUseCase_Factory(repositoryProvider);
  }

  public static GetDeviceByIdUseCase newInstance(ThingsBoardRepository repository) {
    return new GetDeviceByIdUseCase(repository);
  }
}
