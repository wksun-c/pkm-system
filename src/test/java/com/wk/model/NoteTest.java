package com.wk.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NoteTest {
    private Note note;
    private Tag tag;

    @BeforeEach
    void setUp() {
        note = new Note("Test Title", "Test Content");
        tag = new Tag();
        tag.setName("Important");
    }

    @Test
    void testNoteCreation() {
        assertNotNull(note.getCreatedAt());
        assertEquals("Test Title", note.getTitle());
    }

    @Test
    void testAddTag() {
        note.addTag(tag);
        assertTrue(note.getTags().contains(tag));
        assertEquals(1, note.getTags().size());
    }

    @Test
    void testInheritance() {
        TextNote textNote = new TextNote("Inheritance", "Testing inheritance");
        assertTrue(textNote instanceof Note); // 多态的体现
        assertEquals("Inheritance", textNote.getTitle()); // 继承来的方法
    }
}
