package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import java.util.List;

public interface MedicalRecordService {
    MedicalRecord addMedicalRecord(MedicalRecord record);
    List<MedicalRecord> getAllMedicalRecords();
    MedicalRecord getMedicalRecordById(Long id);
    MedicalRecord updateMedicalRecord(Long id, MedicalRecord record);
    List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId);
}