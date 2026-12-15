package qa.fixtures;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.Random;
import javax.servlet.http.*;
import javax.xml.parsers.DocumentBuilderFactory;

/** Deliberately vulnerable. Each flaw is marked with "@sast CWE"; "@safe" marks code that must not be reported. */
public class VulnerableController extends HttpServlet {
    private Connection db;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("name");
        try (Statement st = db.createStatement()) {
            st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'"); // @sast CWE-89 SQL injection
        } catch (SQLException e) {
            throw new IOException(e);
        }
        Runtime.getRuntime().exec("ping -c 1 " + req.getParameter("host")); // @sast CWE-78 OS command injection
        byte[] file = Files.readAllBytes(Paths.get("/srv/files/" + req.getParameter("file"))); // @sast CWE-22 Path traversal
        res.getOutputStream().write(file);
        res.getWriter().println("<h1>Hello " + name + "</h1>"); // @sast CWE-79 Reflected XSS
        res.sendRedirect(req.getParameter("next")); // @sast CWE-601 Open redirect
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        try {
            Object o = new ObjectInputStream(req.getInputStream()).readObject(); // @sast CWE-502 Unsafe deserialization
            DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(req.getInputStream()); // @sast CWE-611 XML external entities
            String resetToken = Long.toHexString(new Random().nextLong()); // @sast CWE-330 Predictable random token
            res.getWriter().println(resetToken + o.hashCode());
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    ResultSet safeQuery(String name) throws SQLException {
        PreparedStatement ps = db.prepareStatement("SELECT * FROM users WHERE name = ?"); // @safe CWE-89 Parameterized query
        ps.setString(1, name);
        return ps.executeQuery();
    }
}
