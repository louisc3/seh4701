package com.evseminar.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * IP Whitelist Filter for Admin Dashboard
 * Only allows requests from configured IP addresses to access /admin/** paths.
 *
 * Configure allowed IPs in application.properties:
 *   admin.ip.whitelist=127.0.0.1,192.168.1.100,10.0.0.0/24
 */
@Component
public class AdminIpFilter implements Filter {

    @Value("${admin.ip.whitelist:127.0.0.1,0:0:0:0:0:0:0:1}" )
    private String whitelistConfig;

    @Value("${admin.ip.enabled:true}")
    private boolean ipFilterEnabled;

    private List<String> allowedIps;
    @Autowired
    public void init(FilterConfig filterConfig) throws ServletException {
        // Parse whitelist from config
        allowedIps = Arrays.stream(whitelistConfig.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        System.out.println("[Security] Admin IP whitelist enabled: " + ipFilterEnabled);
        System.out.println("[Security] Allowed IPs: " + allowedIps);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest ) request;
        String requestUri = httpRequest.getRequestURI( );

        // Only filter /admin/** paths
        if (!requestUri.startsWith("/admin")) {
            chain.doFilter(request, response);
            return;
        }

        // If IP filter is disabled, allow all
        if (!ipFilterEnabled) {
            chain.doFilter(request, response);
            return;
        }

        // Get client IP (supports reverse proxy)
        String clientIp = getClientIp(httpRequest );

        // Check if IP is in whitelist
        if (isIpAllowed(clientIp)) {
            chain.doFilter(request, response);
        } else {
            System.out.println("[Security] BLOCKED: IP " + clientIp + " tried to access " + requestUri);
            HttpServletResponse httpResponse = (HttpServletResponse ) response;
            httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN );
            httpResponse.setContentType("text/html;charset=UTF-8" );
            httpResponse.getWriter( ).write(
                    "<!DOCTYPE html><html><head><title>403 Forbidden</title>" +
                            "<style>body{background:#1A1A2E;color:#E0E0E0;font-family:Inter,sans-serif;" +
                            "display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}" +
                            ".box{text-align:center;padding:40px;background:#16213E;border-radius:12px;" +
                            "border:1px solid rgba(245,124,0,0.2);}" +
                            "h1{color:#EF5350;font-size:48px;margin-bottom:10px;}" +
                            "p{color:#90A4AE;font-size:16px;}" +
                            ".ip{color:#F57C00;font-weight:600;}</style></head>" +
                            "<body><div class='box'><h1>403</h1>" +
                            "<p>Access Denied</p>" +
                            "<p>Your IP address <span class='ip'>" + clientIp + "</span> is not authorized to access the Admin Panel.</p>" +
                            "<p style='margin-top:20px;'><a href='/' style='color:#42A5F5;'>Back to Home</a></p>" +
                            "</div></body></html>"
            );
        }
    }

    /**
     * Get the real client IP address.
     * Supports X-Forwarded-For header for reverse proxy (Nginx, etc.)
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
            // X-Forwarded-For may contain multiple IPs, take the first one
            return ip.split(",")[0].trim();
        }
        ip = request.getHeader("X-Real-IP");
        if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
            return ip;
        }
        return request.getRemoteAddr();
    }

    /**
     * Check if the client IP is in the whitelist.
     * Supports exact match and CIDR notation (e.g., 192.168.1.0/24)
     */
    private boolean isIpAllowed(String clientIp) {
        for (String allowed : allowedIps) {
            if (allowed.contains("/")) {
                // CIDR notation check
                if (isIpInCidr(clientIp, allowed)) {
                    return true;
                }
            } else {
                // Exact match
                if (allowed.equals(clientIp)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Check if an IP address falls within a CIDR range.
     * Example: isIpInCidr("192.168.1.50", "192.168.1.0/24") returns true
     */
    private boolean isIpInCidr(String ip, String cidr) {
        try {
            String[] parts = cidr.split("/");
            String cidrIp = parts[0];
            int prefixLength = Integer.parseInt(parts[1]);

            long ipLong = ipToLong(ip);
            long cidrIpLong = ipToLong(cidrIp);
            long mask = -(1L << (32 - prefixLength));

            return (ipLong & mask) == (cidrIpLong & mask);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Convert IPv4 address string to long value.
     */
    private long ipToLong(String ip) {
        String[] octets = ip.split("\\.");
        long result = 0;
        for (int i = 0; i < 4; i++) {
            result = (result << 8) | Integer.parseInt(octets[i]);
        }
        return result;
    }

    @Override
    public void destroy() {
        // Cleanup if needed
    }
}