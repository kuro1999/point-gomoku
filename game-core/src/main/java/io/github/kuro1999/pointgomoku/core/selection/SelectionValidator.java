package io.github.kuro1999.pointgomoku.core.selection;

import io.github.kuro1999.pointgomoku.core.board.Board;
import io.github.kuro1999.pointgomoku.core.board.Position;

import java.util.List;
import java.util.Objects;
import java.util.HashSet;
import java.util.Set;

public class SelectionValidator {

    private final int requiredCount;

    public SelectionValidator(int requiredCount) {
        if(requiredCount > 0){
            this.requiredCount =  requiredCount;
        }else{
            throw new IllegalArgumentException("Required position count must be positive");
        }
    }


    public SelectionResult validate(Board board, List<Position> positions) {
        Objects.requireNonNull(board, "Board must not be null");
        Objects.requireNonNull(positions, "positions must not be null");
        if(positions.size() != this.requiredCount){
            return SelectionResult.WRONG_COUNT;
        }
        for (Position position : positions) {
            if (position == null) {
                return SelectionResult.NULL_POSITION;
            }
        }
        Set<Position> uniquePositions = new HashSet<>(positions);
        if (uniquePositions.size() != positions.size()) {
            return SelectionResult.DUPLICATE_POSITION;
        }
        for (Position position : positions) {
            if (!board.isInside(position)) {
                return SelectionResult.OUTSIDE_BOARD;
            }
        }

        for (Position position : positions) {
            if (!board.isEmpty(position)) {
                return SelectionResult.OCCUPIED_POSITION;
            }
        }
        return consecutive(positions);
    }

    private boolean sameDiagonalPrimary(List<Position> positions) {
        int reference = positions.getFirst().row() - positions.getFirst().col();
        for (Position position : positions) {
            if ((position.row() - position.col()) != reference) {
                return false;
            }
        }
        return true;
    }
    private boolean sameDiagonalSecondary(List<Position> positions) {
        int reference = positions.getFirst().row() + positions.getFirst().col();
        for (Position position : positions) {
            if ((position.row() + position.col()) != reference) {
                return false;
            }
        }
        return true;
    }

    private boolean sameRow(List<Position> positions) {
        int referenceRow = positions.getFirst().row();
        for (Position position : positions) {
            if (position.row() != referenceRow) {
                return false;
            }
        }
        return true;
    }

    private boolean sameCol(List<Position> positions) {
        int referenceCol = positions.getFirst().col();
        for (Position position : positions) {
            if (position.col() != referenceCol) {
                return false;
            }
        }
        return true;
    }

    private SelectionResult consecutive(List<Position> positions){
        if(sameRow(positions) || sameDiagonalPrimary(positions) || sameDiagonalSecondary(positions)){
            int minCol = positions.getFirst().col();
            int maxCol = positions.getFirst().col();
            for (Position position : positions) {
                minCol = Math.min(minCol, position.col());
                maxCol = Math.max(maxCol, position.col());
            }
            if(maxCol - minCol == requiredCount-1){
                return SelectionResult.VALID;
            }
            return SelectionResult.NOT_CONSECUTIVE;
        } else if(sameCol(positions)) {
            int minRow = positions.getFirst().row();
            int maxRow = positions.getFirst().row();
            for (Position position : positions) {
                minRow = Math.min(minRow, position.row());
                maxRow = Math.max(maxRow, position.row());
            }
            if(maxRow - minRow == requiredCount-1){
                return SelectionResult.VALID;
            }
            return SelectionResult.NOT_CONSECUTIVE;
        }
        return SelectionResult.NOT_ALIGNED;
    }
}