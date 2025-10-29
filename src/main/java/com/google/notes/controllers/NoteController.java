package com.google.notes.controllers;

import com.google.notes.models.Note;
import com.google.notes.services.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/note")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @GetMapping
    List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}")
    ResponseEntity<?> getNoteById(@PathVariable int id) {
        try {
            Note note = this.noteService.getNoteById(id);
            if (note == null) {
                return ResponseEntity
                        .status(404)
                        .body("id not found");
            }
            return ResponseEntity.ok(note);
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body("something went wrong");
        }
    }

    @PostMapping
    Note addNote(@RequestBody Note note) {
        return this.noteService.createNote(note);
    }

    @PutMapping("/{id}")
    Note updateNoteById(@PathVariable int id, @RequestBody Note note) {
        return this.noteService.updateNoteById(id, note);
    }

    @DeleteMapping("/{id}")
    Note deleteNoteById(@PathVariable int id) {
        return this.noteService.deleteNoteById(id);
    }

}
