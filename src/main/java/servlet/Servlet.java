package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

//Anotacion = es una llave para conectarse desde cualquierparte de
//mi programa al servlet
@WebServlet("/holaServlet")
public class Servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Tipo de archivo que devuelve el servlet
        resp.setContentType("text/html");

        //Inicializamos el objeto PrintWriter para escribir en pantasha
        PrintWriter out = resp.getWriter();

        //Capturamos los valores de la solicitud html
        String saludo = req.getParameter("saludo");

        //Captura el parametro nombre
        String nombre = req.getParameter("nombre");

        //Captura el parametro del id
        String id = req.getParameter("id");


        /*
        Escribimos la respuesta del servidor
         */
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet Servlet</title>");
        out.println("</head>");
        out.println("<body align='center', style='background-color: #009EF7'>");
        out.println("<h1>Mi Loco, te quieres cambiar a Movistar 😎 </h1>");
        out.println("<h2>Saludando: " + saludo + "</h2>");
        out.println("<h2>Nombre: " + nombre + "</h2>");
        out.println("<h2>ID: " + id + "</h2>");
        out.println("</body>");
        out.println("</html>");

    }
}
