# Баг-репорты
## Endpoint POST <https://qa-internship.avito.com/api/1/item>
### Б1. Некорректная структура ответа 
CreateAdTest.createAdSuccessfulTest

#### Приоритет:
High

#### Тестовые данные:

Тело запроса:

{

\"sellerID\": 111111,

\"name\": \"111\",

\"price\": 111,

\"statistics\": {

\"likes\": 11,

\"viewCount\": 11,

\"contacts\": 11

}

}

#### Шаги воспроизведения:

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

#### Фактический результат:
Тело  ответа соответствует структуре

{
"status": "Сохранили объявление - 20e70936-8aae-4052-a291-2d19f245868b"
}

### Б2. Возможно передать в полях типа int числа больше int
CreateAdTest.createAdWithNumberGreaterThanIntInSellerId
CreateAdTest.createAdWithNumberGreaterThanIntInPrice
CreateAdTest.createAdWithNumberGreaterThanIntInLikes
CreateAdTest.createAdWithNumberGreaterThanIntInViewCount
CreateAdTest.createAdWithNumberGreaterThanIntInContacts

#### Приоритет:
Medium

#### Тестовые данные (для проверки поля price):

Тело запроса:

{

\"sellerID\": 111111,

\"name\": \"test\",

\"price\": 123456789012,

\"statistics\": {

\"likes\": 10,

\"viewCount\": 20,

\"contacts\": 10

}

}

#### Шаги воспроизведения:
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

#### Фактический результат:
1. Код и статус ответа 200 OK
2. Тело ответа соответствует структуре

   {
   "status": "Сохранили объявление - 20e70936-8aae-4052-a291-2d19f245868b"
   }

### Б3. Возможно передать в полях типа int отрицательные числа
CreateAdWithNegativeNumberInIntFieldTest.createAdWithNegativeNumberInIntFieldTest

#### Приоритет:
High

#### Тестовые данные (для проверки поля price):

Тело запроса:

{

\"sellerID\": 111111,

\"name\": \"111\",

\"price\": -111,

\"statistics\": {

\"likes\": 11,

\"viewCount\": 111,

\"contacts\": 11

}

}

#### Шаги воспроизведения:
1. Отправить POST запрос <https://qa-internship.avito.com/api/1/item>
   (Передать тело запроса с отрицательным числом в параметре price)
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

#### Фактический результат:
1. Код и статус ответа 200 OK
2. Тело ответа соответствует структуре

   {
   "status": "Сохранили объявление - 20e70936-8aae-4052-a291-2d19f245868b"
   }

### Тесты, заблокированные для проверки из-за бага Б1
GetAdByIdTest.getAdByIdSuccessfulTest
GetAdStatisticsTest.getAdStatisticsSuccessfulTest
GetAllUserAdsTest.getAllUserAdsSuccessfulTest

## Endpoint GET https://qa-internship.avito.com/api/1/:sellerID/item
### Б4. Некорректная структура ответа 

#### Приоритет:
High

#### Шаги воспроизведения:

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

#### Фактический результат:

Код и статус ответа 200 OK
