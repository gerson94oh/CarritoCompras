package com.modelo;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ContactHandler")
public class ContactoServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Obtener los datos del formulario
        String fullname = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String mensaje = request.getParameter("mensaje");

        // Procesar los datos (aquí puedes guardar en base de datos o enviar correo)
        System.out.println("Nombre: " + fullname);
        System.out.println("Teléfono: " + phone);
        System.out.println("Correo: " + email);
        System.out.println("Mensaje: " + mensaje);

        // Enviar mensaje de éxito
        request.setAttribute("notification", "El mensaje ha sido enviado exitosamente.");
        request.getRequestDispatcher("vistas/Contactanos.jsp").forward(request, response);
    }
}