package com.plsplay.plsplayauth.dao;

import com.plsplay.plsplayauth.dto.UserRecord;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JdbcUserDao implements UserDao {

	private final JdbcTemplate jdbcTemplate;

	public JdbcUserDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private static final RowMapper<UserRecord> MAPPER = new RowMapper<UserRecord>() {
		@Override
		public UserRecord mapRow(ResultSet rs, int rowNum) throws SQLException {
			return new UserRecord(
					rs.getLong("id"),
					rs.getObject("uuid", java.util.UUID.class),
					rs.getString("email"),
					rs.getString("mobile_phone"),
					rs.getString("password"),
					rs.getString("role"),
					rs.getBoolean("must_change_password"),
					rs.getBoolean("deleted")
			);
		}
	};

	@Override
	public Optional<UserRecord> findByMobilePhone(String mobilePhone) {
		String sql = "select id, uuid, email, mobile_phone, \"password\", \"role\", must_change_password, deleted from app_users.users where mobile_phone = ? and deleted = false";
		return jdbcTemplate.query(sql, MAPPER, mobilePhone).stream().findFirst();
	}

	@Override
	public Optional<UserRecord> findById(Long id) {
		String sql = "select id, uuid, email, mobile_phone, \"password\", \"role\", must_change_password, deleted from app_users.users where id = ? and deleted = false";
		return jdbcTemplate.query(sql, MAPPER, id).stream().findFirst();
	}

	@Override
	public Optional<UserRecord> findByUuid(UUID uuid) {
		String sql = "select id, uuid, email, mobile_phone, \"password\", \"role\", must_change_password, deleted from app_users.users where uuid = ? and deleted = false";
		return jdbcTemplate.query(sql, MAPPER, uuid).stream().findFirst();
	}

	@Override
	public boolean existsByMobilePhone(String mobilePhone) {
		final String sql = """
        SELECT EXISTS (
            SELECT 1
            FROM app_users.users
            WHERE mobile_phone = ? AND deleted = false
        )
        """;
		return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, mobilePhone));
	}

	@Override
	public Long insertUser(String emailNullable, String mobilePhone, String passwordHash, String role) {
		String sql = "insert into app_users.users(email, mobile_phone, \"password\", \"role\") values(?, ?, ?, ?) returning id";
		return jdbcTemplate.queryForObject(sql, Long.class, emailNullable, mobilePhone, passwordHash, role);
	}
}


