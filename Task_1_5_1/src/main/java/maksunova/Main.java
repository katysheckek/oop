package maksunova;

import java.util.Random;
import maksunova.md.Table;
import maksunova.md.Text;

/**
 * Пример вывода таблицы Markdown.
 */
public class Main {
    /**
     * Создаёт экземпляр демонстрационной программы.
     */
    public Main() {
    }

    /**
     * Создаёт таблицу из пяти чисел, выделяя значения больше пяти.
     *
     * @param random источник случайных чисел
     * @return таблица с заголовком и пятью строками данных
     */
    public static Table buildTable(Random random) {
        Table.Builder tableBuilder = new Table.Builder()
                .withCenterings(Table.CENT_RIGHT, Table.CENT_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");

        for (int i = 1; i <= 5; i++) {
            final var value = (int) (random.nextDouble() * 10);
            if (value > 5) {
                tableBuilder.addRow(i, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i, value);
            }
        }

        // Выход | Index | Random |
        //       | -----:| ------ |
        //       | 1 | **8** |
        //       | 2 | 2 |
        //       | 3 | 3 |
        //       | 4 | **6** |
        //       | 5 | 3 |
        return tableBuilder.build();
    }

    /**
     * Печатает таблицу случайных чисел в формате Markdown.
     *
     * @param args аргументы командной строки, не используются
     */
    public static void main(String[] args) {
        System.out.println(buildTable(new Random()).serialize());
    }
}
