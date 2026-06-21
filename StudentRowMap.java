package maven.Spring_Jdbc;



import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class StudentRowMap implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

      Student s = new Student();

        s.setId(rs.getInt("id"));
        s.setName(rs.getString("name"));
        s.setVillage(rs.getString("villege"));
        s.setPincode(rs.getInt("pincode"));
        s.setState(rs.getString("state"));

        return s;
    }
}
