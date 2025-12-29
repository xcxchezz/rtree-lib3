package rtree;

import java.util.List;

/**
 * Демонстрационный класс, показывающий использование библиотеки R-Tree
 */
public class MainDemo {
    public static void main(String[] args) {
        System.out.println("Демонстрация библиотеки R-Tree");
        System.out.println("==============================");

        // Создаем R-Tree с максимум 4 записями на узел
        RTree<String> tree = new RTree<>(4);

        // Вставляем некоторые пространственные данные (представляющие города или точки интереса)
        System.out.println("\nВставка точек данных:");

        // Центры городов как прямоугольники (представляющие районы)
        tree.insert(new Rectangle(0, 0, 10, 10), "Центр города");
        System.out.println("Вставлено: Центр города (0,0,10,10)");

        tree.insert(new Rectangle(20, 20, 30, 30), "Аэропорт");
        System.out.println("Вставлено: Аэропорт (20,20,30,30)");

        tree.insert(new Rectangle(5, 5, 15, 15), "Торговый район");
        System.out.println("Вставлено: Торговый район (5,5,15,15)");

        tree.insert(new Rectangle(35, 35, 45, 45), "Промышленная зона");
        System.out.println("Вставлено: Промышленная зона (35,35,45,45)");

        tree.insert(new Rectangle(12, 12, 22, 22), "Университетский кампус");
        System.out.println("Вставлено: Университетский кампус (12,12,22,22)");

        // Демонстрируем функциональность поиска
        System.out.println("\nВыполнение пространственных запросов:");

        // Поиск в центре города
        Rectangle downtownQuery = new Rectangle(0, 0, 12, 12);
        List<String> downtownResults = tree.search(downtownQuery);
        System.out.println("\nЗапрос: Район центра города (0,0,12,12)");
        System.out.println("Результаты: " + downtownResults);

        // Поиск в большой области
        Rectangle largeQuery = new Rectangle(10, 10, 40, 40);
        List<String> largeResults = tree.search(largeQuery);
        System.out.println("\nЗапрос: Большая область (10,10,40,40)");
        System.out.println("Результаты: " + largeResults);

        // Поиск в маленькой конкретной области
        Rectangle smallQuery = new Rectangle(25, 25, 27, 27);
        List<String> smallResults = tree.search(smallQuery);
        System.out.println("\nЗапрос: Маленькая область (25,25,27,27)");
        System.out.println("Результаты: " + smallResults);

        // Демонстрируем операции с прямоугольниками
        System.out.println("\nДемонстрация операций с прямоугольниками:");
        Rectangle rect1 = new Rectangle(0, 0, 10, 10);
        Rectangle rect2 = new Rectangle(5, 5, 15, 15);

        System.out.println("Прямоугольник 1: (0,0,10,10), Площадь: " + rect1.area());
        System.out.println("Прямоугольник 2: (5,5,15,15), Площадь: " + rect2.area());
        System.out.println("Rect1 пересекает Rect2: " + rect1.intersects(rect2));
        System.out.println("Rect1 содержит Rect2: " + rect1.contains(rect2));

        Rectangle combined = Rectangle.combine(rect1, rect2);
        System.out.println("Объединенный прямоугольник: (" + combined.x1 + "," + combined.y1 + "," + combined.x2 + "," + combined.y2 + "), Площадь: " + combined.area());

        System.out.println("\nДемонстрация завершена!");
    }
}
