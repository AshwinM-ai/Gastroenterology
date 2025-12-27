package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import java.util.List;

public interface AppointmentService {
    Appointment addAppointment(Appointment appointment);
    Appointment getAppointmentById(Long id);
    List<Appointment> getAppointmentsByStatus(String status);
    Appointment updateAppointment(Long id, Appointment appointment);
}