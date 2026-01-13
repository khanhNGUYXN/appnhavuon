package com.smartgarden.app.ui.viewmodel;

import com.smartgarden.app.domain.usecase.GetPlantsUseCase;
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
public final class StatisticsViewModel_Factory implements Factory<StatisticsViewModel> {
  private final Provider<GetPlantsUseCase> getPlantsUseCaseProvider;

  public StatisticsViewModel_Factory(Provider<GetPlantsUseCase> getPlantsUseCaseProvider) {
    this.getPlantsUseCaseProvider = getPlantsUseCaseProvider;
  }

  @Override
  public StatisticsViewModel get() {
    return newInstance(getPlantsUseCaseProvider.get());
  }

  public static StatisticsViewModel_Factory create(
      Provider<GetPlantsUseCase> getPlantsUseCaseProvider) {
    return new StatisticsViewModel_Factory(getPlantsUseCaseProvider);
  }

  public static StatisticsViewModel newInstance(GetPlantsUseCase getPlantsUseCase) {
    return new StatisticsViewModel(getPlantsUseCase);
  }
}
