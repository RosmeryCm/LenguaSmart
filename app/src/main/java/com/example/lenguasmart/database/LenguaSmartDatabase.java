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
        version = 3,
        exportSchema = false
)
public abstract class LenguaSmartDatabase extends RoomDatabase {

    private static volatile LenguaSmartDatabase INSTANCE;

    public abstract UsuarioDao usuarioDao();

    public abstract ProgresoDao progresoDao();

    static final Migration MIGRATION_1_2 =
            new Migration(1, 2) {

                @Override
                public void migrate(SupportSQLiteDatabase database) {

                    database.execSQL(
                            "CREATE TABLE IF NOT EXISTS `progresos` (" +
                                    "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                                    "`usuarioId` INTEGER NOT NULL, " +
                                    "`unidadId` INTEGER NOT NULL, " +
                                    "`nombreUnidad` TEXT, " +
                                    "`porcentaje` INTEGER NOT NULL, " +
                                    "`completado` INTEGER NOT NULL)"
                    );

                    database.execSQL(
                            "CREATE UNIQUE INDEX IF NOT EXISTS " +
                                    "`index_progresos_usuarioId_unidadId` " +
                                    "ON `progresos` (`usuarioId`, `unidadId`)"
                    );
                }
            };

    static final Migration MIGRATION_2_3 =
            new Migration(2, 3) {

                @Override
                public void migrate(SupportSQLiteDatabase database) {

                    database.execSQL(
                            "ALTER TABLE progresos RENAME TO progresos_antiguos"
                    );

                    database.execSQL(
                            "CREATE TABLE IF NOT EXISTS `progresos` (" +
                                    "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                                    "`usuarioId` INTEGER NOT NULL, " +
                                    "`unidad` TEXT, " +
                                    "`dificultad` TEXT, " +
                                    "`necesitaRepetir` INTEGER NOT NULL, " +
                                    "`fecha` TEXT)"
                    );

                    database.execSQL(
                            "INSERT INTO progresos " +
                                    "(id, usuarioId, unidad, dificultad, necesitaRepetir, fecha) " +
                                    "SELECT id, usuarioId, nombreUnidad, " +
                                    "'No registrada', 0, 'Fecha no disponible' " +
                                    "FROM progresos_antiguos"
                    );

                    database.execSQL(
                            "DROP TABLE progresos_antiguos"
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
                            .addMigrations(
                                    MIGRATION_1_2,
                                    MIGRATION_2_3
                            )
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}
