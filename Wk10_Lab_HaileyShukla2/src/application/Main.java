/*
 * Main code for the form
 * author: HaileyShukla
 * Lab10 
 */
package application;

import java.sql.SQLException;
import java.time.LocalDate;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        ApplicantDao applicantDao = new ApplicantDao();

        primaryStage.setTitle("Employment Application");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Text scenetitle = new Text("Add Applicant");
        scenetitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        grid.add(scenetitle, 0, 0, 2, 1);

        Label fullNameLbl = new Label("Full Name:");
        grid.add(fullNameLbl, 0, 1);

        TextField fullNameTf = new TextField();
        grid.add(fullNameTf, 1, 1);

        Label addrLbl = new Label("Current Address:");
        grid.add(addrLbl, 0, 2);

        TextField addrTf = new TextField();
        grid.add(addrTf, 1, 2);

        Label contactLbl = new Label("Contact Number:");
        grid.add(contactLbl, 0, 3);

        TextField contactTf = new TextField();
        grid.add(contactTf, 1, 3);

        Label emailLbl = new Label("Email Address:");
        grid.add(emailLbl, 0, 4);

        TextField emailTf = new TextField();
        grid.add(emailTf, 1, 4);

        Label eduLbl = new Label("Highest Education:");
        grid.add(eduLbl, 0, 5);

        TextField eduTf = new TextField();
        grid.add(eduTf, 1, 5);

        Label genderLbl = new Label("Gender:");
        grid.add(genderLbl, 0, 6);

        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton maleRb = new RadioButton("Male");
        maleRb.setToggleGroup(genderGroup);
        RadioButton femRb = new RadioButton("Female");
        femRb.setToggleGroup(genderGroup);
        RadioButton othRb = new RadioButton("Other");
        othRb.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(10, maleRb, femRb, othRb);
        grid.add(genderBox, 1, 6);

        Label dateLbl = new Label("Date Available:");
        grid.add(dateLbl, 0, 7);

        DatePicker datePicker = new DatePicker();
        grid.add(datePicker, 1, 7);

        Label posLbl = new Label("Desired Position:");
        grid.add(posLbl, 0, 8);

        TextField posTf = new TextField();
        grid.add(posTf, 1, 8);

        Label salLbl = new Label("Desired Salary:");
        grid.add(salLbl, 0, 9);

        TextField salTf = new TextField();
        grid.add(salTf, 1, 9);

        Label authLbl = new Label("Authorized to work?");
        grid.add(authLbl, 0, 10);

        ToggleGroup authGroup = new ToggleGroup();
        RadioButton authYes = new RadioButton("Yes");
        authYes.setToggleGroup(authGroup);
        RadioButton authNo = new RadioButton("No");
        authNo.setToggleGroup(authGroup);
        HBox authBox = new HBox(10, authYes, authNo);
        grid.add(authBox, 1, 10);

        Label relLbl = new Label("Relatives here?");
        grid.add(relLbl, 0, 11);

        ToggleGroup relGroup = new ToggleGroup();
        RadioButton relYes = new RadioButton("Yes");
        relYes.setToggleGroup(relGroup);
        RadioButton relNo = new RadioButton("No");
        relNo.setToggleGroup(relGroup);
        HBox relBox = new HBox(10, relYes, relNo);
        grid.add(relBox, 1, 11);

        Label relDetLbl = new Label("If yes, explain:");
        grid.add(relDetLbl, 0, 12);

        TextField relDetTf = new TextField();
        grid.add(relDetTf, 1, 12);

        CheckBox agreeCb = new CheckBox("I agree to company policies and certify info is accurate.");
        grid.add(agreeCb, 1, 13);

        Label sigLbl = new Label("Applicant's Signature:");
        grid.add(sigLbl, 0, 14);

        TextField sigTf = new TextField();
        grid.add(sigTf, 1, 14);

        Button saveButton = new Button("Save");
        grid.add(saveButton, 1, 15);

        //save button logic
        saveButton.setOnAction(e -> {
            String fullName = fullNameTf.getText().trim();
            if (fullName.isEmpty() || !agreeCb.isSelected()) {
                alert("Error", "Full Name and Agreement are required!", AlertType.ERROR);
                return;
            }

            Double salary = null;
            String s = salTf.getText().trim();
            if (!s.isEmpty()) {
                try {
                    salary = Double.parseDouble(s);
                } catch (NumberFormatException ex) {
                    alert("Error", "Salary must be numeric!", AlertType.ERROR);
                    return;
                }
            }

            Applicant a = new Applicant();
            a.setFullName(fullName);
            a.setAddressLine(addrTf.getText().trim());
            a.setContactNumber(contactTf.getText().trim());
            a.setEmail(emailTf.getText().trim());
            a.setEducation(eduTf.getText().trim());
            a.setGender(maleRb.isSelected() ? "Male" : femRb.isSelected() ? "Female" : othRb.isSelected() ? "Other" : null);
            a.setDateAvailable(datePicker.getValue());
            a.setDesiredPosition(posTf.getText().trim());
            a.setDesiredSalary(salary);
            a.setAuthorizedWork(authYes.isSelected());
            a.setHasRelatives(relYes.isSelected());
            a.setRelativesDetail(relDetTf.getText().trim());
            a.setSignatureText(sigTf.getText().trim());

            try {
                int rows = applicantDao.save(a);
                if (rows > 0)
                    alert("Save", "Application submitted successfully!", AlertType.INFORMATION);
                else
                    alert("Error", "Insert failed!", AlertType.ERROR);
            } catch (SQLException ex) {
                alert("SQL Error", ex.getMessage(), AlertType.ERROR);
            }
        });

        Scene scene = new Scene(grid, 700, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void alert(String title, String message, AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
