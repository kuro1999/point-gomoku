package io.github.kuro1999.pointgomoku.core.selection;

public enum SelectionResult {
    VALID,
    WRONG_COUNT,
    NULL_POSITION,
    DUPLICATE_POSITION,
    OUTSIDE_BOARD,
    OCCUPIED_POSITION,
    NOT_ALIGNED,
    NOT_CONSECUTIVE
}
