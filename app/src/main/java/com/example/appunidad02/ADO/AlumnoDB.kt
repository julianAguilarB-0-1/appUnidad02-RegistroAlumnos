package com.example.appunidad02.ADO

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase

class AlumnoDB(private val context: Context){
    private val dbHelper = AlumnoDbHelper(context)
    private lateinit var db : SQLiteDatabase

    private val leerRegistros = arrayOf(
        DefinirTabla.Alumno.ID,
        DefinirTabla.Alumno.MATRICULA,
        DefinirTabla.Alumno.NOMBRE,
        DefinirTabla.Alumno.DOMICILIO,
        DefinirTabla.Alumno.ESPECIALIDAD,
        DefinirTabla.Alumno.FOTO,
        DefinirTabla.Alumno.STATUS
    )


    // abrir la base de datos
    public fun openDataBase(){
        db = dbHelper.writableDatabase
    }

    public fun insertarAlumno(alumno : Alumno) : Long {
        db = dbHelper.writableDatabase
        val value = ContentValues().apply{
            put(DefinirTabla.Alumno.MATRICULA,alumno.matricula)
            put(DefinirTabla.Alumno.NOMBRE,alumno.nombre)
            put(DefinirTabla.Alumno.DOMICILIO,alumno.domicilio)
            put(DefinirTabla.Alumno.ESPECIALIDAD,alumno.especialidad)
            put(DefinirTabla.Alumno.FOTO,alumno.foto)
            put(DefinirTabla.Alumno.STATUS,alumno.status)
        }
        return db.insert(DefinirTabla.Alumno.TABLA, null, value)
    }

    fun actualizarAlumno(alumno: Alumno): Int {
        db = dbHelper.writableDatabase

        val value = ContentValues().apply {
            put(DefinirTabla.Alumno.MATRICULA, alumno.matricula)
            put(DefinirTabla.Alumno.NOMBRE, alumno.nombre)
            put(DefinirTabla.Alumno.DOMICILIO, alumno.domicilio)
            put(DefinirTabla.Alumno.ESPECIALIDAD, alumno.especialidad)
            put(DefinirTabla.Alumno.FOTO, alumno.foto)
            put(DefinirTabla.Alumno.STATUS, alumno.status)
        }

        return db.update(
            DefinirTabla.Alumno.TABLA,
            value,
            "${DefinirTabla.Alumno.ID} = ?",
            arrayOf(alumno.id.toString())
        )
    }
    //funcion borrar

    fun eliminarAlumno(alumno: Alumno): Int {
        db = dbHelper.writableDatabase
        return db.delete(
            DefinirTabla.Alumno.TABLA,
            "${DefinirTabla.Alumno.ID} = ?",
            arrayOf(alumno.id.toString())
        )
    }

    //consultas

    //funcion query que busque por matricula o nombre
    public fun buscarAlumno(str: String): Alumno {
        db = dbHelper.readableDatabase

        // Buscar por nombre
        var cursor = db.query(
            DefinirTabla.Alumno.TABLA,
            leerRegistros,
            "${DefinirTabla.Alumno.NOMBRE} = ?",
            arrayOf(str),
            null,
            null,
            null)

        if (cursor.moveToFirst()) {
            val alumno = mostrarAlumnos(cursor)
            cursor.close()
            return alumno
        }
        cursor.close()

        // Si no encontró por nombre, buscar por matrícula
        cursor = db.query(
            DefinirTabla.Alumno.TABLA,
            leerRegistros,
            "${DefinirTabla.Alumno.MATRICULA} = ?",
            arrayOf(str),
            null,
            null,
            null)

        if (cursor.moveToFirst()) {
            val alumno = mostrarAlumnos(cursor)
            cursor.close()
            return alumno
        }

        cursor.close()
        return Alumno()
    }
    // tara bien


    public fun mostrarAlumnos(cursor : Cursor): Alumno{
        if(!cursor.isAfterLast)
            return Alumno().apply {
                id = cursor.getInt(0)
                matricula= cursor.getString(1)
                nombre=cursor.getString(2)
                domicilio=cursor.getString(3)
                especialidad=cursor.getString(4)
                foto=cursor.getString(5)
                status = cursor.getInt(6)
            }
        else return Alumno()
    }
    public fun getAlumno(matricula: String): Alumno{
        db = dbHelper.readableDatabase

        val cursor = db.query(
            DefinirTabla.Alumno.TABLA,
            leerRegistros,
            "${DefinirTabla.Alumno.MATRICULA}= ?",
            arrayOf(matricula),
            null,
            null,
            null)
        cursor.moveToFirst()
        val alumno = mostrarAlumnos(cursor)
        return alumno
    }

    public fun leerTodos():ArrayList<Alumno>{
        val db = dbHelper.writableDatabase
        val cursor = db.query(
            DefinirTabla.Alumno.TABLA,
            leerRegistros,
            null,
            null,
            null,
            null,
            null,
            null)
        val listAlumnos = ArrayList<Alumno>()
        cursor.moveToFirst()
        while(!cursor.isAfterLast){
            val alumno = mostrarAlumnos(cursor)
            listAlumnos.add(alumno)
            cursor.moveToNext()
        }
        cursor.close()
        return listAlumnos
    }

    public fun closeDatabase(){
        dbHelper.close()
    }

    public fun cambiarStatus(id : Long): Int{
        val value = ContentValues()
        value.put(DefinirTabla.Alumno.STATUS,1)
        openDataBase()

        return db.update(DefinirTabla.Alumno.TABLA,value,
            "${DefinirTabla.Alumno.ID}=id",null)
    }

    public fun borrarTodos():Int{
        return db.delete(DefinirTabla.Alumno.TABLA,null,null)
    }

}