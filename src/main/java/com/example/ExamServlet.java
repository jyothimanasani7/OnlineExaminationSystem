package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String[] CORRECT_ANSWERS = {"b", "a", "c", "b", "a"};

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String studentName = request.getParameter("studentName");
        if (studentName == null || studentName.trim().isEmpty()) {
            studentName = "Student";
        }

        int score = 0;
        for (int i = 0; i < CORRECT_ANSWERS.length; i++) {
            String submittedAnswer = request.getParameter("q" + (i + 1));
            if (CORRECT_ANSWERS[i].equals(submittedAnswer)) {
                score++;
            }
        }

        int totalQuestions = CORRECT_ANSWERS.length;
        int percentage = (score * 100) / totalQuestions;

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>Exam Result</title>");
        out.println("<style>body{font-family:Arial,sans-serif;background:#f3f6fb;margin:0;padding:40px 16px;}");
        out.println(".card{max-width:560px;margin:auto;background:white;padding:30px;border-radius:12px;box-shadow:0 3px 14px #0001;text-align:center;}");
        out.println("h1{color:#17365d}.score{font-size:28px;font-weight:bold;color:#176b45;margin:22px 0;}");
        out.println("a{display:inline-block;background:#17365d;color:white;padding:11px 18px;border-radius:6px;text-decoration:none;}</style></head><body>");
        out.println("<div class='card'><h1>Examination Result</h1>");
        out.println("<p>Student: <strong>" + escapeHtml(studentName.trim()) + "</strong></p>");
        out.println("<div class='score'>Your Score: " + score + " / " + totalQuestions + "</div>");
        out.println("<p>Percentage: " + percentage + "%</p>");
        out.println("<p>Each question carries 1 mark.</p>");
        out.println("<a href='index.html'>Take Exam Again</a></div></body></html>");
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
