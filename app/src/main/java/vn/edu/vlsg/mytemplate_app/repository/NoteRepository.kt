package vn.edu.vlsg.mytemplate_app.repository

import kotlinx.coroutines.flow.Flow
import vn.edu.vlsg.mytemplate_app.data.local.NoteDao
import vn.edu.vlsg.mytemplate_app.data.local.NoteEntity

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes: Flow<List<NoteEntity>> = noteDao.getAllNotes()

    suspend fun insert(note: NoteEntity) {
        noteDao.insertNote(note)
    }

    suspend fun update(note: NoteEntity) {
        noteDao.updateNote(note)
    }

    suspend fun delete(note: NoteEntity) {
        noteDao.deleteNote(note)
    }
}
