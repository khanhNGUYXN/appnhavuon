package com.smartgarden.app.ui.viewmodel;

import com.smartgarden.app.domain.usecase.AddPlantUseCase;
import com.smartgarden.app.domain.usecase.DeletePlantUseCase;
import com.smartgarden.app.domain.usecase.GetPlantByIdUseCase;
import com.smartgarden.app.domain.usecase.GetPlantsUseCase;
import com.smartgarden.app.domain.usecase.UpdatePlantUseCase;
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
public final class PlantViewModel_Factory implements Factory<PlantViewModel> {
  private final Provider<GetPlantsUseCase> getPlantsUseCaseProvider;

  private final Provider<GetPlantByIdUseCase> getPlantByIdUseCaseProvider;

  private final Provider<AddPlantUseCase> addPlantUseCaseProvider;

  private final Provider<UpdatePlantUseCase> updatePlantUseCaseProvider;

  private final Provider<DeletePlantUseCase> deletePlantUseCaseProvider;

  public PlantViewModel_Factory(Provider<GetPlantsUseCase> getPlantsUseCaseProvider,
      Provider<GetPlantByIdUseCase> getPlantByIdUseCaseProvider,
      Provider<AddPlantUseCase> addPlantUseCaseProvider,
      Provider<UpdatePlantUseCase> updatePlantUseCaseProvider,
      Provider<DeletePlantUseCase> deletePlantUseCaseProvider) {
    this.getPlantsUseCaseProvider = getPlantsUseCaseProvider;
    this.getPlantByIdUseCaseProvider = getPlantByIdUseCaseProvider;
    this.addPlantUseCaseProvider = addPlantUseCaseProvider;
    this.updatePlantUseCaseProvider = updatePlantUseCaseProvider;
    this.deletePlantUseCaseProvider = deletePlantUseCaseProvider;
  }

  @Override
  public PlantViewModel get() {
    return newInstance(getPlantsUseCaseProvider.get(), getPlantByIdUseCaseProvider.get(), addPlantUseCaseProvider.get(), updatePlantUseCaseProvider.get(), deletePlantUseCaseProvider.get());
  }

  public static PlantViewModel_Factory create(Provider<GetPlantsUseCase> getPlantsUseCaseProvider,
      Provider<GetPlantByIdUseCase> getPlantByIdUseCaseProvider,
      Provider<AddPlantUseCase> addPlantUseCaseProvider,
      Provider<UpdatePlantUseCase> updatePlantUseCaseProvider,
      Provider<DeletePlantUseCase> deletePlantUseCaseProvider) {
    return new PlantViewModel_Factory(getPlantsUseCaseProvider, getPlantByIdUseCaseProvider, addPlantUseCaseProvider, updatePlantUseCaseProvider, deletePlantUseCaseProvider);
  }

  public static PlantViewModel newInstance(GetPlantsUseCase getPlantsUseCase,
      GetPlantByIdUseCase getPlantByIdUseCase, AddPlantUseCase addPlantUseCase,
      UpdatePlantUseCase updatePlantUseCase, DeletePlantUseCase deletePlantUseCase) {
    return new PlantViewModel(getPlantsUseCase, getPlantByIdUseCase, addPlantUseCase, updatePlantUseCase, deletePlantUseCase);
  }
}
