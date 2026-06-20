package com.app.pharma_scan.scan.presentation.viewmodels;

import com.app.pharma_scan.scan.domain.repository.ScanRepository;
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
public final class ScanViewModel_Factory implements Factory<ScanViewModel> {
  private final Provider<ScanRepository> scanRepositoryProvider;

  public ScanViewModel_Factory(Provider<ScanRepository> scanRepositoryProvider) {
    this.scanRepositoryProvider = scanRepositoryProvider;
  }

  @Override
  public ScanViewModel get() {
    return newInstance(scanRepositoryProvider.get());
  }

  public static ScanViewModel_Factory create(Provider<ScanRepository> scanRepositoryProvider) {
    return new ScanViewModel_Factory(scanRepositoryProvider);
  }

  public static ScanViewModel newInstance(ScanRepository scanRepository) {
    return new ScanViewModel(scanRepository);
  }
}
