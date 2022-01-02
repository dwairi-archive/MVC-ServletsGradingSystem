package com.mdwiary.gradingsystem.mapper;

import com.mdwiary.gradingsystem.domain.Student;
import com.mdwiary.gradingsystem.dto.StudentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface StudentMapper {

    StudentMapper INSTANCE = Mappers.getMapper(StudentMapper.class);

    StudentDTO toStudentDTO(Student student);

}
