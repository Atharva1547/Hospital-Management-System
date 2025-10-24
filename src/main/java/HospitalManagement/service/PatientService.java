package HospitalManagement.service;

import HospitalManagement.dto.PatientResponseDto;
import HospitalManagement.entity.Patient;
import HospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public PatientResponseDto getPatientById(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient Not " +
                "Found with id: " + patientId));
        return modelMapper.map(patient, PatientResponseDto.class);
    }

    public List<PatientResponseDto> getAllPatients(Integer pageNumber, Integer pageSize) {
       List<Patient> list = patientRepository.findAllPatients(PageRequest.of(pageNumber, pageSize)).toList();
       List<PatientResponseDto> response = new ArrayList<>();
       for(Patient p: list) {
           response.add(modelMapper.map(p, PatientResponseDto.class));
       }

       return response;

    }
}
