package com.focusmetrics.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.focusmetrics.data.db.dao.CategoryDao
import com.focusmetrics.data.db.dao.GoalDao
import com.focusmetrics.data.db.dao.PresetDao
import com.focusmetrics.data.db.dao.SessionDao
import com.focusmetrics.data.db.entity.CategoryEntity
import com.focusmetrics.data.db.entity.GoalEntity
import com.focusmetrics.data.db.entity.PresetEntity
import com.focusmetrics.data.db.entity.SessionEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        SessionEntity::class,
        CategoryEntity::class,
        PresetEntity::class,
        GoalEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun sessionDao(): SessionDao
    abstract fun categoryDao(): CategoryDao
    abstract fun presetDao(): PresetDao
    abstract fun goalDao(): GoalDao

    companion object {
        const val DATABASE_NAME = "focusmetrics.db"

        fun create(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
                .addCallback(PrepopulateCallback())
                .build()
        }

        private class PrepopulateCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Pre-populate default categories
                val now = System.currentTimeMillis()
                db.execSQL("""
                    INSERT INTO categories (name, color_hex, is_default, sort_order)
                    VALUES
                        ('Work',     '#3F51B5', 1, 0),
                        ('Study',    '#009688', 1, 1),
                        ('Personal', '#FF5722', 1, 2),
                        ('Exercise', '#4CAF50', 1, 3)
                """.trimIndent())

                // Pre-populate default presets (25min/5min Pomodoro, 90min/20min Deep Work)
                db.execSQL("""
                    INSERT INTO presets (name, duration_ms, break_duration_ms, is_default, sort_order)
                    VALUES
                        ('Pomodoro',  1500000, 300000,  1, 0),
                        ('Deep Work', 5400000, 1200000, 1, 1),
                        ('Custom',    3000000, 600000,  0, 2)
                """.trimIndent())
            }
        }
    }
}
