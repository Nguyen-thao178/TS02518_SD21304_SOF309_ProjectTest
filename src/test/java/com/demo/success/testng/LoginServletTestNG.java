package com.demo.success.testng;

import com.demo.model.*;
import com.demo.service.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import java.util.List;
import java.util.Optional;
import org.testng.annotations.*;
import static org.mockito.Mockito.*;
import com.demo.servlet.*;

public class LoginServletTestNG extends ServletMocks {
    @Test(groups = {"smoke", "regression"})
    public void tn01_validLogin() throws Exception {
        AuthService auth = mock(AuthService.class);
        User user = new User();
        when(request.getParameter("username")).thenReturn("admin");
        when(request.getParameter("password")).thenReturn("Admin@123");
        when(request.getSession(true)).thenReturn(session);
        when(auth.login("admin", "Admin@123")).thenReturn(user);

        new LoginServlet(auth).doPost(request, response);

        verify(session).setAttribute("currentUser", user);
        verify(response).sendRedirect("/shop/products");
    }

    @Test(groups = "regression")
    public void tn02_lockedLogin() throws Exception {
        AuthService auth = mock(AuthService.class);
        when(request.getParameter("username")).thenReturn("lockeduser");
        when(request.getParameter("password")).thenReturn("Lock@123");
        when(auth.login("lockeduser", "Lock@123")).thenThrow(new IllegalStateException("Locked"));

        new LoginServlet(auth).doPost(request, response);

        verify(request).setAttribute("error", "Locked");
        verify(request, never()).getSession(true);
        verify(request).getRequestDispatcher("/WEB-INF/views/login.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test(groups = "regression")
    public void tn03_registrationBanner() throws Exception {
        when(request.getParameter("registered")).thenReturn("true");
        new LoginServlet(mock(AuthService.class)).doGet(request, response);
        verify(request).setAttribute("success", "Dang ky thanh cong! Vui long dang nhap.");
        verify(request).getRequestDispatcher("/WEB-INF/views/login.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test(groups = "regression")
    public void tn04_logout() throws Exception {
        when(request.getSession(false)).thenReturn(session);
        new LogoutServlet().doGet(request, response);
        verify(session).invalidate();
        verify(response).sendRedirect("/shop/login");
    }
}
