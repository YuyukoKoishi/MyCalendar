package com.example.mycalendar;

import org.junit.Test;
import static org.junit.Assert.*;

public class GesturesTest {
    @Test public void leftSwipeShowsNextMonth() {
        assertEquals(SwipeAction.NEXT_MONTH, Gestures.classifyMain(-150f, 0f, 400f));
    }
    @Test public void rightSwipeShowsPreviousMonth() {
        assertEquals(SwipeAction.PREV_MONTH, Gestures.classifyMain(150f, 0f, 400f));
    }
    @Test public void downSwipeOpensEditor() {
        assertEquals(SwipeAction.EDIT_NOTE, Gestures.classifyMain(0f, 140f, 400f));
    }
    @Test public void upSwipeOpensNoteList() {
        assertEquals(SwipeAction.OPEN_LIST, Gestures.classifyMain(0f, -140f, 400f));
    }
    @Test public void topAreaSwipeDoesNothing() {
        assertEquals(SwipeAction.NONE, Gestures.classifyMain(-150f, 0f, 200f));
    }
    @Test public void diagonalSwipeDoesNothing() {
        assertEquals(SwipeAction.NONE, Gestures.classifyMain(-150f, -140f, 400f));
    }
    @Test public void shortSwipeDoesNothing() {
        assertEquals(SwipeAction.NONE, Gestures.classifyMain(-50f, 0f, 400f));
    }
    @Test public void editPageUpSwipeExits() {
        assertTrue(Gestures.isEditExit(0f, -140f));
        assertFalse(Gestures.isEditExit(0f, 140f));
        assertFalse(Gestures.isEditExit(-140f, 0f));
    }
}
