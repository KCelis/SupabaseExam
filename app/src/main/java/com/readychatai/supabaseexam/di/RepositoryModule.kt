package com.readychatai.supabaseexam.di

import com.readychatai.supabaseexam.data.repository.AuthRepositoryImpl
import com.readychatai.supabaseexam.data.repository.TaskRepositoryImpl
import com.readychatai.supabaseexam.domain.repository.AuthRepository
import com.readychatai.supabaseexam.domain.repository.TaskRepository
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
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository
}
