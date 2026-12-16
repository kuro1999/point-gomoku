package io.github.kuro1999.pointgomoku.core.board;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    private static final int ROW = 1;
    private static final int COL = 2;
    int DIFFERENT_ROW = 3;
    int DIFFERENT_COL = 4;

    @Test
    void shouldStoreCoordinates(){
        Position temp = new Position(ROW, COL);
        assertEquals(ROW, temp.row());
        assertEquals(COL, temp.col());
    }

    @Test
    void shouldBeEqualWhenCoordinatesAreEqual(){
        Position temp1 = new Position(ROW, COL);
        Position temp2 = new Position(ROW, COL);
        assertEquals(temp1,temp2);
    }

    @Test
    void shouldNotBeEqualWhenRowsDiffer(){
        Position temp1 = new Position(DIFFERENT_ROW, COL);
        Position temp2 = new Position(ROW, COL);
        assertNotEquals(temp1,temp2);
    }

    @Test
    void shouldNotBeEqualWhenColumnsDiffer(){
        Position temp1 = new Position(ROW, DIFFERENT_COL);
        Position temp2 = new Position(ROW, COL);
        assertNotEquals(temp1,temp2);
    }

    @Test
    void shouldHaveSameHashCodeWhenEquals(){
        Position temp1 = new Position(ROW, COL);
        Position temp2 = new Position(ROW, COL);
        assertEquals(temp1.hashCode(),temp2.hashCode());
    }
}
