package myfirstpackage;

public class MyFirstPackage {
    private int first;
    private int second;

    public MyFirstPackage(int first, int second) {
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
        // ВАРИАНТ 1: Сложение
//         return first + second;

        // ВАРИАНТ 2: Вычитание
        // return first - second;

        // ВАРИАНТ 3: Умножение
        // return first * second;

        // ВАРИАНТ 4: Целочисленное деление
/*        if (second == 0) {
            return 0; // Защита от деления на ноль
        }
        return first / second;*/

        // ВАРИАНТ 5: Остаток от деления
        // if (second == 0) {
        //     return 0; // Защита от деления на ноль
        // }
        // return first % second;

        // ВАРИАНТ 6: Минимум
        // return Math.min(first, second);

        // ВАРИАНТ 7: Максимум
        // return Math.max(first, second);

        // ВАРИАНТ 8: Битовое «И»
        return first & second;

        // ВАРИАНТ 9: Битовое «ИЛИ»
        // return first | second;

        // ВАРИАНТ 10: Битовое исключающее «ИЛИ» (XOR)
        // return first ^ second;

        // ВАРИАНТ 11: Битовый сдвиг влево
        // return first << second; // first сдвигается на second битов влево
    }
}