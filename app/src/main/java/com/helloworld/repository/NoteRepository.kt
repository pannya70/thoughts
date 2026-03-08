package com.helloworld.repository

import com.helloworld.data.Note
import com.helloworld.data.NoteDao
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {
    
    fun getAllNotes(): Flow<List<Note>> {
        return noteDao.getAllNotes()
    }
    
    suspend fun getNoteById(id: Long): Note? {
        return noteDao.getNoteById(id)
    }
    
    suspend fun insertNote(note: Note): Long {
        return noteDao.insertNote(note)
    }
    
    suspend fun updateNote(note: Note) {
        noteDao.updateNote(note)
    }
    
    suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }
    
    suspend fun deleteNoteById(id: Long) {
        noteDao.deleteNoteById(id)
    }
}
