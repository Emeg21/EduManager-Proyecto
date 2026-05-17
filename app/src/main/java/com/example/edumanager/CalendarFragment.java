package com.example.edumanager;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.CalendarView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class CalendarFragment extends DialogFragment {

    private OnFechaSeleccionada listener;
    public interface OnFechaSeleccionada {
        void onFecha(String fecha);
    }
    public CalendarFragment(OnFechaSeleccionada listener) {
        this.listener = listener;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        final android.view.View view = getActivity().getLayoutInflater()
                .inflate(R.layout.fragment_calendar, null);
        CalendarView calendarView = view.findViewById(R.id.calendarView);
        calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            String fecha = dayOfMonth + "/" + (month + 1) + "/" + year;
            listener.onFecha(fecha);
            dismiss(); //cerrar el fragment
        });
        builder.setView(view);
        return builder.create();
    }
}