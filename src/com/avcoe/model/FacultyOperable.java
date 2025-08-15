package com.avcoe.model;

import java.util.List;

import com.avcoe.Faculty;

public interface FacultyOperable {
    void addFaculty();
    List<Faculty> findAll();
    Faculty find(int id);
    void updateFaculty();
    void deleteFaculty();
}
