package com.tecmty.util;

import com.tecmty.bc.UserSession;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.NDC;


public class LogFilter implements Filter {

    private FilterConfig filterConfig = null;

    public void init(FilterConfig filterConfig) throws ServletException {
        this.filterConfig = filterConfig;
    }

    public void destroy() {
        filterConfig = null;
    }

    public void doFilter(ServletRequest request, ServletResponse response, 
                         FilterChain chain) throws IOException, 
                                                   ServletException {
        HttpSession session = ((HttpServletRequest)request).getSession();
        UserSession us = (UserSession)session.getAttribute("session.user");
        String sTmp = us != null ? us.getUserId() : "NOT LOGGED YET!!!";
        NDC.push(sTmp);
        chain.doFilter(request, response);
        NDC.pop();
    }
}
