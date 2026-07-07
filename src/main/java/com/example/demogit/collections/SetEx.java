package com.example.demogit.collections;

import java.util.HashSet;
import java.util.Set;


//Set хранит: только уникальные значения /без порядка (HashSet)
//Используй, когда: нужны уникальные значения, важна проверка contains()
//нужно убрать дубликаты ---

public class SetEx {
    Set<String> roles = new HashSet<String>(); //(CREATE)
    roles.add("ADMIN");
    roles.add("USER");
    roles.add("ADMIN"); //Второй "A" не добавится.
    System.out.println(roles);

    //Проверка (READ)
    roles.contains("A");

    //UPDATE в Set обычно:
    roles.remove("ADMIN"); //DELETE
    roles.add("SUPER_ADMIN");

    //Проверка на пустоту
    roles.isEmpty();
    //Получение размера
    roles.size();

    //Часто на проектах удалить дубликаты
    Set<String> list = Set.of("A", "A", "B");

    Set<String> unique = new HashSet<>(list);
}

//Типичные примеры
//Роли пользователя
//Set<Role> roles;
//Permissions
//Set<String> permissions;

//Уникальные ID
//Set<Long> processedIds;

//Почему Set удобен
//set.contains(id)
//быстро работает.

//Частый кейс в микросервисах
//Защита от дублей Kafka
//if (processedEvents.contains(eventId)) {
//    return;
//}
