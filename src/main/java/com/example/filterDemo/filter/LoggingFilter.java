package com.example.filterDemo.filter;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoggingFilter implements Filter
{

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException
    {
        // Record the time before the request enters the application.
        long startTime = System.currentTimeMillis();

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        HttpServletResponse httpServletResponse =
                (HttpServletResponse)servletResponse;

        // Set a unique ID before passing the request to the rest of the application.
        // Once the response has traveled through the controller and service layers and is returning back through the filter chain,
        // it becomes (read-only) making it impossible to add new headers

        // A unique ID makes it easier to trace and debug a specific API call.
        String requestID = UUID.randomUUID().toString();
        // Add the request ID to the response headers.
        httpServletResponse.setHeader("X-Request-ID", requestID);

        // Log the incoming request method and URL.
        System.out.println("Incoming Request : "
                + httpServletRequest.getMethod() + " "
                + httpServletRequest.getRequestURI());

        filterChain.doFilter(servletRequest, servletResponse);

        long duration = System.currentTimeMillis() - startTime;

        // Log the response status after the request completes.
        System.out.println("Response Status "
                + httpServletResponse.getStatus());

        // Log how long the request took to complete.
        System.out.println("API Response Time : " + duration);

    }
}
