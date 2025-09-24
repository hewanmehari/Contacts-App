package com.bigminds.contacts_app.repository

import androidx.lifecycle.LiveData
import com.bigminds.contacts_app.ContactsApp
import com.bigminds.contacts_app.database.ContactsDatabase
import com.bigminds.contacts_app.model.Contact
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ContactsRepository {

    private val database = ContactsDatabase.getDatabase(ContactsApp.appContext)
//    private val dao = database.contactsDao()

    suspend fun saveContact(contact: Contact) {
        withContext(Dispatchers.IO) {
            database.contactsDao().insertContact(contact)
        }
    }
    suspend fun updateContactPhoto(contactId: Int, photoUri: String) {
        withContext(Dispatchers.IO) {
            database.contactsDao().updateContactPhoto(contactId, photoUri)
        }
    }

    fun getContacts(): LiveData<List<Contact>> = database.contactsDao().getAllContacts()

    fun getContactById(contactId:Int): LiveData<Contact> = database.contactsDao().getContactById(contactId)

}
