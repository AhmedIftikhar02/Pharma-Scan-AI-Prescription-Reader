package com.app.pharma_scan.di

import com.app.pharma_scan.scan.data.repository.ScanRepositoryImpl
import com.app.pharma_scan.scan.domain.repository.ScanRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindScanRepository(
        impl: ScanRepositoryImpl
    ): ScanRepository
}