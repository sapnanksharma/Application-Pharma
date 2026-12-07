package uk.ac.tees.mad.simpleapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth

data class MedicineInfo(
    val name: String,
    val type: String,
    val description: String,
    val whenToUse: String,
    val howToUse: String,
    val caution: String,
    val color: Color
)

object MedicineRepository {
    private val medicines = listOf(
        MedicineInfo(
            name = "Paracetamol",
            type = "Pain relief",
            description = "Paracetamol is used to reduce fever and relieve mild to moderate pain.",
            whenToUse = "For headache, fever, toothache, sore throat, cold symptoms, and general body pain.",
            howToUse = "Take as directed on the packet or by your clinician. Do not exceed the maximum daily dose.",
            caution = "Avoid taking more than the recommended dose. Do not combine with other medicines containing paracetamol.",
            color = Color(0xFF7ED957)
        ),
        MedicineInfo(
            name = "Ibuprofen",
            type = "Anti-inflammatory",
            description = "Ibuprofen helps reduce pain, swelling, and inflammation caused by injury or joint discomfort.",
            whenToUse = "For back pain, joint pain, muscle pain, swelling, and mild inflammation.",
            howToUse = "Take with food or milk if advised. Follow the dose on the package or as recommended by a pharmacist.",
            caution = "Avoid if you have stomach ulcers or kidney problems unless directed by a healthcare professional.",
            color = Color(0xFF4AA3FF)
        ),
        MedicineInfo(
            name = "Amoxicillin",
            type = "Antibiotic",
            description = "Amoxicillin is an antibiotic used to treat certain bacterial infections.",
            whenToUse = "For bacterial ear, throat, chest, or other prescribed infections.",
            howToUse = "Take at regular intervals and complete the prescribed course even if symptoms improve early.",
            caution = "This medicine requires a prescription. Do not use it without medical guidance.",
            color = Color(0xFFFF9F43)
        ),
        MedicineInfo(
            name = "Cetirizine",
            type = "Antihistamine",
            description = "Cetirizine helps reduce allergy symptoms like sneezing, itching, watery eyes, and runny nose.",
            whenToUse = "For hay fever, seasonal allergies, itchy eyes, runny nose, and mild allergy symptoms.",
            howToUse = "Take as directed, usually once a day. It can be taken with or without food.",
            caution = "Avoid if you are allergic to cetirizine or similar medicines. Seek advice if you are pregnant or breastfeeding.",
            color = Color(0xFFB984FF)
        )
    )

    fun searchByName(query: String): MedicineInfo? {
        val cleaned = query.trim()
        if (cleaned.isBlank()) return null
        return medicines.firstOrNull { it.name.equals(cleaned, ignoreCase = true) }
            ?: medicines.firstOrNull { it.name.contains(cleaned, ignoreCase = true) }
    }

    fun searchBySymptoms(symptomText: String): MedicineInfo? {
        val text = symptomText.lowercase()
        return when {
            text.contains("allergy") || text.contains("itch") || text.contains("runny nose") || text.contains("hay fever") -> medicines.first { it.name.equals("Cetirizine", ignoreCase = true) }
            text.contains("infection") || text.contains("sore throat") || text.contains("ear") || text.contains("bacterial") -> medicines.first { it.name.equals("Amoxicillin", ignoreCase = true) }
            text.contains("headache") || text.contains("fever") || text.contains("cold") || text.contains("tooth") -> medicines.first { it.name.equals("Paracetamol", ignoreCase = true) }
            text.contains("pain") || text.contains("swelling") || text.contains("inflammation") || text.contains("joint") -> medicines.first { it.name.equals("Ibuprofen", ignoreCase = true) }
            else -> medicines.firstOrNull()
        }
    }

    fun suggestions(): List<String> = medicines.map { it.name }
}

class LocalUserDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "pharma_local_auth.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USERS = "users"
        private const val COLUMN_ID = "id"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_NAME = "name"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = "CREATE TABLE $TABLE_USERS (" +
            "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "$COLUMN_EMAIL TEXT NOT NULL UNIQUE, " +
            "$COLUMN_PASSWORD TEXT NOT NULL, " +
            "$COLUMN_NAME TEXT NOT NULL)"
        db.execSQL(createTable)
        seedDefaultUsers(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    private fun seedDefaultUsers(db: SQLiteDatabase) {
        val dummyUsers = listOf(
            "admin@pharma.com" to "admin123",
            "pharmacist@pharma.com" to "pharmacist123",
            "staff@pharma.com" to "staff123"
        )

        dummyUsers.forEach { (email, password) ->
            val values = ContentValues().apply {
                put(COLUMN_EMAIL, email)
                put(COLUMN_PASSWORD, password)
                put(COLUMN_NAME, email.substringBefore('@').replaceFirstChar { it.uppercase() })
            }
            db.insert(TABLE_USERS, null, values)
        }
    }

    fun validateUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT 1 FROM $TABLE_USERS WHERE LOWER($COLUMN_EMAIL) = LOWER(?) AND $COLUMN_PASSWORD = ? LIMIT 1",
            arrayOf(email.trim(), password.trim())
        )
        val isValid = cursor.moveToFirst()
        cursor.close()
        return isValid
    }

    fun addUser(email: String, password: String, name: String): Boolean {
        val trimmedEmail = email.trim()
        if (trimmedEmail.isBlank() || password.trim().isBlank()) return false

        val values = ContentValues().apply {
            put(COLUMN_EMAIL, trimmedEmail)
            put(COLUMN_PASSWORD, password.trim())
            put(COLUMN_NAME, name.ifBlank { trimmedEmail.substringBefore('@') })
        }

        val db = writableDatabase
        return db.insertWithOnConflict(TABLE_USERS, null, values, SQLiteDatabase.CONFLICT_IGNORE) != -1L
    }
}

class AppAuthManager(context: Context) {
    private val prefs = context.getSharedPreferences("pharma_auth", Context.MODE_PRIVATE)
    private val firebaseAuth: FirebaseAuth? = try {
        FirebaseAuth.getInstance()
    } catch (_: Exception) {
        null
    }
    private val localDb = LocalUserDatabaseHelper(context)

    fun isLoggedIn(): Boolean {
        return firebaseAuth?.currentUser != null || prefs.getBoolean("local_logged_in", false)
    }

    fun login(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        val trimmedEmail = email.trim()
        val trimmedPassword = password.trim()

        if (trimmedEmail.isBlank() || trimmedPassword.isBlank()) {
            onResult(false, "Please enter email and password.")
            return
        }

        if (trimmedPassword.length < 6) {
            onResult(false, "Password must be at least 6 characters.")
            return
        }

        val auth = firebaseAuth
        if (auth != null) {
            auth.signInWithEmailAndPassword(trimmedEmail, trimmedPassword)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        prefs.edit()
                            .putBoolean("local_logged_in", true)
                            .putString("local_user_email", trimmedEmail)
                            .apply()
                        onResult(true, "")
                    } else {
                        val localLoginSuccess = localDb.validateUser(trimmedEmail, trimmedPassword)
                        if (localLoginSuccess) {
                            prefs.edit()
                                .putBoolean("local_logged_in", true)
                                .putString("local_user_email", trimmedEmail)
                                .apply()
                            onResult(true, "")
                        } else {
                            val error = task.exception?.message ?: "Authentication failed."
                            onResult(false, error)
                        }
                    }
                }
        } else {
            val localLoginSuccess = localDb.validateUser(trimmedEmail, trimmedPassword)
            if (localLoginSuccess) {
                prefs.edit()
                    .putBoolean("local_logged_in", true)
                    .putString("local_user_email", trimmedEmail)
                    .apply()
                onResult(true, "")
            } else {
                onResult(false, "Invalid credentials. Try admin@pharma.com / admin123")
            }
        }
    }

    fun logout() {
        firebaseAuth?.signOut()
        prefs.edit().putBoolean("local_logged_in", false).remove("local_user_email").apply()
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleAppTheme {
                val context = LocalContext.current
                val authManager = remember { AppAuthManager(context) }
                AppNavigation(authManager)
            }
        }
    }
}
