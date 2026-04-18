package com.example.gam_12

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.example.gam_12.data.Empleado

class MainActivity : AppCompatActivity() {

    val database = Firebase.database
    val myRef = database.getReference("empleados")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            agregarEmpleado()
        }
        ///estar monitoreando cualquier cambio en la base de datos
        //cualquier cambio
        myRef.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                //en el snapshot recibo todos los datos de la rama donde hubo cambios
                Toast.makeText(this@MainActivity, "Cambios notificados a todos los dispositibos ", Toast.LENGTH_LONG).show()

                val empleados =mutableListOf<Empleado>()

                for(empleadoSnapshot in snapshot.children){
                    val empleado = empleadoSnapshot.getValue(Empleado::class.java)
                    if(empleado != null){
                        empleados.add(empleado)
                    }
                    //usar un adaptador de un list view
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
    }

    private fun agregarEmpleado() {

        //Colección a empleados
        val empleadoId = myRef.push().key!!
        val empleado= Empleado(empleadoId, "Juan", 1200.35)

        myRef.child(empleadoId).setValue(empleado)
            .addOnSuccessListener {
                Toast.makeText(this, "Empleado agregado", Toast.LENGTH_LONG).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error en el agregado", Toast.LENGTH_LONG).show()
            }


       //  myRef.setValue("Hola mundo de las bases de datos ACTUALIZADO")
    }
}