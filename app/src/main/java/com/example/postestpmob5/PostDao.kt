package com.example.postestpmob5.data
//2300018005_M. Agung Pratama
import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PostDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(post: Post)

    @Update
    fun update(post: Post)

    @Delete
    fun delete(post: Post)

    @Query("SELECT * FROM post ORDER BY id DESC")
    fun getAllPosts(): LiveData<List<Post>>
}
