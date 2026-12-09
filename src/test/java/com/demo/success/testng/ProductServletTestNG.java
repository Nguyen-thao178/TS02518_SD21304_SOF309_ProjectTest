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

public class ProductServletTestNG extends ServletMocks {
    @Test(groups = {"smoke", "regression"})
    public void tn08_anonymousGet() throws Exception {
        ProductService products = mock(ProductService.class);
        new ProductServlet(products).doGet(request, response);
        verify(response).sendRedirect("/shop/login");
        verifyNoInteractions(products);
    }

    @Test(groups = "regression")
    public void tn09_search() throws Exception {
        signedIn();
        ProductService products = mock(ProductService.class);
        List<Product> results = List.of(new Product());
        when(request.getParameter("keyword")).thenReturn("sp001");
        when(products.search("sp001")).thenReturn(results);
        new ProductServlet(products).doGet(request, response);
        verify(request).setAttribute("products", results);
        verify(request).getRequestDispatcher("/WEB-INF/views/products.jsp");
        verify(dispatcher).forward(request, response);
    }

    @Test(groups = "regression")
    public void tn10_create() throws Exception {
        signedIn();
        productForm("", "1000");
        ProductService products = mock(ProductService.class);
        new ProductServlet(products).doPost(request, response);
        verify(products).create("NEW", "Widget", 1000, 0, "Tools");
        verify(request).setAttribute("success", "Them san pham thanh cong!");
        verify(dispatcher).forward(request, response);
    }

    @Test(groups = "regression")
    public void tn11_update() throws Exception {
        signedIn();
        productForm("1", "1000");
        ProductService products = mock(ProductService.class);
        new ProductServlet(products).doPost(request, response);
        verify(products).update(1, "NEW", "Widget", 1000, 0, "Tools");
        verify(request).setAttribute("success", "Cap nhat san pham thanh cong!");
    }

    @Test(groups = "regression")
    public void tn12_invalidNumericInput() throws Exception {
        signedIn();
        productForm("", "abc");
        ProductService products = mock(ProductService.class);
        new ProductServlet(products).doPost(request, response);
        verify(products, never()).create(anyString(), anyString(), anyDouble(), anyInt(), anyString());
        verify(request).setAttribute("error", "Gia hoac so luong phai la so hop le");
    }

    @Test(groups = "regression")
    public void tn13_editForm() throws Exception {
        signedIn();
        when(request.getParameter("action")).thenReturn("edit");
        when(request.getParameter("id")).thenReturn("1");
        ProductService products = mock(ProductService.class);
        Product product = new Product();
        when(products.findById(1)).thenReturn(Optional.of(product));

        new ProductServlet(products).doGet(request, response);

        verify(request).setAttribute("editingProduct", product);
        verify(dispatcher).forward(request, response);
    }

    @DataProvider
    public Object[][] deletionOutcomes() {
        return new Object[][]{
            {true, "success", "Xoa san pham thanh cong!"},
            {false, "error", "Khong tim thay san pham de xoa"}
        };
    }

    @Test(groups = "regression", dataProvider = "deletionOutcomes")
    public void tn14_delete(boolean deleted, String attribute, String message) throws Exception {
        signedIn();
        when(request.getParameter("action")).thenReturn("delete");
        when(request.getParameter("id")).thenReturn("1");
        ProductService products = mock(ProductService.class);
        when(products.delete(1)).thenReturn(deleted);

        new ProductServlet(products).doGet(request, response);

        verify(products).delete(1);
        verify(request).setAttribute(attribute, message);
    }
}
