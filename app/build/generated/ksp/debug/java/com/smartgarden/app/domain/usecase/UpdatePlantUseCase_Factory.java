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
public final class UpdatePlantUseCase_Factory implements Factory<UpdatePlantUseCase> {
  private final Provider<PlantRepository> repositoryProvider;

  public UpdatePlantUseCase_Factory(Provider<PlantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UpdatePlantUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static UpdatePlantUseCase_Factory create(Provider<PlantRepository> repositoryProvider) {
    return new UpdatePlantUseCase_Factory(repositoryProvider);
  }

  public static UpdatePlantUseCase newInstance(PlantRepository repository) {
    return new UpdatePlantUseCase(repository);
  }
}
