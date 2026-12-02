package com.airtribe.learntrack.service;

import java.util.ArrayList;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    private void validateCourseInput(String courseName, int durationInWeeks) throws InvalidInputException {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (durationInWeeks<=0) {
            throw new InvalidInputException("Duration must be greater than 0 weeks.");
        }
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException{
        validateCourseInput(courseName,durationInWeeks);
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks, true);
        courses.add(course);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course not found with ID: " + id);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException, InvalidInputException {
        Course course = findCourseById(id);
        if (!course.isActive()) {
            throw new InvalidInputException("Course is already deactivated.");
        }
        course.setActive(false);
    }

    public void activateCourse(int id) throws EntityNotFoundException, InvalidInputException {
        Course course = findCourseById(id);
        if (course.isActive()) {
            throw new InvalidInputException("Course is already active.");
        }
        course.setActive(true);
    }
}
