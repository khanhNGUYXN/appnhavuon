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
public final class GetLatestTelemetryUseCase_Factory implements Factory<GetLatestTelemetryUseCase> {
  private final Provider<ThingsBoardRepository> repositoryProvider;

  public GetLatestTelemetryUseCase_Factory(Provider<ThingsBoardRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetLatestTelemetryUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetLatestTelemetryUseCase_Factory create(
      Provider<ThingsBoardRepository> repositoryProvider) {
    return new GetLatestTelemetryUseCase_Factory(repositoryProvider);
  }

  public static GetLatestTelemetryUseCase newInstance(ThingsBoardRepository repository) {
    return new GetLatestTelemetryUseCase(repository);
  }
}
