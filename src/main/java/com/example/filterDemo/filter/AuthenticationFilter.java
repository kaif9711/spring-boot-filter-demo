package com.example.filterDemo.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthenticationFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException
    {
        // initializing and typecasting generic servletRequest to extract http method parameters
        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        // initializing and typecasting generic servletResponse to extract http method parameters
        HttpServletResponse httpServletResponse =
                (HttpServletResponse)servletResponse;

        String token = httpServletRequest.getHeader("token");

        // Stop the request when the token is missing or invalid.
        //check in Headers on Postman
        if(token==null || !token.equals("12345"))
        {
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // Continue to the next filter or controller when authentication succeeds.
        filterChain.doFilter(servletRequest, servletResponse);


    }
}
