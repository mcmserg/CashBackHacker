package ru.netology.service;

import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class CashbackHackServiceTest {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldReturnRemainForAmountLessThanBoundary() {
        int amount = 300;
        int expected = 700;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnRemainForAmountEqualToBoundary() {
        int amount = 1000;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnRemainForAmountGreaterThanBoundary() {
        int amount = 1250;
        int expected = 750;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnRemainForAmountExactlyMultipleOfBoundary() {
        int amount = 2000;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnRemainForAmountWithZero() {
        int amount = 0;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnRemainForLargeAmount() {
        int amount = 8765;
        int expected = 235;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnBoundaryMinusOneWhenAmountIsBoundaryMinusOne() {
        int amount = 999;
        int expected = 1;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnBoundaryMinusOneWhenAmountIsBoundaryPlusOne() {
        int amount = 1001;
        int expected = 999;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnCorrectRemainForVariousAmounts() {
        assertEquals(service.remain(500), 500);
        assertEquals(service.remain(600), 400);
        assertEquals(service.remain(900), 100);
        assertEquals(service.remain(1100), 900);
        assertEquals(service.remain(1500), 500);
        assertEquals(service.remain(1999), 1);
    }

    @Test
    public void shouldReturnBoundaryForAmountJustBelowBoundary() {
        int amount = 998;
        int expected = 2;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnBoundaryMinusRemainderForAmountJustAboveBoundary() {
        int amount = 1002;
        int expected = 998;

        int actual = service.remain(amount);

        assertEquals(actual, expected);
    }
    @Test
    public void shouldReturnZeroWhenAmountIsMultipleOfBoundary() {
        int amount = 1000;
        int expected = 0; // Ожидаем 0, так как кэшбэк уже накоплен

        int actual = service.remain(amount);

        assertEquals(actual, expected); // actual = 1000, expected = 0 -> ТЕСТ ПАДАЕТ!
    }
}