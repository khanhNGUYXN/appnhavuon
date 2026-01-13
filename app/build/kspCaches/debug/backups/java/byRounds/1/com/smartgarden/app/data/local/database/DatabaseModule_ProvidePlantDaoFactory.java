package com.smartgarden.app.data.local.database;

import com.smartgarden.app.data.local.dao.PlantDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvidePlantDaoFactory implements Factory<PlantDao> {
  private final Provider<SmartGardenDatabase> databaseProvider;

  public DatabaseModule_ProvidePlantDaoFactory(Provider<SmartGardenDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PlantDao get() {
    return providePlantDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvidePlantDaoFactory create(
      Provider<SmartGardenDatabase> databaseProvider) {
    return new DatabaseModule_ProvidePlantDaoFactory(databaseProvider);
  }

  public static PlantDao providePlantDao(SmartGardenDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePlantDao(database));
  }
}
