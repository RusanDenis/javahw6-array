package ru.netology.stats;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatServiceTest {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        StatsService service = new StatsService();
        @Test
        void shouldCalculateSum(){
            long actual = service.sumSales(sales);
            long expected = 180;
            Assertions.assertEquals(expected,actual);
        }
        @Test
        void shouldCalculateAverage(){
            long actual = service.averageSum(sales);
            long expected = 15;
            Assertions.assertEquals(expected,actual);

        }
        @Test
        void shouldCalculateMaxSalesMonth(){
            long actual = service.maxSales(sales);
            int expected =8;
            Assertions.assertEquals(expected,actual);
        }
        @Test
        void shouldCalculateMinSalesMonth(){
            long actual =  service.minSales(sales);
            int expected =9;
            Assertions.assertEquals(expected,actual);
        }
        @Test
        void shouldCalculateLowerAverage(){
            long actual = service.lowAverageSum(sales);
            long expected =5;
            Assertions.assertEquals(expected,actual);
        }
        @Test
        void shouldCalculateUpperAverage(){
            long actual = service.maxAverageSum(sales);
            int expected = 5;
            Assertions.assertEquals(expected,actual);
        }
    }

