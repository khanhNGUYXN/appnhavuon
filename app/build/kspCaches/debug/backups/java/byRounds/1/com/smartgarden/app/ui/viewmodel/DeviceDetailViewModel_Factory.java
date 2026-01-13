package com.smartgarden.app.ui.viewmodel;

import com.smartgarden.app.domain.usecase.thingsboard.GetAttributesUseCase;
import com.smartgarden.app.domain.usecase.thingsboard.GetDeviceByIdUseCase;
import com.smartgarden.app.domain.usecase.thingsboard.GetLatestTelemetryUseCase;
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
public final class DeviceDetailViewModel_Factory implements Factory<DeviceDetailViewModel> {
  private final Provider<GetDeviceByIdUseCase> getDeviceByIdUseCaseProvider;

  private final Provider<GetLatestTelemetryUseCase> getLatestTelemetryUseCaseProvider;

  private final Provider<GetAttributesUseCase> getAttributesUseCaseProvider;

  public DeviceDetailViewModel_Factory(Provider<GetDeviceByIdUseCase> getDeviceByIdUseCaseProvider,
      Provider<GetLatestTelemetryUseCase> getLatestTelemetryUseCaseProvider,
      Provider<GetAttributesUseCase> getAttributesUseCaseProvider) {
    this.getDeviceByIdUseCaseProvider = getDeviceByIdUseCaseProvider;
    this.getLatestTelemetryUseCaseProvider = getLatestTelemetryUseCaseProvider;
    this.getAttributesUseCaseProvider = getAttributesUseCaseProvider;
  }

  @Override
  public DeviceDetailViewModel get() {
    return newInstance(getDeviceByIdUseCaseProvider.get(), getLatestTelemetryUseCaseProvider.get(), getAttributesUseCaseProvider.get());
  }

  public static DeviceDetailViewModel_Factory create(
      Provider<GetDeviceByIdUseCase> getDeviceByIdUseCaseProvider,
      Provider<GetLatestTelemetryUseCase> getLatestTelemetryUseCaseProvider,
      Provider<GetAttributesUseCase> getAttributesUseCaseProvider) {
    return new DeviceDetailViewModel_Factory(getDeviceByIdUseCaseProvider, getLatestTelemetryUseCaseProvider, getAttributesUseCaseProvider);
  }

  public static DeviceDetailViewModel newInstance(GetDeviceByIdUseCase getDeviceByIdUseCase,
      GetLatestTelemetryUseCase getLatestTelemetryUseCase,
      GetAttributesUseCase getAttributesUseCase) {
    return new DeviceDetailViewModel(getDeviceByIdUseCase, getLatestTelemetryUseCase, getAttributesUseCase);
  }
}
