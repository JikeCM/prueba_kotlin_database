package es.etg.app_datos

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import es.etg.app_datos.data.ClienteDatabase

class MainActivity : AppCompatActivity() {
    companion object {
        lateinit var database: ClienteDatabase
        const val DATABASE_NAME = "clietne-db"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        MainActivity.database =  Room.databaseBuilder(this,
            ClienteDatabase::class.java,
            DATABASE_NAME).build()
    }


    fun guardar(view: View){

        val nombre: String = binding.tvNombre.text.toString()
        val apellidos: String = binding.tvApellidos.text.toString()
        val cliente = ClienteEntity(0, nombre,apellidos);
        val clienteDao = database.clienteDao()

        clienteDao.insert(cliente)

    }
}