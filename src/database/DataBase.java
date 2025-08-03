package database;

import entity.Produto;

import java.util.Map;
import java.util.HashMap;

public class DataBase {
    private static final DataBase instance = new DataBase();

    private DataBase() {};

    public static DataBase getInstance() {
        return instance;
    }

    Map<String, Produto> db = new HashMap<>();

    public Map<String, Produto> getDataBase() {
        return db;
    }
}
