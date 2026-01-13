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
public final class GetPlantsUseCase_Factory implements Factory<GetPlantsUseCase> {
  private final Provider<PlantRepository> repositoryProvider;

  public GetPlantsUseCase_Factory(Provider<PlantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetPlantsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetPlantsUseCase_Factory create(Provider<PlantRepository> repositoryProvider) {
    return new GetPlantsUseCase_Factory(repositoryProvider);
  }

  public static GetPlantsUseCase newInstance(PlantRepository repository) {
    return new GetPlantsUseCase(repository);
  }
}
