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

public class RegisterServletTestNG extends ServletMocks {
    @Test(groups = {"smoke", "regression"})
    public void tn05_validRegistration() throws Exception {
        AuthService auth = mock(AuthService.class);
        fields("Pass01");

        new RegisterServlet(auth).doPost(request, response);

        verify(auth).register("new_user", "new@example.com", "Pass01", "Pass01");
        verify(response).sendRedirect("/shop/login?registered=true");
    }

    @Test(groups = "regression")
    public void tn06_mismatchedConfirmation() throws Exception {
        AuthService auth = mock(AuthService.class);
        fields("Pass02");
        when(auth.register("new_user", "new@example.com", "Pass01", "Pass02"))
                .thenThrow(new IllegalArgumentException("Mismatch"));

        new RegisterServlet(auth).doPost(request, response);

        verify(request).setAttribute("error", "Mismatch");
        verify(request).setAttribute("username", "new_user");
        verify(request).setAttribute("email", "new@example.com");
        verify(dispatcher).forward(request, response);
    }

    @Test(groups = "regression")
    public void tn07_registrationForm() throws Exception {
        new RegisterServlet(mock(AuthService.class)).doGet(request, response);
        verify(request).getRequestDispatcher("/WEB-INF/views/register.jsp");
        verify(dispatcher).forward(request, response);
    }

    private void fields(String confirmation) {
        when(request.getParameter("username")).thenReturn("new_user");
        when(request.getParameter("email")).thenReturn("new@example.com");
        when(request.getParameter("password")).thenReturn("Pass01");
        when(request.getParameter("confirmPassword")).thenReturn(confirmation);
    }
}
