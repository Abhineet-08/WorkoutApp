package com.devzone.workoutapp

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "history-table")
data class HistoryEntity(
    @PrimaryKey
    var date: String = "",
    var expression: String = ""
)
