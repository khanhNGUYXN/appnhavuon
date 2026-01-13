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
public final class AddPlantUseCase_Factory implements Factory<AddPlantUseCase> {
  private final Provider<PlantRepository> repositoryProvider;

  public AddPlantUseCase_Factory(Provider<PlantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AddPlantUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static AddPlantUseCase_Factory create(Provider<PlantRepository> repositoryProvider) {
    return new AddPlantUseCase_Factory(repositoryProvider);
  }

  public static AddPlantUseCase newInstance(PlantRepository repository) {
    return new AddPlantUseCase(repository);
  }
}
