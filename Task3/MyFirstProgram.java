class MyFirstClass {
    public static void main(String[] s) {

        // <Создание и инициализация объекта “o” типа MySecondClass>;
        MySecondClass o = new MySecondClass(10, 2);

        // System.out.println(o.<Метод, реализующий действие над числами>());
        System.out.println(o.calculate());

        // Двойной цикл для создания "таблицы" результатов
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                // o.<Метод установки значения первого числового поля>(i);
                o.setFirst(i);
                // o.<Метод установки значения второго числового поля>(j);
                o.setSecond(j);
                // System.out.print(o.<Метод, реализующий действие над числами>());
                System.out.print(o.calculate()); // Выводим результат i / j
                System.out.print(" "); // Добавляем пробел между числами
            }
            System.out.println(); // Переходим на новую строку после каждой строки таблицы
        }
    }
}

class MySecondClass {
    private int first;
    private int second;

    public MySecondClass(int first, int second) {
        this.first = first;
        this.second = second;
    }

    public int getFirst() {
        return first;
    }

    public void setFirst(int first) {
        this.first = first;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public int calculate() {

//         ВАРИАНТ 5: Остаток от деления
         if (second == 0) {
             return 0; // Защита от деления на ноль
         }
         return first % second;


    }
}