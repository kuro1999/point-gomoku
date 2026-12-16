package io.github.kuro1999.pointgomoku.core.board;

import java.util.Arrays;
import java.util.Objects;

public class Board {

    private final int size;
    private final Stone[][] cells;

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be greater than zero: " + size);
        }
        this.size = size;
        this.cells = new Stone[this.size][this.size];
        for(int row = 0; row < this.size ;row++){
            Arrays.fill(cells[row],Stone.EMPTY);
        }
    }

    public int getSize() {
        return this.size;
    }

    public Stone getStone(Position position) {
        Objects.requireNonNull(position, "Position must not be null");
        if (!isInside(position)) {
            throw new IndexOutOfBoundsException("Position is outside the board: " + position);
        }
        return cells[position.row()][position.col()];
    }

    public boolean isInside(Position position) {
        return position.row() < this.getSize()
                && position.col() < this.getSize()
                && position.row() >= 0
                && position.col() >= 0;
    }

    public boolean isEmpty(Position position) {
        return getStone(position) == Stone.EMPTY;
    }

    public void placeStone(Position position, Stone stone) {
        Objects.requireNonNull(position, "Position must not be null");
        Objects.requireNonNull(stone, "Stone must not be null");
        if (stone == Stone.EMPTY) {
            throw new IllegalArgumentException("Cannot place an EMPTY stone");
        }
        if (isEmpty(position)) {
            cells[position.row()][position.col()] = stone;
            return;
        }
        throw new IllegalStateException(
                "Position is already occupied: " + position);
    }
}