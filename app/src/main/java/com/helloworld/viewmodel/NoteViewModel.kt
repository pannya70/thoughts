package com.helloworld.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.helloworld.data.Note
import com.helloworld.data.NoteDatabase
import com.helloworld.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: NoteRepository
    
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()
    
    private val _currentNoteContent = MutableStateFlow("")
    val currentNoteContent: StateFlow<String> = _currentNoteContent.asStateFlow()
    
    private val _editingNoteId = MutableStateFlow<Long?>(null)
    val editingNoteId: StateFlow<Long?> = _editingNoteId.asStateFlow()
    
    private val _showNoteList = MutableStateFlow(false)
    val showNoteList: StateFlow<Boolean> = _showNoteList.asStateFlow()
    
    init {
        val noteDao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)
        
        viewModelScope.launch {
            repository.getAllNotes().collect { notesList ->
                _notes.value = notesList
            }
        }
    }
    
    fun updateNoteContent(content: String) {
        _currentNoteContent.value = content
    }
    
    fun saveNote() {
        viewModelScope.launch {
            val content = _currentNoteContent.value.trim()
            if (content.isEmpty()) return@launch
            
            val editingId = _editingNoteId.value
            if (editingId != null) {
                val existingNote = repository.getNoteById(editingId)
                existingNote?.let {
                    repository.updateNote(
                        it.copy(
                            content = content,
                            updatedAt = System.currentTimeMillis()
                        )
                    )
                }
                _editingNoteId.value = null
            } else {
                repository.insertNote(
                    Note(
                        content = content,
                        createdAt = System.currentTimeMillis(),
                        updatedAt = System.currentTimeMillis()
                    )
                )
            }
            
            _currentNoteContent.value = ""
        }
    }
    
    fun editNote(note: Note) {
        _editingNoteId.value = note.id
        _currentNoteContent.value = note.content
        _showNoteList.value = false
    }
    
    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
    
    fun deleteNotes(noteIds: Set<Long>) {
        viewModelScope.launch {
            noteIds.forEach { id ->
                val note = repository.getNoteById(id)
                note?.let { repository.deleteNote(it) }
            }
        }
    }
    
    fun cancelEdit() {
        _editingNoteId.value = null
        _currentNoteContent.value = ""
    }
    
    fun toggleNoteList() {
        _showNoteList.value = !_showNoteList.value
        if (_showNoteList.value) {
            cancelEdit()
        }
    }
}
