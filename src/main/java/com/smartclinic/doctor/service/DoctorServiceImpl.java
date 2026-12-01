package com.smartclinic.doctor.service;
import java.util.List;
import com.smartclinic.doctor.dto.request.CreateDoctorRequest;
import com.smartclinic.doctor.dto.response.DoctorResponse;
import com.smartclinic.doctor.entity.Doctor;
import com.smartclinic.doctor.repository.DoctorRepository;
import com.smartclinic.specialty.entity.Specialty;
import com.smartclinic.specialty.exception.SpecialtyNotFoundException;
import com.smartclinic.specialty.repository.SpecialtyRepository;
import com.smartclinic.user.entity.User;
import com.smartclinic.user.entity.UserRole;
import com.smartclinic.user.exception.EmailAlreadyExistsException;
import com.smartclinic.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.smartclinic.doctor.exception.DoctorNotFoundException;
@Service
@RequiredArgsConstructor
@Transactional
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public DoctorResponse createDoctor(CreateDoctorRequest request) {

        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        Specialty specialty = specialtyRepository.findById(request.specialtyId())
                .orElseThrow(() -> new SpecialtyNotFoundException(request.specialtyId()));

        User user = new User(
                email,
                passwordEncoder.encode(request.password()),
                request.firstName().trim(),
                request.lastName().trim(),
                UserRole.DOCTOR
        );
        User savedUser = userRepository.save(user);

        Doctor doctor = new Doctor(savedUser, specialty, request.experienceYears());
        Doctor savedDoctor = doctorRepository.save(doctor);

        return new DoctorResponse(
                savedDoctor.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                specialty.getName(),
                savedDoctor.getExperienceYears()
        );
    }
    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll().stream()
                .map(doctor -> new DoctorResponse(
                        doctor.getId(),
                        doctor.getUser().getFirstName(),
                        doctor.getUser().getLastName(),
                        doctor.getUser().getEmail(),
                        doctor.getSpecialty().getName(),
                        doctor.getExperienceYears()
                ))
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));

        return new DoctorResponse(
                doctor.getId(),
                doctor.getUser().getFirstName(),
                doctor.getUser().getLastName(),
                doctor.getUser().getEmail(),
                doctor.getSpecialty().getName(),
                doctor.getExperienceYears()
        );
    }
}