package com.glucodes.CareSync.di

import android.content.Context
import androidx.room.Room
import com.glucodes.CareSync.data.local.CareSyncDatabase
import com.glucodes.CareSync.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CareSyncDatabase {
        return Room.databaseBuilder(
            context,
            CareSyncDatabase::class.java,
            CareSyncDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides fun providePatientDao(db: CareSyncDatabase): PatientDao = db.patientDao()
    @Provides fun provideConsultationDao(db: CareSyncDatabase): ConsultationDao = db.consultationDao()
    @Provides fun provideSymptomEntryDao(db: CareSyncDatabase): SymptomEntryDao = db.symptomEntryDao()
    @Provides fun provideMeshSyncDao(db: CareSyncDatabase): MeshSyncDao = db.meshSyncDao()
    @Provides fun provideAlertDao(db: CareSyncDatabase): AlertDao = db.alertDao()
    @Provides fun provideMedicineDao(db: CareSyncDatabase): MedicineDao = db.medicineDao()
    @Provides fun provideConditionMedicineMappingDao(db: CareSyncDatabase): ConditionMedicineMappingDao = db.conditionMedicineMappingDao()
    @Provides fun provideDoctorRegistryDao(db: CareSyncDatabase): DoctorRegistryDao = db.doctorRegistryDao()
}
