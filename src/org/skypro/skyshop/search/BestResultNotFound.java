package org.skypro.skyshop.search;

public class BestResultNotFound extends Exception {
    public BestResultNotFound(String search) {
        super("Не найден наиболее подходящий результат для поискового запроса: \"" + search + "\"");
    }
}