package br.com.matheus.controller.actions;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface ActionsCommander {
    void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException;
}