Университетская информационная система (Лабораторная работа №10)

Модель и Java-реализация предметной области университета (научно-педагогический состав, факультеты, кафедры, проекты и учебные курсы).

Структура проекта

• src/university/Main.java — исходный код на Java
• model/university.vpp — проект Visual Paradigm со всеми UML-диаграммами
• docs/diagrams/ — экспортированные изображения UML-диаграмм
• docs/run_screenshot.png — скриншот выполнения программы

Запуск

bash
javac -d out src/university/Main.java
java -cp out university.Main
Используйте код с осторожностью.

Результат выполнения


UML-диаграммы


Диаграмма классов (Class Diagram)


Диаграмма прецедентов (Use Case Diagram)


Диаграмма последовательностей (Sequence Diagram)

Привязана к прецеденту «Включить сотрудника в проект» (joinProject(project, hours)).

Диаграмма деятельности (Activity Diagram)

Привязана к прецеденту «Назначить курс преподавателю» (assignCourse(course)).
