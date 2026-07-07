package com.example.demogit.collections;

import java.util.HashMap;
import java.util.Map;

//Используй, когда нужен: ключ -> значение
public class MapEx {
    Map<String, Integer> map = new HashMap<>();

    Map<Long, String> users = new HashMap<>(); //CREATE
    users.put(1L, "Alex");//Добавление

    //Получение (READ)
    users.get(1L);

    //UPDATE
    users.put(1L, "John");
    //DELETE
    users.remove(1L);

    //Проверка
    users.containsKey(1L);
    users.containsValue("John");

    //Удаление
    map.remove("A");

    //Пустота
    map.isEmpty();

    //Размер
    map.size();

    //Перебор по key
    for (String key : map.keySet()) {
        System.out.println(key);
    }

    //Перебор по value
    for (Integer value : map.values()) {
        System.out.println(value);
    }

    //Перебор по entry
    for (Map.Entry<String, Integer> entry : map.entrySet()) {
        System.out.println(entry.getKey() + " " + entry.getValue());
    }

}
//Stream API
//Получить только имена
//List<String> names = users.stream()
//    .map(User::getName)
//    .toList();

//Уникальные роли / collect(toSet)
//Set<String> roles = users.stream()
//    .map(User::getRole)
//    .collect(Collectors.toSet());

//collect(toMap)
//Индексация по id
//Map<Long, User> map = users.stream()
//    .collect(Collectors.toMap(
//        User::getId,
//        Function.identity()
//    ));

//Очень популярно groupingBy
//Группировка пользователей по роли
//Map<String, List<User>> grouped =
//    users.stream()
//         .collect(Collectors.groupingBy(
//             User::getRole
//         ));

//counting
//Посчитать пользователей по ролям
//Map<String, Long> stats =
//    users.stream()
//         .collect(Collectors.groupingBy(
//             User::getRole,
//             Collectors.counting()
//         ));

//anyMatch
//Есть ли ADMIN
//boolean hasAdmin = users.stream()
//    .anyMatch(user -> user.getRole().equals("ADMIN"));

//findFirst
//User user = users.stream()
//    .filter(u -> u.getId().equals(1L))
//    .findFirst()
//    .orElseThrow();

//Типичные примеры
//Кеш
//Map<String, User> cache;

//Быстрый поиск
//Map<Long, ProductDto> productsById;

//Конфиги
//Map<String, String> properties;

//Группировка
//Map<String, List<Order>>

//Очень частый паттерн
//Индексация
//Было: List<User> users;
//Нужно быстро искать по id.
//Делают:
//Map<Long, User> usersById =
//    users.stream()
//         .collect(Collectors.toMap(
//             User::getId,
//             Function.identity()
//         ));

//--------------------- Что реально используется каждый день --------------------
//Топ Stream API:
//filter
//map
//collect
//groupingBy
//toMap
//findFirst
//anyMatch
//flatMap
//distinct
//sorted

//Что часто в микросервисах
//List
//DTO
//REST response
//Kafka batch

//Set
//permissions
//roles
//deduplication

//Map
//cache
//lookup
//indexing
//grouping
//configs

//------------------------- Очень важные методы Map -------------------------------
//Integer value = map.getOrDefault("C", 0);
//map.putIfAbsent("A", 100);
//computeIfAbsent / Очень часто в проде.

//Пример Map<String, List<String>>
//Map<String, List<String>> map = new HashMap<>();
//map.computeIfAbsent("admin", k -> new ArrayList<>())
//   .add("READ");
//получится      {
//                  "admin" -> ["READ"]
//               }

