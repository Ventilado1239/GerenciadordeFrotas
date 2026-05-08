package com.example.gerenciadordefrotas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.gerenciadordefrotas.fragment.DashboardFragment
import com.example.gerenciadordefrotas.fragment.HomeFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Carrega o primeiro fragmento (A Lista) quando o app abre
        if (savedInstanceState == null) {
            substituirFragmento(HomeFragment())
        }

        // Configura os cliques da Bottom Navigation
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    substituirFragmento(HomeFragment())
                    true
                }
                R.id.nav_dashboard -> {
                    substituirFragmento(DashboardFragment())
                    true
                }
                else -> false
            }
        }
    }

    // Função auxiliar que troca os Fragments na tela
    private fun substituirFragmento(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}