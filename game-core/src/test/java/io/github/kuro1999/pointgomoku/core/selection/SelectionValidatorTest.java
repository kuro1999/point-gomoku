package io.github.kuro1999.pointgomoku.core.selection;

import io.github.kuro1999.pointgomoku.core.board.Board;
import io.github.kuro1999.pointgomoku.core.board.Position;
import io.github.kuro1999.pointgomoku.core.board.Stone;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class SelectionValidatorTest {

    private final Board board = new Board(19);
    private final SelectionValidator validator = new SelectionValidator(3);

    private final List<Position> validPositions = List.of(
            new Position(2, 1),
            new Position(2, 2),
            new Position(2, 3)
    );



    @Test
    void shouldAcceptCorrectSelection(){
        assertEquals(SelectionResult.VALID,validator.validate(board,validPositions));
    }

    @Test
    void shouldRejectTooFewPositions(){
        List<Position> wrongCount = List.of(
                new Position(2, 1),
                new Position(2, 2)
        );
        assertEquals(SelectionResult.WRONG_COUNT,validator.validate(board,wrongCount));
    }

    @Test
    void shouldRejectTooManyPositions(){
        List<Position> tooMany = List.of(
                new Position(2, 1),
                new Position(2, 2),
                new Position(2, 3),
                new Position(2,4)
        );
        assertEquals(SelectionResult.WRONG_COUNT,validator.validate(board,tooMany));
    }

    @Test
    void shouldRejectEmptySelection(){
        List<Position> empty = List.of();
        assertEquals(SelectionResult.WRONG_COUNT,validator.validate(board,empty));
    }

    @Test
    void shouldRejectDuplicatePositions(){
        List<Position> duplicates = List.of(
                new Position(2, 1),
                new Position(2, 2),
                new Position(2, 1)
        );
        assertEquals(SelectionResult.DUPLICATE_POSITION,validator.validate(board,duplicates));
    }

    @Test
    void shouldRejectNullPosition(){
        List<Position> nullPosition = Arrays.asList(
                new Position(2, 1),
                null,
                new Position(2, 3)
        );
        assertEquals(SelectionResult.NULL_POSITION,validator.validate(board,nullPosition));
    }

    @Test
    void shouldRejectNullBoard(){
        assertThrows(NullPointerException.class, ()->validator.validate(null,validPositions));
    }

    @Test
    void shouldRejectNullSelection(){
        assertThrows(NullPointerException.class,()->validator.validate(board,null));

    }


    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void shouldRejectInvalidRequiredCount(int requiredCount) {
        assertThrows(IllegalArgumentException.class,()->new SelectionValidator(requiredCount));
    }


    @ParameterizedTest
    @CsvSource({
            "-1, 1",
            "1, -1",
            "19, 1",
            "1, 19"
    })
    void shouldRejectPositionOutsideBoard(int row, int col) {
        List<Position> positions = List.of(
                new Position(2, 1),
                new Position(2, 2),
                new Position(row, col)
        );

        assertEquals(SelectionResult.OUTSIDE_BOARD,
                validator.validate(board, positions));
    }

    @ParameterizedTest
    @EnumSource(value = Stone.class, names = {"BLACK", "WHITE"})
    void shouldRejectOccupiedPosition(Stone stone) {
        board.placeStone(validPositions.get(1), stone);

        assertEquals(SelectionResult.OCCUPIED_POSITION,
                validator.validate(board, validPositions));
    }

    @Test
    void shouldAcceptSelectionAtBoardBoundary() {
        List<Position> positions = List.of(
                new Position(18, 16),
                new Position(18, 17),
                new Position(18, 18)
        );

        assertEquals(SelectionResult.VALID,
                validator.validate(board, positions));
    }

    @Test
    void shouldPrioritizeOutsideBoardOverOccupiedPosition() {
        board.placeStone(new Position(2, 1), Stone.BLACK);

        List<Position> positions = List.of(
                new Position(2, 1),
                new Position(2, 2),
                new Position(2, -1)
        );

        assertEquals(SelectionResult.OUTSIDE_BOARD,
                validator.validate(board, positions));
    }


    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 0",
            "1, 1",
            "1, -1"
    })
    void shouldAcceptConsecutiveSelectionInAnyDirection(int rowStep, int colStep) {
        List<Position> positions = List.of(
                new Position(5, 5),
                new Position(5 + rowStep, 5 + colStep),
                new Position(5 + 2 * rowStep, 5 + 2 * colStep)
        );

        assertEquals(SelectionResult.VALID, validator.validate(board, positions));
    }


    @ParameterizedTest
    @CsvSource({
            "0, 1, 2",
            "0, 2, 1",
            "1, 0, 2",
            "1, 2, 0",
            "2, 0, 1",
            "2, 1, 0"
    })
    void shouldAcceptSelectionRegardlessOfOrder(int first, int second, int third) {
        List<Position> positions = List.of(
                validPositions.get(first),
                validPositions.get(second),
                validPositions.get(third)
        );

        assertEquals(SelectionResult.VALID,
                validator.validate(board, positions));
    }


    @ParameterizedTest
    @CsvSource({
            "1, 1, 1, 2, 2, 2",
            "1, 1, 2, 2, 1, 3",
            "1, 1, 2, 3, 3, 5"
    })
    void shouldRejectNonAlignedPositions(
            int row1, int col1,
            int row2, int col2,
            int row3, int col3) {

        List<Position> positions = List.of(
                new Position(row1, col1),
                new Position(row2, col2),
                new Position(row3, col3)
        );

        assertEquals(SelectionResult.NOT_ALIGNED,
                validator.validate(board, positions));
    }


    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 0",
            "1, 1",
            "1, -1"
    })
    void shouldRejectNonConsecutivePositions(int rowStep, int colStep) {
        List<Position> positions = List.of(
                new Position(5, 5),
                new Position(5 + rowStep, 5 + colStep),
                new Position(5 + 3 * rowStep, 5 + 3 * colStep)
        );

        assertEquals(SelectionResult.NOT_CONSECUTIVE,
                validator.validate(board, positions));
    }


    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5})
    void shouldAcceptCustomSelectionCount(int requiredCount) {
        SelectionValidator customValidator =
                new SelectionValidator(requiredCount);

        List<Position> positions = new ArrayList<>();

        for (int i = 0; i < requiredCount; i++) {
            positions.add(new Position(5, i));
        }

        assertEquals(SelectionResult.VALID,
                customValidator.validate(board, positions));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 5})
    void shouldRejectWrongCustomSelectionCount(int requiredCount) {
        SelectionValidator customValidator =
                new SelectionValidator(requiredCount);

        assertEquals(SelectionResult.WRONG_COUNT,
                customValidator.validate(board, validPositions));
    }

    @Test
    void shouldRejectNonConsecutiveCustomSelection() {
        SelectionValidator customValidator =
                new SelectionValidator(5);

        List<Position> positions = List.of(
                new Position(2, 1),
                new Position(2, 2),
                new Position(2, 3),
                new Position(2, 4),
                new Position(2, 6)
        );

        assertEquals(SelectionResult.NOT_CONSECUTIVE,
                customValidator.validate(board, positions));
    }


    @Test
    void shouldNotModifyBoardOrSelection() {
        Position existingStone = new Position(0, 0);
        board.placeStone(existingStone, Stone.BLACK);

        List<Position> positions = new ArrayList<>(List.of(
                new Position(2, 3),
                new Position(2, 1),
                new Position(2, 2)
        ));

        List<Position> originalPositions = List.copyOf(positions);

        assertEquals(SelectionResult.VALID,
                validator.validate(board, positions));

        assertEquals(originalPositions, positions);

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Position position = new Position(row, col);

                Stone expected = position.equals(existingStone)
                        ? Stone.BLACK
                        : Stone.EMPTY;

                assertEquals(expected, board.getStone(position));
            }
        }
    }

}