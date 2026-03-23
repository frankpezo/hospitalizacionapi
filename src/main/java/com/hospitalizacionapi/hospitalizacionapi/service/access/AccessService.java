package com.hospitalizacionapi.hospitalizacionapi.service.access;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class AccessService {
	private final JdbcTemplate jdbcTemplate;

	public AccessService(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<Integer> findAccessIds(String idPersonal, String idArea) {
		String sql = """
				SELECT a.id_acceso
				FROM accesos_menu a
				JOIN accesos_user u
					ON u.id_acceso = a.id_acceso
				WHERE u.id_personal = ? and a.id_area=?
				ORDER BY a.id_acceso
				  """;

		return jdbcTemplate.query(
				sql,
				(rs, column) -> rs.getInt("id_acceso"),
				idPersonal,
				idArea);
	}

	public boolean hasAccess(String idPersonal, String idArea, int requiredAccessId) {
		String sql = """
				     SELECT COUNT(1)
				     FROM accesos_menu a
				     JOIN accesos_user u
				     	ON u.id_acceso = a.id_acceso
				     WHERE u.id_personal=? AND a.id_area=? AND a.id_acceso=?
				""";

		Integer count = jdbcTemplate.queryForObject(
				sql,
				Integer.class,
				idPersonal,
				idArea,
				requiredAccessId);
		return count != null && count > 0;
	}

}
