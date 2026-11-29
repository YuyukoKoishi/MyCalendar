package com.example.mycalendar;

enum SwipeAction { NEXT_MONTH, PREV_MONTH, EDIT_NOTE, OPEN_LIST, NONE }

final class Gestures {
    private Gestures() {}

    static SwipeAction classifyMain(float dx, float dy, float startY) {
        if (startY <= 300f) return SwipeAction.NONE;
        if (dx < -100f && Math.abs(dx) > Math.abs(dy) * 2f) return SwipeAction.NEXT_MONTH;
        if (dx > 100f && Math.abs(dx) > Math.abs(dy) * 2f) return SwipeAction.PREV_MONTH;
        if (dy > 130f && Math.abs(dy) > Math.abs(dx) * 2f) return SwipeAction.EDIT_NOTE;
        if (dy < -130f && Math.abs(dy) > Math.abs(dx) * 2f) return SwipeAction.OPEN_LIST;
        return SwipeAction.NONE;
    }

    static boolean isEditExit(float dx, float dy) {
        return dy < -130f && Math.abs(dy) > Math.abs(dx) * 2f;
    }
}
