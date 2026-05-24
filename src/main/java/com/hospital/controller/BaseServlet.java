package com.hospital.controller;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public abstract class BaseServlet extends HttpServlet {
    protected int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (Exception exception) {
            return 0;
        }
    }

    protected double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception exception) {
            return 0.0;
        }
    }

    protected void flash(HttpServletRequest request, String message, String type) {
        HttpSession session = request.getSession();
        session.setAttribute("flashMessage", message);
        session.setAttribute("flashType", type);
    }

    protected String redirectPath(HttpServletRequest request, String path) {
        return request.getContextPath() + path;
    }
}
