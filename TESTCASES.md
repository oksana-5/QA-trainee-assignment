# Тест-кейсы для проверки API микросервиса

## 1. Сохранить объявление POST <https://qa-internship.avito.com/api/1/item>

### 1. Передать валидные данные

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:

1. Отправить POST запрос https://qa-internship.avito.com/api/1/item с валидными данными в теле запроса
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Постусловия:

1. Удалить объявление: отправить DELETE запрос
https://qa-internship.avito.com/api/2/item/:id
   (в id передать id созданного объявления)

#### Ожидаемый результат:
1. Код и статус ответа 200 OK
2. Тело ответа соответствует структуре

{

\"id\": \"string\",

\"sellerId\": 0,

\"name\": \"string\",

\"price\": 0,

\"createdAt\": \"string\",

\"statistics\": {

\"likes\": 0,

\"viewCount\": 0,

\"contacts\": 0

}

}

3. Значения параметров в теле ответа соответствуют значениям параметров в
запросе

4. Media type: application/json

### 2. Не передавать тело запроса

#### Шаги выполнения:

1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item> c пустым телом запроса
2. Проверить код и статус ответа 
3. Проверить тело ответа 
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 3. Передать тело запроса без sellerID

#### Тестовые данные:

Тело запроса:

{

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без sellerID)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 4. Передать тело запроса без name

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(Передать тело запроса без name)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 5. Передать тело запроса без price

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без price)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 6. Передать тело запроса без statistics

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без statistics)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 7. Передать тело запроса без likes

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без likes)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
1. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 8. Передать тело запроса без viewCount

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без viewCount)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 9. Передать тело запроса без contacts

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса без contacts)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 10. Передать тело запроса с пустым значением name

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с пустым значением name)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 11. Передать тело запроса с пустым значением statistics

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с пустым значением statistics)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 12.Передать тело запроса с параметром sellerID некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": \"123\",

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром sellerID некорректного типа данных
(строка))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 13. Передать тело запроса с параметром name некорректного типа данных (целое число)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": 123,

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(Передать тело запроса с параметром name некорректного типа данных (целое
число))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 14. Передать тело запроса с параметром price некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": \"9900\",

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром price некорректного типа данных
(строка))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 15. Передать тело запроса с параметром statistics некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": \[

\"likes\",

\"viewCount\",

\"contacts\"

\]

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром statistics некорректного типа данных
(строка))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 16. Передать тело запроса с параметром likes некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": \"21\",

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром likes некорректного типа данных
(строка))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 17. Передать тело запроса с параметром viewCount некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": \"11\",

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром viewCount некорректного типа данных
(строка))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 18. Передать тело запроса с параметром contacts некорректного типа данных (строка)

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": \"43\"

}

}

#### Шаги выполнения:

1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с параметром contacts некорректного типа данных
(строка))

2. Проверить код и статус ответа

3. Проверить тело ответа

4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 19. Передать тело запроса с числом \> int в параметре sellerID

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123456789012,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(Передать тело запроса с числом \> int в параметре sellerID)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 20. Передать тело запроса с числом \> int в параметре price

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 123456789012,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с числом \> int в параметре price)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 21. Передать тело запроса с числом \> int в параметре likes

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 123456789012,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с числом \> int в параметре likes)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 22. Передать тело запроса с числом \> int в параметре viewCount

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 123456789012,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с числом \> int в параметре viewCount)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 23. Передать тело запроса с числом \> int в параметре contacts

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 123456789012

}

}

#### Шаги выполнения:

1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с числом \> int в параметре contacts)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 24. Передать тело запроса с отрицательным числом в параметре sellerID

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": -437658,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (передать тело запроса с отрицательным числом в параметре sellerID)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 25. Передать тело запроса с отрицательным числом в параметре price

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": -123,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(передать тело запроса с отрицательным числом в параметре price)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 26. Передать тело запроса с отрицательным числом в параметре likes

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": -12,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(передать тело запроса с отрицательным числом в параметре likes)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 27. Передать тело запроса с отрицательным числом в параметре viewCount

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": -12,

\"contacts\": 43

}

}

#### Шаги выполнения:

1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (передать тело запроса с отрицательным числом в параметре viewCount)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа
#### Ожидаемый результат:
1. Код и статус ответа 400 Bad request
2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

### 28. Передать тело запроса с отрицательным числом в параметре contacts

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": -12

}

}

#### Шаги выполнения:

1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
(передать тело запроса с отрицательным числом в параметре contacts)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

## 2. Получить объявление по идентификатору GET
https://qa-internship.avito.com/api/1/item/:id**

### 29. Передать существующий id

#### Предусловия:

1. Создать объявление: отправить POST запрос
<https://qa-internship.avito.com/api/1/item>
   
Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:

1. Отправить GET запрос https://qa-internship.avito.com/api/1/item/:id
(в id передать id созданного объявления)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Постусловия:

1. Удалить объявление: отправить DELETE запрос
https://qa-internship.avito.com /api/2/item/:id
   (в id передать id созданного объявления)

#### Ожидаемый результат:

1. Код и статус ответа 200 OK

2. Тело ответа соответствует структуре

\[

{

\"id\": \"string\",

\"sellerId\": 0,

\"name\": \"string\",

\"price\": 0,

\"createdAt\": \"string\",

\"statistics\": {

\"likes\": 0,

\"viewCount\": 0,

\"contacts\": 0

}

}

\]

3. Media type: application/json

### 30. Передать несуществующий id

#### Шаги выполнения:

1. Отправить GET запрос https://qa-internship.avito.com/api/1/item/:id
   (в id передать несуществующий id)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

## 3. Получить все объявления пользователя GET
https://qa-internship.avito.com/api/1/:sellerID/item

### 31. Передать существующий sellerID

#### Предусловия:

1. Создать объявление: отправить POST запрос
https://qa-internship.avito.com/api/1/item


Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}
#### Шаги выполнения:

1. Отправить GET запрос
https://qa-internship.avito.com/api/1/:sellerID/item
   (в sellerID передать sellerID созданного объявления)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Постусловия:

1. Удалить объявление: отправить DELETE запрос
https://qa-internship.avito.com /api/2/item/:id (в id передать id созданного объявления)

#### Ожидаемый результат:

1. Код и статус ответа 200 OK

2. Тело ответа соответствует структуре

[

{

\"id\": \"string\",

\"sellerId\": 0,

\"name\": \"string\",

\"price\": 0,

\"createdAt\": \"string\",

\"statistics\": {

\"likes\": 0,

\"viewCount\": 0,

\"contacts\": 0

}

}

\]

3. Media type: application/json

### 32. Передать несуществующий sellerID

#### Шаги выполнения:

1. Отправить GET запрос
https://qa-internship.avito.com/api/1/:sellerID/item (в sellerID передать несуществующий id (587346))
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json

## 4. Получить статистику по объявлению GET
https://qa-internship.avito.com/api/1/statistic/:id

### 33. Передать существующий id

#### Предусловия:

1. Создать объявление: отправить POST запрос
https://qa-internship.avito.com/api/1/item


Тело запроса:

{

\"sellerID\": 123,

\"name\": \"testItem\",

\"price\": 9900,

\"statistics\": {

\"likes\": 21,

\"viewCount\": 11,

\"contacts\": 43

}

}

#### Шаги выполнения:

1. Отправить GET запрос https://qa-internship.avito.com/api/1/statistic/:id (в id передать id созданного объявления)
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Постусловия:

1. Удалить объявление: отправить DELETE запрос
https://qa-internship.avito.com/api/2/item/:id (в id передать id созданного объявления)

#### Ожидаемый результат:

1. Код и статус ответа 200 OK

2. Тело ответа соответствует структуре

[

{

\"likes\": 0,

\"viewCount\": 0,

\"contacts\": 0

}

\]

3. Media type: application/json

### 34. Передать несуществующий id

#### Шаги выполнения:

1. Отправить GET запрос https://qa-internship.avito.com/api/1/statistic/:id с несуществующим id
2. Проверить код и статус ответа
3. Проверить тело ответа
4. Проверить заголовки ответа

#### Ожидаемый результат:

1. Код и статус ответа 400 Bad request

2. Тело ответа соответствует структуре

{

\"result\": {

\"message\": \"string\",

\"messages\": {

\"additionalProp1\": \"string\",

\"additionalProp2\": \"string\",

\"additionalProp3\": \"string\"

}

},

\"status\": \"string\"

}

3. Media type: application/json
