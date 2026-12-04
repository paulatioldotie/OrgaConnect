package com.pauloleary.orgaconnect.database

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room3.ColumnTypeConverter
import kotlin.time.Instant
import java.time.LocalDate
import kotlin.time.ExperimentalTime

class DateConverters {

    @ColumnTypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @ColumnTypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let { LocalDate.parse(it) }
    }

    @OptIn(ExperimentalTime::class)
    @RequiresApi(Build.VERSION_CODES.O)
    @ColumnTypeConverter
    fun fromInstant(value: Instant?): Long? {
        return value?.toEpochMilliseconds()
    }

    @OptIn(ExperimentalTime::class)
    @RequiresApi(Build.VERSION_CODES.O)
    @ColumnTypeConverter
    fun toInstant(value: Long?): Instant? =
        value?.let { Instant.fromEpochMilliseconds(it) }
}