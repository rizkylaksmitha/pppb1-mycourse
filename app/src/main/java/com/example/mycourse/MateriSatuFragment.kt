package com.example.mycourse

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MateriSatuFragment : Fragment() {

    private lateinit var rvMateriFragment: RecyclerView
    private lateinit var listMateri: ArrayList<Materi>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_materi_satu, container, false)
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
            "Pengenalan Kotlin",
            "Variabel dan Tipe Data",
            "Control Flow dan Perulangan",
            "Function dan Lambda",
            "OOP di Kotlin",
            "Collections dan Generics",
            "Coroutines Dasar",
            "Android Components",
            "Activity dan Intent",
            "RecyclerView dan Adapter",
            "Fragment dan Navigation"
        )

        val dataDeskripsi = arrayOf(
            "Belajar dasar-dasar bahasa pemrograman Kotlin",
            "Memahami variabel, tipe data, dan konversi tipe",
            "Mempelajari if-else, when, for, dan while loop",
            "Fungsi, higher-order function, dan lambda expression",
            "Class, object, inheritance, dan interface",
            "List, Set, Map, dan penggunaan generics",
            "Asynchronous programming dengan coroutines",
            "Activity, Service, Broadcast Receiver, Content Provider",
            "Perpindahan antar halaman dan passing data",
            "Menampilkan list data dengan RecyclerView",
            "Fragment lifecycle dan navigation component"
        )

        val dataDurasi = arrayOf(
            "30 menit",
            "45 menit",
            "50 menit",
            "1 jam",
            "1 jam 15 menit",
            "55 menit",
            "1 jam 30 menit",
            "1 jam",
            "45 menit",
            "1 jam 10 menit",
            "1 jam 20 menit"
        )

        val dataTanggal = arrayOf(
            "1 Jan 2025",
            "5 Jan 2025",
            "10 Jan 2025",
            "15 Jan 2025",
            "20 Jan 2025",
            "25 Jan 2025",
            "30 Jan 2025",
            "2 Feb 2025",
            "7 Feb 2025",
            "12 Feb 2025",
            "17 Feb 2025"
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