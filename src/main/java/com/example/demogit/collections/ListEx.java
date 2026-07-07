package com.example.demogit.collections;

import com.example.demogit.User;

import java.util.*;

//Используй List, когда: важен порядок, могут быть дубликаты, просто список объектов
//НЕ подходит если нужно: быстро проверять наличие / уникальность

public class ListEx {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>(); //(CREATE)
        list.add("Hello");
        list.add("World");
        System.out.println(list);

        // Получение элемента по индексу (READ)
        String value = list.get(0);
        System.out.println(value);

        // Изменение элемента (UPDATE)
        list.set(0, "John");

        // Удаление (DELETE)
        list.remove("A");
        list.remove(0);

        // Перебор элементов списка
        for (String s : list) {
            System.out.println(s);
        }

        //Проверка
        list.contains("A");

        //Проверка на пустоту
        list.isEmpty();

        //Получение размера
        list.size();
    }
}
//Stream API
//Найти взрослых filter
//List<User> adults = users.stream()
//        .filter(user -> user.getAge() >= 18)
//        .toList();

//Типичные примеры
//Список DTO
//List<UserDto> users;

//Результат поиска
//List<OrderDto> orders;

//Kafka batch
//List<Event> events;

