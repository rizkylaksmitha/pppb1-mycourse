package com.example.mycourse

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MateriDuaFragment : Fragment() {

    private lateinit var rvMateriFragment: RecyclerView
    private lateinit var listMateri: ArrayList<Materi>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_materi_dua, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvMateriFragment = view.findViewById(R.id.rvMateriFragment)
        rvMateriFragment.setHasFixedSize(true)

        listMateri = ArrayList()
        listMateri.addAll(getListMateri())

        rvMateriFragment.layoutManager = LinearLayoutManager(requireContext())
        val adapter = MateriAdapter(listMateri)
        rvMateriFragment.adapter = adapter
    }

    private fun getListMateri(): ArrayList<Materi> {
        val dataJudul = arrayOf(
            "Android Studio Setup",
            "Gradle dan Build System",
            "XML Layout Basics",
            "Material Design Components",
            "ConstraintLayout Advanced",
            "Data Binding",
            "View Binding",
            "Shared Preferences",
            "SQLite Database",
            "Room Database",
            "Retrofit dan API"
        )

        val dataDeskripsi = arrayOf(
            "Instalasi dan konfigurasi Android Studio",
            "Memahami Gradle build configuration",
            "Layout XML, View, dan ViewGroup",
            "Implementasi Material Design di Android",
            "Penggunaan lanjut ConstraintLayout",
            "Binding data langsung ke layout",
            "Alternatif findViewById yang lebih efisien",
            "Menyimpan data sederhana secara lokal",
            "Database SQLite di Android",
            "ORM untuk SQLite yang modern",
            "Koneksi ke REST API dengan Retrofit"
        )

        val dataDurasi = arrayOf(
            "25 menit",
            "40 menit",
            "35 menit",
            "1 jam",
            "50 menit",
            "45 menit",
            "30 menit",
            "35 menit",
            "1 jam 15 menit",
            "1 jam 30 menit",
            "1 jam 20 menit"
        )

        val dataTanggal = arrayOf(
            "3 Mar 2025",
            "8 Mar 2025",
            "13 Mar 2025",
            "18 Mar 2025",
            "23 Mar 2025",
            "28 Mar 2025",
            "2 Apr 2025",
            "7 Apr 2025",
            "12 Apr 2025",
            "17 Apr 2025",
            "22 Apr 2025"
        )

        val listMateri = ArrayList<Materi>()
        for (i in dataJudul.indices) {
            val materi = Materi(
                dataJudul[i],
                dataDeskripsi[i],
                dataDurasi[i],
                dataTanggal[i]
            )
            listMateri.add(materi)
        }
        return listMateri
    }
}