package br.edu.utfpr.representante.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import br.edu.utfpr.representante.model.Cidade;
import br.edu.utfpr.representante.model.Cliente;
import br.edu.utfpr.representante.model.Visita;

// O banco de dados do Room, com as 3 tabelas
@Database(entities = {Cidade.class, Cliente.class, Visita.class},
        version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract CidadeDao cidadeDao();
    public abstract ClienteDao clienteDao();
    public abstract VisitaDao visitaDao();

    private static AppDatabase instancia;

    // Só cria o banco uma vez (Singleton)
    public static synchronized AppDatabase getInstance(Context context) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "representante.db").build();
        }
        return instancia;
    }
}
