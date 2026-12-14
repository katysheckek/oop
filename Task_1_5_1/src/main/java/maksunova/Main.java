package maksunova;

import maksunova.md.Table;
import maksunova.md.Text;

import java.util.Random;

/**
 *
 */
public class Main {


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
     *
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(buildTable(new Random()).serialize());
    }
}