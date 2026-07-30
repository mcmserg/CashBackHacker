package ru.netology.service;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CashbackHackServiceTest {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldReturnRemainForAmountLessThanBoundary() {
        int amount = 300;
        int expected = 700;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnRemainForAmountEqualToBoundary() {
        int amount = 1000;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnRemainForAmountGreaterThanBoundary() {
        int amount = 1250;
        int expected = 750;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnRemainForAmountExactlyMultipleOfBoundary() {
        int amount = 2000;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnRemainForAmountWithZero() {
        int amount = 0;
        int expected = 1000;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnRemainForLargeAmount() {
        int amount = 8765;
        int expected = 235;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnBoundaryMinusOneWhenAmountIsBoundaryMinusOne() {
        int amount = 999;
        int expected = 1;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnBoundaryMinusOneWhenAmountIsBoundaryPlusOne() {
        int amount = 1001;
        int expected = 999;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnCorrectRemainForVariousAmounts() {
        assertEquals(500, service.remain(500));
        assertEquals(400, service.remain(600));
        assertEquals(100, service.remain(900));
        assertEquals(900, service.remain(1100));
        assertEquals(500, service.remain(1500));
        assertEquals(1, service.remain(1999));
    }

    @Test
    public void shouldReturnBoundaryForAmountJustBelowBoundary() {
        int amount = 998;
        int expected = 2;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnBoundaryMinusRemainderForAmountJustAboveBoundary() {
        int amount = 1002;
        int expected = 998;

        int actual = service.remain(amount);

        assertEquals(expected, actual);
    }

//    @Test
//    public void shouldReturnRemainderForAmountWithDifferentValues() {
//        assertEquals(500, service.remain(1500));
//        assertEquals(750, service.remain(1250));
//        assertEquals(250, service.remain(1750));
//        assertEquals(0, service.remain(2000));
//    }
    @Test
    public void shouldReturnZeroWhenAmountIsMultipleOfBoundary() {
        int amount = 1000;
        int expected = 0; // Ожидаем 0, так как кэшбэк уже накоплен

        int actual = service.remain(amount);

        assertEquals(expected, actual);
}

}