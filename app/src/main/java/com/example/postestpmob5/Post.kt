package com.example.postestpmob5.data
//2300018005_M. Agung Pratama
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "post")
data class Post(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "username")
    val username: String,

    @ColumnInfo(name = "caption")
    val caption: String,

    @ColumnInfo(name = "imageUri")
    val imageUri: String
)
