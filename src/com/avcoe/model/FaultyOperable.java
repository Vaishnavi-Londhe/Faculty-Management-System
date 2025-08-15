	package com.avcoe.model;

	import java.util.List;

	import com.avcoe.Faculty;

	public interface FaultyOperable {
		
			List<Faculty> findAll();
			Faculty find(int id);
			void updateStudent();
			void deleteStudent();
			void addFaculty();
	}
