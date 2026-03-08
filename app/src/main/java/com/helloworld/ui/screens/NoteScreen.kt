package com.helloworld.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import kotlinx.coroutines.delay
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.helloworld.ui.components.NoteCard
import com.helloworld.ui.components.doubleTapDetector
import com.helloworld.viewmodel.NoteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteScreen(
    viewModel: NoteViewModel,
    onThemeChange: (Boolean) -> Unit,
    onFontChange: (String) -> Unit
) {
    val notes by viewModel.notes.collectAsState()
    val currentContent by viewModel.currentNoteContent.collectAsState()
    val showNoteList by viewModel.showNoteList.collectAsState()
    val editingNoteId by viewModel.editingNoteId.collectAsState()

    BackHandler(enabled = showNoteList) {
        viewModel.toggleNoteList()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .doubleTapDetector(onDoubleTap = { viewModel.toggleNoteList() })
    ) {
        AnimatedContent(
            targetState = showNoteList,
            transitionSpec = {
                fadeIn(animationSpec = tween(300)) togetherWith
                        fadeOut(animationSpec = tween(300))
            },
            label = "screen_transition"
        ) { isShowingList ->
            if (isShowingList) {
                NoteListView(
                    notes = notes,
                    onEditNote = { viewModel.editNote(it) },
                    onDeleteNotes = { viewModel.deleteNotes(it) },
                    onThemeChange = onThemeChange,
                    onFontChange = onFontChange,
                    onBack = { viewModel.toggleNoteList() }
                )
            } else {
                NoteCreateView(
                    content = currentContent,
                    onContentChange = { viewModel.updateNoteContent(it) },
                    onSave = { viewModel.saveNote() },
                    isEditing = editingNoteId != null,
                    onCancelEdit = { viewModel.cancelEdit() }
                )
            }
        }
    }
}

@Composable
fun NoteCreateView(
    content: String,
    onContentChange: (String) -> Unit,
    onSave: () -> Unit,
    isEditing: Boolean,
    onCancelEdit: () -> Unit
) {
    val density = LocalDensity.current
    var swipeStartY by remember { mutableStateOf(0f) }
    var isSaving by remember { mutableStateOf(false) }
    var showSavedMessage by remember { mutableStateOf(false) }
    
    LaunchedEffect(isSaving) {
        if (isSaving) {
            kotlinx.coroutines.delay(800) // Fade out duration (longer fade)
            showSavedMessage = true
            kotlinx.coroutines.delay(1500) // Show "Saved" message
            showSavedMessage = false
            isSaving = false
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectVerticalDragGestures(
                    onDragStart = { offset ->
                        swipeStartY = offset.y
                    },
                    onDragEnd = {
                        // Reset on drag end
                    }
                ) { _, dragAmount ->
                    val threshold = with(density) { 100.dp.toPx() }
                    if (dragAmount < -threshold && content.isNotBlank() && !isSaving) {
                        isSaving = true
                        onSave()
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxHeight()
                .padding(horizontal = 32.dp, vertical = 48.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = !isSaving && !showSavedMessage,
                enter = fadeIn(animationSpec = tween(800)),
                exit = fadeOut(animationSpec = tween(800))
            ) {
                TextField(
                    value = content,
                    onValueChange = onContentChange,
                    enabled = !isSaving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 200.dp),
                    placeholder = {
                        Text(
                            text = "Your thought...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        textAlign = TextAlign.Center
                    ),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                        unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                        disabledContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                        focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                        unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                        disabledIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                        cursorColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                    )
                )
            }
            
            AnimatedVisibility(
                visible = showSavedMessage,
                enter = fadeIn(animationSpec = tween(300)) + scaleIn(animationSpec = tween(300)),
                exit = fadeOut(animationSpec = tween(300)) + scaleOut(animationSpec = tween(300))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Saved",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        
        AnimatedVisibility(
            visible = content.isNotBlank() && !isSaving && !showSavedMessage,
            enter = scaleIn(animationSpec = tween(200)) + fadeIn(animationSpec = tween(200)),
            exit = scaleOut(animationSpec = tween(200)) + fadeOut(animationSpec = tween(200)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .imePadding()
                .padding(bottom = 32.dp)
        ) {
            Surface(
                modifier = Modifier
                    .size(40.dp)
                    .clickable {
                        isSaving = true
                        onSave()
                    },
                shape = CircleShape,
                color = androidx.compose.ui.graphics.Color.Transparent,
                border = BorderStroke(
                    width = 1.5.dp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Save note",
                        tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        
        if (isEditing) {
            IconButton(
                onClick = onCancelEdit,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cancel edit",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun NoteListView(
    notes: List<com.helloworld.data.Note>,
    onEditNote: (com.helloworld.data.Note) -> Unit,
    onDeleteNotes: (Set<Long>) -> Unit,
    onThemeChange: (Boolean) -> Unit,
    onFontChange: (String) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedNotes by remember { mutableStateOf(setOf<Long>()) }
    var showSettings by remember { mutableStateOf(false) }

    BackHandler {
        if (showSettings) {
            showSettings = false
        } else {
            onBack()
        }
    }

    val filteredNotes = remember(notes, searchQuery) {
        if (searchQuery.isBlank()) {
            notes
        } else {
            notes.filter { 
                it.content.contains(searchQuery, ignoreCase = true) 
            }
        }
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        if (showSettings) {
            SettingsScreen(
                onBack = { showSettings = false },
                onThemeChange = onThemeChange,
                onFontChange = onFontChange
            )
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top bar with search and settings
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Search bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { 
                            Text(
                                "Search notes...",
                                style = MaterialTheme.typography.bodyMedium
                            ) 
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                            )
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )
                    
                    Spacer(modifier = Modifier.width(8.dp))
                    
                    // Settings button
                    IconButton(onClick = { showSettings = true }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
                
                // Delete button (shown when notes are selected)
                AnimatedVisibility(
                    visible = selectedNotes.isNotEmpty(),
                    enter = fadeIn(animationSpec = tween(200)) + slideInVertically(),
                    exit = fadeOut(animationSpec = tween(200)) + slideOutVertically()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        FilledTonalButton(
                            onClick = {
                                onDeleteNotes(selectedNotes)
                                selectedNotes = emptySet()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete selected",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Delete (${selectedNotes.size})")
                        }
                    }
                }
                
                // Notes grid
                if (filteredNotes.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (searchQuery.isBlank()) "No notes yet" else "No notes found",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                        )
                    }
                } else {
                    LazyVerticalStaggeredGrid(
                        columns = StaggeredGridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalItemSpacing = 8.dp
                    ) {
                        items(filteredNotes, key = { it.id }) { note ->
                            NoteCard(
                                note = note,
                                isSelected = selectedNotes.contains(note.id),
                                onClick = {
                                    if (selectedNotes.isEmpty()) {
                                        onEditNote(note)
                                    } else {
                                        // Toggle selection on click when in selection mode
                                        selectedNotes = if (selectedNotes.contains(note.id)) {
                                            selectedNotes - note.id
                                        } else {
                                            selectedNotes + note.id
                                        }
                                    }
                                },
                                onLongPress = {
                                    // Toggle selection on long press
                                    selectedNotes = if (selectedNotes.contains(note.id)) {
                                        selectedNotes - note.id
                                    } else {
                                        selectedNotes + note.id
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
