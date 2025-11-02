package com.example.controller;

import com.example.model.Student;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/students/*")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private List<Student> studentList = new ArrayList<>();

    public void init() {
        studentList.add(new Student("2021-0001", "Juan Perez", "Calle Falsa 123", "Colegio ABC", "Activo"));
        studentList.add(new Student("2021-0002", "Maria Lopez", "Avenida Siempre Viva 456", "Colegio XYZ", "Inactivo"));
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        if (action == null) {
            action = "/list";
        }
        try {
            switch (action) {
                case "/insert":
                    insertStudent(request, response);
                    break;
                case "/update":
                    updateStudent(request, response);
                    break;
                default:
                    response.sendRedirect("list");
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getPathInfo();
        if (action == null) {
            action = "/list";
        }
        try {
            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/delete":
                    deleteStudent(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                default:
                    listStudent(request, response);
                    break;
            }
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listStudent(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setAttribute("studentList", studentList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/student-list.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/student-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String matricula = request.getParameter("matricula");
        Student existingStudent = null;
        for (Student student : studentList) {
            if (student.getMatricula().equals(matricula)) {
                existingStudent = student;
                break;
            }
        }
        request.setAttribute("student", existingStudent);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/student-form.jsp");
        dispatcher.forward(request, response);
    }

    private void insertStudent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String matricula = request.getParameter("matricula");
        String nombre = request.getParameter("nombre");
        String direccion = request.getParameter("direccion");
        String colegio = request.getParameter("colegio");
        String estado = request.getParameter("estado");
        Student newStudent = new Student(matricula, nombre, direccion, colegio, estado);
        studentList.add(newStudent);
        response.sendRedirect(request.getContextPath() + "/students/list");
    }

    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String matricula = request.getParameter("matricula");
        String nombre = request.getParameter("nombre");
        String direccion = request.getParameter("direccion");
        String colegio = request.getParameter("colegio");
        String estado = request.getParameter("estado");

        for (Student student : studentList) {
            if (student.getMatricula().equals(matricula)) {
                student.setNombre(nombre);
                student.setDireccion(direccion);
                student.setColegio(colegio);
                student.setEstado(estado);
                break;
            }
        }
        response.sendRedirect(request.getContextPath() + "/students/list");
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String matricula = request.getParameter("matricula");
        studentList.removeIf(student -> student.getMatricula().equals(matricula));
        response.sendRedirect(request.getContextPath() + "/students/list");
    }
}
