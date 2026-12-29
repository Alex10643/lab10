Университетская информационная система (Лабораторная работа №10)

Модель и Java-реализация предметной области университета (научно-педагогический состав, факультеты, кафедры, проекты и учебные курсы).

Структура проекта

 src/university/Main.java — исходный код на Java\n
 model/university.vpp — проект Visual Paradigm со всеми UML-диаграммами
 docs/diagrams/ — экспортированные изображения UML-диаграмм
 docs/run_screenshot.png — скриншот выполнения программы

Запуск

bash
javac -d out src/university/Main.java
java -cp out university.Main

Результат выполнения


UML-диаграммы


Диаграмма классов (Class Diagram)
<img width="1902" height="814" alt="class" src="https://github.com/user-attachments/assets/1968bf53-d724-478b-b614-938a13bc686c" />


Диаграмма прецедентов (Use Case Diagram)

<img width="708" height="590" alt="use_case" src="https://github.com/user-attachments/assets/a3579d55-ae5c-492a-87cf-c7d9c8fc08ef" />


Диаграмма последовательностей (Sequence Diagram)

<img width="986" height="422" alt="sequence" src="https://github.com/user-attachments/assets/083e40b0-9227-4f58-898b-3158de23f491" />


Привязана к прецеденту «Включить сотрудника в проект» (joinProject(project, hours)).

Диаграмма деятельности (Activity Diagram)

<img width="731" height="588" alt="activity" src="https://github.com/user-attachments/assets/0f2e8f23-df59-4786-95e3-ebc3c6c49a61" />


Привязана к прецеденту «Назначить курс преподавателю» (assignCourse(course)).

Вывод программы

<img width="788" height="224" alt="run_screenshot" src="https://github.com/user-attachments/assets/b4b721fe-f036-4ee4-a294-886b03d3673d" />
