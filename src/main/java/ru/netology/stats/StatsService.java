package ru.netology.stats;


public class StatsService {
    public int minSales(long[] sales) {

        // минимальный месяц продаж
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    //максимальный месяц
    public int maxSales(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    public long sumSales(long[] sales) {
        long amount = 0;
        for (long sum : sales) {
            amount += sum;
        }
        return amount;

    }

    public long averageSum(long[] sales) {
        long average = sumSales(sales) / sales.length;

        return average;
    }


    public int lowAverageSum(long[] sales) {

        int countMonth = 0;
        long avgsum = averageSum(sales);
        for (long sum : sales) {
            if (sum < avgsum) {
                countMonth++;
            }
        }
        return countMonth;

    }

    public int maxAverageSum(long[] sales) {
        int countmonth = 0;
        long avgsum=averageSum(sales);
        for (long sale : sales) {
            if (sale > avgsum) {
                countmonth++;

            }

        }
        return countmonth;
    }


}














