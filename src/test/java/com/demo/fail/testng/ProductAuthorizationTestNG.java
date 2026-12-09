package com.demo.fail.testng;

import com.demo.model.*;
import com.demo.service.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import java.util.List;
import java.util.Optional;
import org.testng.annotations.*;
import static org.mockito.Mockito.*;
import com.demo.servlet.*;
import com.demo.success.testng.ServletMocks;

public class ProductAuthorizationTestNG extends ServletMocks {
    @Test(groups = "regression")
    public void tn15_anonymousPostMustRedirect() throws Exception {
        productForm("", "1000");
        ProductService products = mock(ProductService.class);

        new ProductServlet(products).doPost(request, response);

        verify(products, never()).create(anyString(), anyString(), anyDouble(), anyInt(), anyString());
        verify(response).sendRedirect("/shop/login");
    }
}
