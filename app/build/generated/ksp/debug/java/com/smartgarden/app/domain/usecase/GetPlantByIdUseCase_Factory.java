package com.smartgarden.app.domain.usecase;

import com.smartgarden.app.domain.repository.PlantRepository;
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
public final class GetPlantByIdUseCase_Factory implements Factory<GetPlantByIdUseCase> {
  private final Provider<PlantRepository> repositoryProvider;

  public GetPlantByIdUseCase_Factory(Provider<PlantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetPlantByIdUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetPlantByIdUseCase_Factory create(Provider<PlantRepository> repositoryProvider) {
    return new GetPlantByIdUseCase_Factory(repositoryProvider);
  }

  public static GetPlantByIdUseCase newInstance(PlantRepository repository) {
    return new GetPlantByIdUseCase(repository);
  }
}
