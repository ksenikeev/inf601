В реализации ILinkedList снабдить методы выбросом исключений

- pop
- add(value, position)
- get(position)
- delete(position)

Классы исключения создать самостоятельно

В тесте предусмотреть обработку исключений, на каждое вывести свое диагностическое сообщение

# Обработка ошибок

```
Throwable
├── Error                       (unchecked — JVM-level)
│   ├── OutOfMemoryError
│   ├── StackOverflowError
│   ├── VirtualMachineError
│   └── ...
└── Exception                   (checked by default)
    ├── IOException             (checked)
    ├── SQLException            (checked)
    ├── ClassNotFoundException  (checked)
    ├── ...
    └── RuntimeException        (unchecked)
        ├── NullPointerException
        ├── IllegalArgumentException
        ├── IndexOutOfBoundsException
        ├── ArithmeticException
        ├── ClassCastException
        ├── IllegalStateException
        └── ...
```

## Перехват исключения

Перехват исключения - позволяет обработать ошибку (понять что за ошибка, исправить положение, приведя программу в рабочее состояние)

```java
try {
    // блок, который потенциально может привести к ошибке - выбросить исключение (exception)
} catch (ТипИсключения e) {
    // e - локальная переменная этого блока
    // обработка исключения    
}
```

## Выброс исключения

```java
throw new КлассИсключение()
```

## Создание собственных исключений

```java
public class EmptyListException extends RuntimeException {
    public EmptyListException() {
        super();
    }

    public EmptyListException(String s) {
        super(s);
    }
}
```

