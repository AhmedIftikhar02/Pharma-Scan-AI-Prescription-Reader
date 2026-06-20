package com.app.pharma_scan.scan.data.repository;

import com.app.pharma_scan.core.network.NetworkMonitor;
import com.app.pharma_scan.scan.data.remote.ScanApiService;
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
    "KotlinInternalInJava",
    "cast"
})
public final class ScanRepositoryImpl_Factory implements Factory<ScanRepositoryImpl> {
  private final Provider<ScanApiService> apiProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public ScanRepositoryImpl_Factory(Provider<ScanApiService> apiProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    this.apiProvider = apiProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public ScanRepositoryImpl get() {
    return newInstance(apiProvider.get(), networkMonitorProvider.get());
  }

  public static ScanRepositoryImpl_Factory create(Provider<ScanApiService> apiProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new ScanRepositoryImpl_Factory(apiProvider, networkMonitorProvider);
  }

  public static ScanRepositoryImpl newInstance(ScanApiService api, NetworkMonitor networkMonitor) {
    return new ScanRepositoryImpl(api, networkMonitor);
  }
}
