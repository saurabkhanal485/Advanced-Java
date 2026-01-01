package com.demo.dao;

import java.util.Set;

import com.demo.beans.Project;

public interface ProjectDao {

	Set<Project> findById(String[] parr);

	void save(Project p);

}
