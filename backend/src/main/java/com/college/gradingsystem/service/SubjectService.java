package com.college.gradingsystem.service;

import com.college.gradingsystem.dto.SubjectDTO;
import com.college.gradingsystem.entity.Subject;
import com.college.gradingsystem.entity.Teacher;
import com.college.gradingsystem.exception.BadRequestException;
import com.college.gradingsystem.exception.ResourceNotFoundException;
import com.college.gradingsystem.repository.SubjectRepository;
import com.college.gradingsystem.repository.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;

    public SubjectService(SubjectRepository subjectRepository, TeacherRepository teacherRepository) {
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
    }

    public List<SubjectDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public SubjectDTO getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));
        return mapToDTO(subject);
    }

    public List<SubjectDTO> getSubjectsBySemester(Integer semester) {
        return subjectRepository.findBySemester(semester).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<SubjectDTO> getSubjectsByTeacher(Long teacherId) {
        return subjectRepository.findByTeacherId(teacherId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public SubjectDTO createSubject(SubjectDTO dto) {
        if (subjectRepository.findBySubjectCode(dto.getSubjectCode()).isPresent()) {
            throw new BadRequestException("Subject code already exists: " + dto.getSubjectCode());
        }

        Teacher teacher = null;
        if (dto.getTeacherId() != null) {
            teacher = teacherRepository.findById(dto.getTeacherId()).orElse(null);
        }

        Subject subject = Subject.builder()
                .subjectCode(dto.getSubjectCode())
                .subjectName(dto.getSubjectName())
                .credits(dto.getCredits() != null ? dto.getCredits() : 3)
                .semester(dto.getSemester() != null ? dto.getSemester() : 1)
                .department(dto.getDepartment() != null ? dto.getDepartment() : "Computer Science")
                .teacher(teacher)
                .maxInternalMarks(dto.getMaxInternalMarks() != null ? dto.getMaxInternalMarks() : java.math.BigDecimal.valueOf(20.0))
                .maxAssignmentMarks(dto.getMaxAssignmentMarks() != null ? dto.getMaxAssignmentMarks() : java.math.BigDecimal.valueOf(10.0))
                .maxPracticalMarks(dto.getMaxPracticalMarks() != null ? dto.getMaxPracticalMarks() : java.math.BigDecimal.valueOf(20.0))
                .maxMidtermMarks(dto.getMaxMidtermMarks() != null ? dto.getMaxMidtermMarks() : java.math.BigDecimal.valueOf(20.0))
                .maxFinalExamMarks(dto.getMaxFinalExamMarks() != null ? dto.getMaxFinalExamMarks() : java.math.BigDecimal.valueOf(30.0))
                .build();

        return mapToDTO(subjectRepository.save(subject));
    }

    @Transactional
    public SubjectDTO updateSubject(Long id, SubjectDTO dto) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        subject.setSubjectName(dto.getSubjectName());
        subject.setCredits(dto.getCredits());
        subject.setSemester(dto.getSemester());
        subject.setDepartment(dto.getDepartment());

        if (dto.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId()).orElse(null);
            subject.setTeacher(teacher);
        }

        return mapToDTO(subjectRepository.save(subject));
    }

    @Transactional
    public void deleteSubject(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));
        subjectRepository.delete(subject);
    }

    public SubjectDTO mapToDTO(Subject subject) {
        return SubjectDTO.builder()
                .id(subject.getId())
                .subjectCode(subject.getSubjectCode())
                .subjectName(subject.getSubjectName())
                .credits(subject.getCredits())
                .semester(subject.getSemester())
                .department(subject.getDepartment())
                .teacherId(subject.getTeacher() != null ? subject.getTeacher().getId() : null)
                .teacherName(subject.getTeacher() != null ? subject.getTeacher().getName() : "Unassigned")
                .maxInternalMarks(subject.getMaxInternalMarks())
                .maxAssignmentMarks(subject.getMaxAssignmentMarks())
                .maxPracticalMarks(subject.getMaxPracticalMarks())
                .maxMidtermMarks(subject.getMaxMidtermMarks())
                .maxFinalExamMarks(subject.getMaxFinalExamMarks())
                .build();
    }
}
