package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet ("/parametros")
public class GetParametros extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        //Capturo el parametro id
        String id = req.getParameter("id");
        //int id = Integer.parseInt(req.getParameter("id"));
        //int ide = Integer.parseInt(id);
        //float valor = Float.parseFloat(id);

        //Creamos el objeto PrintWriter
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet GetParametros</title>");
        out.println("</head>");
        out.println("<body align='center', style='background-color: #009EF7'>");
        out.println("<h1>Servlet GetParametros</h1>");
        out.println("<h2> Consiguiendo id "+ id +" </h2>");
        out.println("</body>");
        out.println("</html>");

    }
}
