package com.example.gerenciadordefrotas.fragment

import android.os.Bundle
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Chronometer
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.gerenciadordefrotas.R

class DashboardFragment : Fragment() {

    private lateinit var cronometro: Chronometer
    private var tempoPausado: Long = 0
    private var estaRodando = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)
        cronometro = view.findViewById(R.id.cronometro)
        return view
    }

    override fun onResume() {
        super.onResume()
        // O usuário voltou para a tela. Continua o tempo!
        if (!estaRodando) {
            cronometro.base = SystemClock.elapsedRealtime() - tempoPausado
            cronometro.start()
            estaRodando = true
            Toast.makeText(context, "Ciclo: onResume (Cronômetro rodando)", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onPause() {
        super.onPause()
        // O usuário trocou de aba. Pausa o tempo para economizar recursos!
        if (estaRodando) {
            tempoPausado = SystemClock.elapsedRealtime() - cronometro.base
            cronometro.stop()
            estaRodando = false
            Toast.makeText(context, "Ciclo: onPause (Cronômetro pausado)", Toast.LENGTH_SHORT).show()
        }
    }
}