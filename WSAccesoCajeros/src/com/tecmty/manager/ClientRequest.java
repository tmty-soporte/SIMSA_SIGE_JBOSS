package com.tecmty.manager;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

public class ClientRequest implements Filter {

    public static HttpServletRequest GLOBAL_REQUEST;
    
    public void init(javax.servlet.FilterConfig p1) { }

    public void doFilter(javax.servlet.ServletRequest p1, javax.servlet.ServletResponse p2, javax.servlet.FilterChain p3) throws IOException, 
                                                              ServletException {
        GLOBAL_REQUEST = (HttpServletRequest) p1;
        p3.doFilter(p1,p2);
    }

    public void destroy() { }
}
