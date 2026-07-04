package com.example.wemensafetyapp.backup
import com.example.wemensafetyapp.data.database.AppDatabase
import android.content.Context
import android.widget.Toast
import com.example.wemensafetyapp.data.entities.EmergencyContact
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class BackupHelper(private val context: Context, private val db: AppDatabase) {

    fun backupToFile() {
        CoroutineScope(Dispatchers.IO).launch {
            val contacts = db.contactDao().getAllContacts()
            val json = JSONObject()
            val contactsArray = JSONArray()
            contacts.forEach {
                val obj = JSONObject()
                obj.put("name", it.name)
                obj.put("phoneNumber", it.phoneNumber)
                contactsArray.put(obj)
            }
            json.put("contacts", contactsArray)

            val backupFile = File(context.getExternalFilesDir(null), "wemensafety_backup.json")
            backupFile.writeText(json.toString())

            CoroutineScope(Dispatchers.Main).launch {
                Toast.makeText(context, "Backup saved!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun restoreFromFile() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val backupFile = File(context.getExternalFilesDir(null), "wemensafety_backup.json")
                val json = JSONObject(backupFile.readText())
                val contactsArray = json.getJSONArray("contacts")
                for (i in 0 until contactsArray.length()) {
                    val obj = contactsArray.getJSONObject(i)
                    val contact = EmergencyContact(
                        name = obj.getString("name"),
                        phoneNumber = obj.getString("phoneNumber")
                    )
                    db.contactDao().insert(contact)
                }
                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(context, "Backup restored!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                CoroutineScope(Dispatchers.Main).launch {
                    Toast.makeText(context, "Restore failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}