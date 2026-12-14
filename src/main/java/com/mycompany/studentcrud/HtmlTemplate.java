package com.mycompany.studentcrud;

import java.io.PrintWriter;

/**
 * Shared HTML layout helper so servlet response pages match the application's UI theme.
 */
public final class HtmlTemplate {

    private HtmlTemplate() {
    }

    public static void writePageStart(PrintWriter out, String title, boolean showNav) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("    <meta charset=\"UTF-8\">");
        out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("    <title>" + escapeHtml(title) + " | Student Management System</title>");
        out.println("    <link rel=\"stylesheet\" href=\"style.css\">");
        out.println("</head>");
        out.println("<body>");

        if (showNav) {
            out.println("<header class=\"navbar\">");
            out.println("    <div class=\"navbar-inner\">");
            out.println("        <a href=\"student.html\" class=\"brand\">");
            out.println("            <div class=\"brand-icon\" aria-hidden=\"true\">");
            out.println("                <svg width=\"22\" height=\"22\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\">");
            out.println("                    <path d=\"M22 10v6M2 10l10-5 10 5-10 5z\"/>");
            out.println("                    <path d=\"M6 12v5c3 3 9 3 12 0v-5\"/>");
            out.println("                </svg>");
            out.println("            </div>");
            out.println("            <div>");
            out.println("                <div class=\"brand-title\">Student Management System</div>");
            out.println("                <div class=\"brand-subtitle\">Academic Records &amp; Administration</div>");
            out.println("            </div>");
            out.println("        </a>");
            out.println("        <div class=\"nav-actions\">");
            out.println("            <a href=\"student.html\" class=\"btn btn-outline\">&larr; Dashboard</a>");
            out.println("            <a href=\"viewstudents\" class=\"btn btn-dark\">All Students</a>");
            out.println("            <a href=\"index.html\" class=\"btn btn-outline\">Sign Out</a>");
            out.println("        </div>");
            out.println("    </div>");
            out.println("</header>");
        }
    }

    public static void writePageEnd(PrintWriter out) {
        out.println("</body>");
        out.println("</html>");
    }

    public static void writeStatusPage(
            PrintWriter out,
            String pageTitle,
            boolean showNav,
            boolean success,
            String heading,
            String messageHtml,
            String backHref,
            String backLabel) {
        writePageStart(out, pageTitle, showNav);
        out.println("<main class=\"container\">");
        out.println("    <section class=\"card result-card\">");
        out.println("        <div class=\"alert " + (success ? "alert-success" : "alert-danger") + "\">");
        out.println("            <div>");
        out.println("                <h2>" + escapeHtml(heading) + "</h2>");
        if (messageHtml != null && !messageHtml.isEmpty()) {
            out.println("                <p>" + messageHtml + "</p>");
        }
        out.println("            </div>");
        out.println("        </div>");
        out.println("        <div class=\"action-bar\">");
        out.println("            <a href=\"" + escapeHtml(backHref) + "\" class=\"btn btn-primary\">" + escapeHtml(backLabel) + "</a>");
        if (showNav) {
            out.println("            <a href=\"viewstudents\" class=\"btn btn-outline\">View All Students</a>");
        }
        out.println("        </div>");
        out.println("    </section>");
        out.println("</main>");
        writePageEnd(out);
    }

    public static void writeStudentTableStart(PrintWriter out) {
        out.println("<div class=\"table-card\">");
        out.println("    <div class=\"table-responsive\">");
        out.println("        <table class=\"data-table\">");
        out.println("            <thead>");
        out.println("                <tr>");
        out.println("                    <th>Student ID</th>");
        out.println("                    <th>Name</th>");
        out.println("                    <th>Age</th>");
        out.println("                    <th>Marks</th>");
        out.println("                </tr>");
        out.println("            </thead>");
        out.println("            <tbody>");
    }

    public static void writeStudentRow(PrintWriter out, int id, String name, int age, int marks) {
        out.println("                <tr>");
        out.println("                    <td><span class=\"pill\">#" + id + "</span></td>");
        out.println("                    <td><strong>" + escapeHtml(name) + "</strong></td>");
        out.println("                    <td>" + age + "</td>");
        out.println("                    <td>" + marks + "</td>");
        out.println("                </tr>");
    }

    public static void writeStudentTableEnd(PrintWriter out) {
        out.println("            </tbody>");
        out.println("        </table>");
        out.println("    </div>");
        out.println("</div>");
    }

    public static String escapeHtml(String input) {
        if (input == null) {
            return "";
        }
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
