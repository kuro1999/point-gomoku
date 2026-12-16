package io.github.kuro1999.pointgomoku.core.board;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    void shouldStoreBoardSize() {
        Board board = new Board(19);
        assertEquals(19,board.getSize());
    }

    @Test
    void shouldRejectZeroSize(){
        assertThrows(IllegalArgumentException.class , () -> new Board(0));
    }

    @Test
    void shouldRejectNegativeSize(){
        assertThrows(IllegalArgumentException.class , () -> new Board(-5));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 19, 25})
    void shouldInitializeAllCellsAsEmpty(int size) {
        Board board = new Board(size);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Position position = new Position(row, col);

                assertEquals(Stone.EMPTY, board.getStone(position),
                        "Cell should be empty at " + position);
            }
        }
    }


    @ParameterizedTest
    @CsvSource({
            "9, 9",
            "0, 0",
            "0, 18",
            "18, 0",
            "18, 18"
    })
    void shouldReturnTrueForInsidePositions(int row, int col) {
        Board board = new Board(19);
        Position position = new Position(row, col);

        assertTrue(board.isInside(position),
                "Position should be inside: " + position);
    }

    @ParameterizedTest
    @CsvSource({
            "-1, 9",
            "9, -1",
            "19, 9",
            "9, 19",
            "-1, -1",
            "19, 19"
    })
    void shouldReturnFalseForOutsidePositions(int row, int col) {
        Board board = new Board(19);
        Position position = new Position(row, col);

        assertFalse(board.isInside(position),
                "Position should be outside: " + position);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 19, 25})
    void shouldRespectDifferentBoardSizes(int size) {
        Board board = new Board(size);

        assertTrue(board.isInside(new Position(0, 0)));
        assertTrue(board.isInside(new Position(size - 1, size - 1)));

        assertFalse(board.isInside(new Position(size, 0)));
        assertFalse(board.isInside(new Position(0, size)));
    }

    @Test
    void shouldRejectNullPosition() {
        Board board = new Board(19);

        assertThrows(NullPointerException.class,
                () -> board.isInside(null));
    }

    @ParameterizedTest
    @CsvSource({
            "-1,9",
            "9,-1",
            "19,9",
            "9,19"
    })
    void shouldRejectReadingOutsidePositions(int row, int col){
        Board board = new Board(19);
        assertThrows(IndexOutOfBoundsException.class, ()-> board.getStone(new Position(row,col)));
    }

    @Test
    void shouldRejectReadingNullPosition(){
        Board board = new Board(19);
        assertThrows(NullPointerException.class, ()-> board.getStone(null));
    }

    @Test
    void shouldReturnTrueForEmptyPosition(){
        Board board = new Board(19);
        assertTrue(board.isEmpty(new Position(0,0)));
    }

    @Test
    void shouldRejectCheckingOutsidePosition(){
        Board board = new Board(19);
        assertThrows(IndexOutOfBoundsException.class, ()-> board.isEmpty(new Position(19,19)));
    }

    @Test
    void shouldRejectCheckingNullPosition(){
        Board board = new Board(19);
        assertThrows(NullPointerException.class, ()-> board.isEmpty(null));
    }

    @ParameterizedTest
    @EnumSource(value = Stone.class, names = {"BLACK", "WHITE"})
    void shouldPlaceStoneOnEmptyPosition(Stone stone) {
        Board board = new Board(19);
        Position position = new Position(0,0);
        board.placeStone(position, stone);
        assertEquals(stone,board.getStone(position));
    }

    @ParameterizedTest
    @EnumSource(value = Stone.class, names = {"BLACK", "WHITE"})
    void shouldReturnFalseForOccupiedPosition(Stone stone){
        Board board = new Board(19);
        Position position = new Position(0,0);
        board.placeStone(position, stone);
        assertFalse(board.isEmpty(position));
    }

    @Test
    void shouldRejectPlacingStoneOnOccupiedPosition(){
        Board board = new Board(19);
        Position position = new Position(0,0);
        board.placeStone(position, Stone.BLACK);
        assertThrows(IllegalStateException.class, () -> board.placeStone(position, Stone.WHITE));
        assertEquals(Stone.BLACK, board.getStone(position));
    }

    @ParameterizedTest
    @CsvSource({
            "-1,9",
            "9,-1",
            "19,9",
            "9,19"
    })
    void shouldRejectPlacingStoneOutsideBoard(int row, int col){
        Board board = new Board(19);
        assertThrows(IndexOutOfBoundsException.class, ()-> board.placeStone(new Position(row,col),Stone.BLACK));
    }

    @Test
    void shouldRejectPlacingEmptyStone(){
        Board board = new Board(19);
        Position position = new Position(0,0);
        assertThrows(IllegalArgumentException.class,() -> board.placeStone(position, Stone.EMPTY));
    }

    @Test
    void shouldRejectNullStone(){
        Board board = new Board(19);
        Position position = new Position(0,0);
        assertThrows(NullPointerException.class,() -> board.placeStone(position, null));
    }

    @Test
    void shouldRejectPlacingStoneAtNullPosition(){
        Board board = new Board(19);
        assertThrows(NullPointerException.class,() -> board.placeStone(null, Stone.BLACK));
    }

}
