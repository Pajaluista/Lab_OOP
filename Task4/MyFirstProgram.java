import myfirstpackage.MyFirstPackage;

class MyFirstClass {
    public static void main(String[] s) {

        // <Создание и инициализация объекта “o” типа MySecondClass>;
        MyFirstPackage o = new MyFirstPackage(10, 2);
        System.out.println(o.calculate());

        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                o.setFirst(i);
                o.setSecond(j);
                System.out.print(o.calculate());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

