package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import java.time.LocalDate;
import java.time.Period;
@WebServlet("/formulario")
public class FormularioServlet extends HttpServlet {

    //GENERAMOS METODO DoPost

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String form = req.getParameter("formulario");

        String nombre = req.getParameter("nombre");

        String apellido = req.getParameter("apellido");

        String direcicon = req.getParameter("direccion");

        String cedula = req.getParameter("cedula");

        String fechaNacimiento = req.getParameter("fechaNacimiento");
        LocalDate fechaNac = LocalDate.parse(fechaNacimiento);
        LocalDate hoy = LocalDate.now();
        Period periodo = Period.between(fechaNac, hoy);
        int edad = periodo.getYears();
        int meses = periodo.getMonths();
        int dias = periodo.getDays();

        String email = req.getParameter("email");


        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet Servlet</title>");
        out.println("</head>");
        out.println("<body align='center' style='background-color: #009EF7'>");
        out.println("<h1>Formulario de Estudiantes</h1>");
        out.println("<h2> Datos ingresados: </h2>");
        out.println("<h2>🙍‍♂️Nombre: " + nombre + "</h2>");
        out.println("<h2> 🙋‍♂️Apellido: "+ apellido +"</h2>");
        out.println("<h2> 🌏Direccion: "+ direcicon +"</h2>");
        out.println("<h2> 🙈Cedula: "+ cedula +"</h2>");
        out.println("<h2> 📆Fecha Nacimiento: "+ fechaNacimiento +"</h2>");
        out.println("<h2> 🤷‍♂️Edad: " + edad + " años, " + meses + " " + " meses y " + dias + " días."+"</h2>");
        out.println("<h2> ✉️Email: "+ email +"</h2>");
        out.println("<h2>");
        out.println("</body>");
        out.println("</html>");
    }
}
