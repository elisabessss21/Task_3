# Task_3 — UI-тесты Stellar Burgers

Java 11, Maven, JUnit 5, Selenium, Page Object, RestAssured, Gson, Allure, AspectJ.

## Запуск в Chrome

Открыть pom.xml как Maven-проект в IDEA, выбрать JDK 11.

Из корневой папки проекта выполнить:

    mvn '-Dbrowser=chrome' '-Dhttps.protocols=TLSv1.2' '-Djdk.tls.client.protocols=TLSv1.2' clean test

ChromeDriver подбирается автоматически через Selenium Manager.

## Запуск в Яндекс.Браузере

Установить Яндекс.Браузер и совместимый YandexDriver.

Драйвер доступен по ссылке: https://github.com/yandex/YandexDriver/releases

Команда запуска в PowerShell:

    mvn '-Dbrowser=yandex' "-Dyandex.binary=$env:LOCALAPPDATA\Yandex\YandexBrowser\Application\browser.exe" '-Dyandex.driver=D:\Drivers\yandexdriver.exe' '-Dhttps.protocols=TLSv1.2' '-Djdk.tls.client.protocols=TLSv1.2' clean test

Пути к браузеру и драйверу необходимо указать в соответствии с локальным окружением.

## Тестовые сценарии

| Класс | Сценарии | Количество |
|---|---|---:|
| RegistrationTest | Успешная регистрация, некорректный пароль | 2 |
| LoginTest | Вход с главной страницы, через личный кабинет, регистрацию и восстановление пароля | 4 |
| ProfileNavigationTest | Переход в личный кабинет, возврат через конструктор и логотип, выход из аккаунта | 4 |
| ConstructorTest | Переход между разделами булок, соусов и начинок | 3 |

## Особенности реализации

- Используется паттерн Page Object.
- Для каждого теста создаётся отдельный экземпляр браузера.
- Используются явные ожидания Selenium.
- Тестовые пользователи подготавливаются и удаляются через API, за исключением создания пользователя