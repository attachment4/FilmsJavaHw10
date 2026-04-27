package ru.netology.qa;

public class PosterManager {
    private String[] movies = new String[0];
    private int limit;

    // Конструктор по умолчанию (лимит 5)
    public PosterManager() {
        this.limit = 5;
    }

    // Конструктор с заданным лимитом
    public PosterManager(int limit) {
        this.limit = limit;
    }

    // Добавление нового фильма
    public void add(String movie) {
        String[] tmp = new String[movies.length + 1];
        for (int i = 0; i < movies.length; i++) {
            tmp[i] = movies[i];
        }
        tmp[tmp.length - 1] = movie;
        movies = tmp;
    }

    // Вывод всех фильмов в порядке добавления
    public String[] findAll() {
        return movies;
    }

    public String[] findLast() {
        int resultLength;
        if (movies.length < limit) {
            resultLength = movies.length;
        } else {
            resultLength = limit;
        }

        String[] result = new String[resultLength];
        for (int i = 0; i < resultLength; i++) {
            // Наполняем массив в обратном порядке:
            // Берем элементы с конца основного массива 'movies'
            result[i] = movies[movies.length - 1 - i];
        }
        return result;
    }
}
