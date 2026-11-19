package com.example.lenguasmart.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(
        entities = {
                UsuarioEntity.class,
                ProgresoEntity.class
        },
        version = 1,
        exportSchema = false
)
public abstract class LenguaSmartDatabase extends RoomDatabase {

    private static volatile LenguaSmartDatabase INSTANCE;

    public abstract UsuarioDao usuarioDao();

    public abstract ProgresoDao progresoDao();

    public static LenguaSmartDatabase getDatabase(Context context) {

        if (INSTANCE == null) {

            synchronized (LenguaSmartDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            LenguaSmartDatabase.class,
                            "lenguasmart_database"
                    ).build();
                }
            }
        }

        return INSTANCE;
    }
}
