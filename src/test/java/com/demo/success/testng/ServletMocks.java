package com.demo.success.testng;

import com.demo.model.*;
import com.demo.service.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import java.util.List;
import java.util.Optional;
import org.testng.annotations.*;
import static org.mockito.Mockito.*;

public class ServletMocks {
    protected HttpServletRequest request;
    protected HttpServletResponse response;
    protected HttpSession session;
    protected RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void createMocks() {
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(request.getContextPath()).thenReturn("/shop");
        when(request.getRequestDispatcher(anyString())).thenReturn(dispatcher);
    }

    protected void signedIn() {
        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(new User());
    }

    protected void productForm(String id, String price) {
        when(request.getParameter("id")).thenReturn(id);
        when(request.getParameter("code")).thenReturn("NEW");
        when(request.getParameter("name")).thenReturn("Widget");
        when(request.getParameter("price")).thenReturn(price);
        when(request.getParameter("quantity")).thenReturn("0");
        when(request.getParameter("category")).thenReturn("Tools");
    }
}
