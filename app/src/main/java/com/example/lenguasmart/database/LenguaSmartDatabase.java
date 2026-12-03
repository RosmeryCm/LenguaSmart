package com.example.lenguasmart.database;

import android.content.Context;
import android.database.Cursor;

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
        version = 5,
        exportSchema = false
)
public abstract class LenguaSmartDatabase extends RoomDatabase {

    private static volatile LenguaSmartDatabase INSTANCE;

    public abstract UsuarioDao usuarioDao();

    public abstract ProgresoDao progresoDao();


    static final Migration MIGRATION_1_2 =
            new Migration(1, 2) {

                @Override
                public void migrate(SupportSQLiteDatabase db) {

                    db.execSQL(
                            "CREATE UNIQUE INDEX IF NOT EXISTS " +
                                    "`index_usuarios_correo` " +
                                    "ON `usuarios` (`correo`)"
                    );
                }
            };


    static final Migration MIGRATION_2_3 =
            new Migration(2, 3) {

                @Override
                public void migrate(SupportSQLiteDatabase db) {

                    asegurarColumnas(db);
                }
            };

    static final Migration MIGRATION_3_4 =
            new Migration(3, 4) {

                @Override
                public void migrate(SupportSQLiteDatabase db) {

                    asegurarColumnas(db);

                    copiarColumnaAnterior(
                            db,
                            "contrasenaHash",
                            "passwordHash"
                    );

                    copiarColumnaAnterior(
                            db,
                            "contrasenaSalt",
                            "passwordSalt"
                    );
                }
            };

    static final Migration MIGRATION_4_5 =
            new Migration(4, 5) {

                @Override
                public void migrate(SupportSQLiteDatabase db) {

                    asegurarColumnas(db);
                    reconstruirTablaUsuarios(db);
                }
            };

    private static void asegurarColumnas(
            SupportSQLiteDatabase db) {

        agregarColumnaSiNoExiste(
                db,
                "usuarios",
                "passwordHash",
                "TEXT DEFAULT ''"
        );

        agregarColumnaSiNoExiste(
                db,
                "usuarios",
                "passwordSalt",
                "TEXT DEFAULT ''"
        );

        agregarColumnaSiNoExiste(
                db,
                "progresos",
                "puntuacion",
                "INTEGER NOT NULL DEFAULT 0"
        );

        agregarColumnaSiNoExiste(
                db,
                "progresos",
                "totalPreguntas",
                "INTEGER NOT NULL DEFAULT 0"
        );
    }


    private static void agregarColumnaSiNoExiste(
            SupportSQLiteDatabase db,
            String tabla,
            String columna,
            String definicion) {

        if (!existeColumna(db, tabla, columna)) {

            db.execSQL(
                    "ALTER TABLE `" + tabla +
                            "` ADD COLUMN `" + columna +
                            "` " + definicion
            );
        }
    }

    private static boolean existeColumna(
            SupportSQLiteDatabase db,
            String tabla,
            String columna) {

        Cursor cursor = db.query(
                "PRAGMA table_info(`" + tabla + "`)"
        );

        try {

            int indice = cursor.getColumnIndex("name");

            while (cursor.moveToNext()) {

                if (columna.equals(
                        cursor.getString(indice))) {

                    return true;
                }
            }

            return false;

        } finally {

            cursor.close();
        }
    }


    private static void copiarColumnaAnterior(
            SupportSQLiteDatabase db,
            String columnaAnterior,
            String columnaNueva) {

        if (existeColumna(
                db,
                "usuarios",
                columnaAnterior
        )) {

            db.execSQL(
                    "UPDATE usuarios SET `" +
                            columnaNueva + "` = `" +
                            columnaAnterior + "` " +
                            "WHERE (`" + columnaNueva +
                            "` IS NULL OR `" + columnaNueva +
                            "` = '') " +
                            "AND `" + columnaAnterior +
                            "` IS NOT NULL"
            );
        }
    }

    private static void reconstruirTablaUsuarios(
            SupportSQLiteDatabase db) {

        String hashAnterior =
                existeColumna(
                        db,
                        "usuarios",
                        "contrasenaHash"
                )
                        ? "COALESCE(NULLIF(passwordHash, ''), " +
                        "NULLIF(contrasenaHash, ''), '')"
                        : "COALESCE(passwordHash, '')";

        String saltAnterior =
                existeColumna(
                        db,
                        "usuarios",
                        "contrasenaSalt"
                )
                        ? "COALESCE(NULLIF(passwordSalt, ''), " +
                        "NULLIF(contrasenaSalt, ''), '')"
                        : "COALESCE(passwordSalt, '')";

        db.execSQL(
                "DROP INDEX IF EXISTS `index_usuarios_correo`"
        );

        db.execSQL(
                "DROP TABLE IF EXISTS `usuarios_nuevo`"
        );

        db.execSQL(
                "CREATE TABLE `usuarios_nuevo` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`nombre` TEXT, " +
                        "`correo` TEXT, " +
                        "`passwordHash` TEXT DEFAULT '', " +
                        "`passwordSalt` TEXT DEFAULT '')"
        );

        db.execSQL(
                "INSERT INTO `usuarios_nuevo` " +
                        "(`id`, `nombre`, `correo`, " +
                        "`passwordHash`, `passwordSalt`) " +
                        "SELECT `id`, `nombre`, `correo`, " +
                        hashAnterior + ", " +
                        saltAnterior +
                        " FROM `usuarios`"
        );

        db.execSQL(
                "DROP TABLE `usuarios`"
        );

        db.execSQL(
                "ALTER TABLE `usuarios_nuevo` " +
                        "RENAME TO `usuarios`"
        );

        db.execSQL(
                "CREATE UNIQUE INDEX IF NOT EXISTS " +
                        "`index_usuarios_correo` " +
                        "ON `usuarios` (`correo`)"
        );
    }

    public static LenguaSmartDatabase getDatabase(
            Context context) {

        if (INSTANCE == null) {

            synchronized (
                    LenguaSmartDatabase.class
            ) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    LenguaSmartDatabase.class,
                                    "lenguasmart_database"
                            )

                            .addMigrations(
                                    MIGRATION_1_2,
                                    MIGRATION_2_3,
                                    MIGRATION_3_4,
                                    MIGRATION_4_5
                            )

                            .build();
                }
            }
        }

        return INSTANCE;
    }
}
