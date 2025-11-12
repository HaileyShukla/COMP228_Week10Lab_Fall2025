/*
 * Applicant info for the database connection
 * author: HaileyShukla
 * Lab10 
 */
package application;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ApplicantDao {

    public int save(Applicant a) throws SQLException {
        String sql = " INSERT INTO applicants (full_name, address_line, contact_number, email, education, gender, date_available, desired_position, desired_salary, authorized_work,has_relatives, relatives_detail, signature_text) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        try (Connection conn = Database.getDBConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int i = 1;
            ps.setString(i++, a.getFullName());
            ps.setString(i++, a.getAddressLine());
            ps.setString(i++, a.getContactNumber());
            ps.setString(i++, a.getEmail());
            ps.setString(i++, a.getEducation());
            ps.setString(i++, a.getGender());
            if (a.getDateAvailable() != null) {
                ps.setDate(i++, Date.valueOf(a.getDateAvailable()));
            } else {
                ps.setDate(i++, null);
            }
            ps.setString(i++, a.getDesiredPosition());
            if (a.getDesiredSalary() != null) {
                ps.setBigDecimal(i++, java.math.BigDecimal.valueOf(a.getDesiredSalary()));
            } else {
                ps.setBigDecimal(i++, null);
            }
            ps.setBoolean(i++, a.isAuthorizedWork());
            ps.setBoolean(i++, a.isHasRelatives());
            ps.setString(i++, a.getRelativesDetail());
            ps.setString(i++, a.getSignatureText());

            return ps.executeUpdate(); //returns number of rows (1 if success)
        }
    }
}
