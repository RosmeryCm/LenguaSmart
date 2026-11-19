package com.example.lenguasmart.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(
        entities = {
                UsuarioEntity.class,
                ProgresoEntity.class
        },
        version = 2,
        exportSchema = false
)
public abstract class LenguaSmartDatabase extends RoomDatabase {

    private static volatile LenguaSmartDatabase INSTANCE;

    public abstract UsuarioDao usuarioDao();

    public abstract ProgresoDao progresoDao();

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {

            database.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS " +
                            "`index_usuarios_correo` " +
                            "ON `usuarios` (`correo`)"
            );
        }
    };

    public static LenguaSmartDatabase getDatabase(Context context) {

        if (INSTANCE == null) {

            synchronized (LenguaSmartDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    LenguaSmartDatabase.class,
                                    "lenguasmart_database"
                            )
                            .addMigrations(MIGRATION_1_2)
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}
