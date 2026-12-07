/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mycompany.com.campuslostandfound;

/**
 *
 * @author Lenovo
 */


public final class Student extends User {
    public Student(String id, String name, String contact) {
        super(id, name, contact);
    }

    @Override
    public String getDescription() {
        return "Student " + getName() + " (" + getId() + ")";
    }
}

