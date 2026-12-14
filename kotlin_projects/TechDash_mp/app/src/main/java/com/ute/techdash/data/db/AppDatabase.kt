package com.ute.techdash.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [TareaEntity::class, TareaFts::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tareasDao(): TareasDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE tareas ADD COLUMN fechaVencimiento INTEGER")
                crearIndiceFts(database)
            }
        }

        private val INDICES_CALLBACK = object : RoomDatabase.Callback() {
            override fun onCreate(database: SupportSQLiteDatabase) {
                crearIndiceFts(database)
            }
        }

        private fun crearIndiceFts(database: SupportSQLiteDatabase) {
            database.execSQL(
                "CREATE VIRTUAL TABLE IF NOT EXISTS tareas_fts USING FTS4(titulo, descripcion, content='tareas')"
            )
            database.execSQL(
                "CREATE TRIGGER IF NOT EXISTS tareas_fts_insert AFTER INSERT ON tareas BEGIN " +
                    "INSERT INTO tareas_fts(rowid, titulo, descripcion) VALUES (new.id, new.titulo, new.descripcion); END"
            )
            database.execSQL(
                "CREATE TRIGGER IF NOT EXISTS tareas_fts_delete AFTER DELETE ON tareas BEGIN " +
                    "INSERT INTO tareas_fts(tareas_fts, rowid, titulo, descripcion) VALUES ('delete', old.id, old.titulo, old.descripcion); END"
            )
            database.execSQL(
                "CREATE TRIGGER IF NOT EXISTS tareas_fts_update AFTER UPDATE ON tareas BEGIN " +
                    "INSERT INTO tareas_fts(tareas_fts, rowid, titulo, descripcion) VALUES ('delete', old.id, old.titulo, old.descripcion); " +
                    "INSERT INTO tareas_fts(rowid, titulo, descripcion) VALUES (new.id, new.titulo, new.descripcion); END"
            )
        }

        @Volatile
        private var instancia: AppDatabase? = null

        fun obtener(context: Context): AppDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "techdash.db"
                ).addMigrations(MIGRATION_1_2)
                    .addCallback(INDICES_CALLBACK)
                    .build().also { instancia = it }
            }
    }
}
