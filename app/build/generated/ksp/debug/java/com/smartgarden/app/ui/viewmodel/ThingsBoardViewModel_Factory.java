package com.smartgarden.app.ui.viewmodel;

import com.smartgarden.app.domain.usecase.thingsboard.DeleteThingsBoardDeviceUseCase;
import com.smartgarden.app.domain.usecase.thingsboard.GetThingsBoardDevicesUseCase;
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
public final class ThingsBoardViewModel_Factory implements Factory<ThingsBoardViewModel> {
  private final Provider<GetThingsBoardDevicesUseCase> getDevicesUseCaseProvider;

  private final Provider<DeleteThingsBoardDeviceUseCase> deleteDeviceUseCaseProvider;

  public ThingsBoardViewModel_Factory(
      Provider<GetThingsBoardDevicesUseCase> getDevicesUseCaseProvider,
      Provider<DeleteThingsBoardDeviceUseCase> deleteDeviceUseCaseProvider) {
    this.getDevicesUseCaseProvider = getDevicesUseCaseProvider;
    this.deleteDeviceUseCaseProvider = deleteDeviceUseCaseProvider;
  }

  @Override
  public ThingsBoardViewModel get() {
    return newInstance(getDevicesUseCaseProvider.get(), deleteDeviceUseCaseProvider.get());
  }

  public static ThingsBoardViewModel_Factory create(
      Provider<GetThingsBoardDevicesUseCase> getDevicesUseCaseProvider,
      Provider<DeleteThingsBoardDeviceUseCase> deleteDeviceUseCaseProvider) {
    return new ThingsBoardViewModel_Factory(getDevicesUseCaseProvider, deleteDeviceUseCaseProvider);
  }

  public static ThingsBoardViewModel newInstance(GetThingsBoardDevicesUseCase getDevicesUseCase,
      DeleteThingsBoardDeviceUseCase deleteDeviceUseCase) {
    return new ThingsBoardViewModel(getDevicesUseCase, deleteDeviceUseCase);
  }
}
