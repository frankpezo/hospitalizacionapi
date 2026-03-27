package com.hospitalizacionapi.hospitalizacionapi.config.security;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.hospitalizacionapi.hospitalizacionapi.service.access.AccessService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AccessControllerInterceptor implements HandlerInterceptor {
	private final AccessService accessService;

	public AccessControllerInterceptor(AccessService accessService) {
		this.accessService = accessService;
	}

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		if (!(handler instanceof HandlerMethod)) {
			return true;
		}

		HandlerMethod hm = (HandlerMethod) handler;

		RequireAccess annotation = hm.getMethodAnnotation(RequireAccess.class);
		if (annotation == null)
			return true;

		HttpSession session = request.getSession(false);
		if (session == null) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "SESSIÓN NO INICIADA");
			return false;
		}

		String idPersonal = (String) session.getAttribute("ID_PERSONAL");
		if (idPersonal == null || idPersonal.isBlank()) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "SESSIÓN INVÁLIDA");
			return false;
		}

		String idArea = request.getHeader("X-AREA-ID");
		if (idArea == null || idArea.isBlank()) {
			Object sessionArea = session.getAttribute("ID_AREA");
			if (sessionArea != null)
				idArea = sessionArea.toString();

		}

		if (idArea == null || idArea.isBlank()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "FALTA X-AREA-ID");
			return false;
		}

		boolean allowed = accessService.hasAccess(idPersonal, idArea, annotation.value());
		if (!allowed) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "No tiene acceso al módulo");
			return false;
		}
		return true;
	}
}
