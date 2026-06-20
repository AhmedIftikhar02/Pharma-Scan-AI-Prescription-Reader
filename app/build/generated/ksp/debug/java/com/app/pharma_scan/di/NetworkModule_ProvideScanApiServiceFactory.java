package com.app.pharma_scan.di;

import com.app.pharma_scan.scan.data.remote.ScanApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
    "KotlinInternalInJava",
    "cast"
})
public final class NetworkModule_ProvideScanApiServiceFactory implements Factory<ScanApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideScanApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public ScanApiService get() {
    return provideScanApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideScanApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideScanApiServiceFactory(retrofitProvider);
  }

  public static ScanApiService provideScanApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideScanApiService(retrofit));
  }
}
