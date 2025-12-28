package com.nagrat.dao;

public class DatabaseConfiguration {
    protected static final String url = "jdbc:mariadb://localhost:3306/fitlife?user=fitlife&password=fitlifeAdm!n";
    protected static final String[] tables = { "users", "workouts" };
}
