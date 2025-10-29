package com.google.notes.services;

import com.google.notes.models.Note;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Service
public class NoteService {

    private List<Note> notes = new ArrayList<>();
    private int id = 1;

    public Note createNote(Note note) {
        note.setId(this.id);
        this.notes.add(note);
        this.id++;
        return note;
    }

    public List<Note> getAllNotes() {
        return this.notes;
    }

    public Note getNoteById(int id) {
        if(id <= 0) {
            throw new IllegalArgumentException("Invalid id");
        }
        return this.notes.stream()
                .filter(note -> note.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Note updateNoteById(int id, Note note) {
        int index = this.getIndexById(id);
        note.setId(id);
        return this.notes.set(index, note);
    }

    public Note deleteNoteById(int id) {
        int index = this.getIndexById(id);
        return this.notes.remove(index);
    }

    private int getIndexById(int id) {
      int index = IntStream.range(0, this.notes.size())
              .filter(i -> this.notes.get(i).getId() == id)
              .findFirst()
              .orElse(-1);
      return index;
    }
}
