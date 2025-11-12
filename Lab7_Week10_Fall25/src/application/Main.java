package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.time.LocalDate;

public class Main extends Application {
    
    private EmploymentApplicationDao applicationDao = new EmploymentApplicationDao();
    
    // Form fields
    private TextField fullNameField;
    private TextArea addressArea;
    private TextField contactField;
    private TextField educationField;
    private TextField emailField;
    private ComboBox<String> genderComboBox;
    private DatePicker datePicker;
    private TextField positionField;
    private TextField salaryField;
    private ToggleGroup workAuthGroup;
    private ToggleGroup relativesGroup;
    private TextArea relativesDetailsArea;
    private TextField signatureField;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Employment Application");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Text scenetitle = new Text("Employment Application Form");
        scenetitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        grid.add(scenetitle, 0, 0, 2, 1);

        // Personal Information
        Label fullNameLabel = new Label("Full Name:");
        grid.add(fullNameLabel, 0, 1);
        fullNameField = new TextField();
        grid.add(fullNameField, 1, 1);

        Label addressLabel = new Label("Current Address:");
        grid.add(addressLabel, 0, 2);
        addressArea = new TextArea();
        addressArea.setPrefRowCount(3);
        grid.add(addressArea, 1, 2);

        Label contactLabel = new Label("Contact Number:");
        grid.add(contactLabel, 0, 3);
        contactField = new TextField();
        grid.add(contactField, 1, 3);

        Label educationLabel = new Label("Highest Education:");
        grid.add(educationLabel, 0, 4);
        educationField = new TextField();
        grid.add(educationField, 1, 4);

        Label emailLabel = new Label("Email Address:");
        grid.add(emailLabel, 0, 5);
        emailField = new TextField();
        grid.add(emailField, 1, 5);

        Label genderLabel = new Label("Gender:");
        grid.add(genderLabel, 0, 6);
        genderComboBox = new ComboBox<>();
        genderComboBox.getItems().addAll("Male", "Female", "Other");
        grid.add(genderComboBox, 1, 6);

        // Employment Eligibility
        Label dateLabel = new Label("Date Available:");
        grid.add(dateLabel, 0, 7);
        datePicker = new DatePicker();
        grid.add(datePicker, 1, 7);

        Label positionLabel = new Label("Desired Position:");
        grid.add(positionLabel, 0, 8);
        positionField = new TextField();
        grid.add(positionField, 1, 8);

        Label salaryLabel = new Label("Desired Salary:");
        grid.add(salaryLabel, 0, 9);
        salaryField = new TextField();
        grid.add(salaryField, 1, 9);

        // Work Authorization
        Label workAuthLabel = new Label("Work Authorized:");
        grid.add(workAuthLabel, 0, 10);
        workAuthGroup = new ToggleGroup();
        RadioButton workYes = new RadioButton("Yes");
        RadioButton workNo = new RadioButton("No");
        workYes.setToggleGroup(workAuthGroup);
        workNo.setToggleGroup(workAuthGroup);
        HBox workAuthBox = new HBox(10, workYes, workNo);
        grid.add(workAuthBox, 1, 10);

        // Relatives in Company
        Label relativesLabel = new Label("Has Relatives:");
        grid.add(relativesLabel, 0, 11);
        relativesGroup = new ToggleGroup();
        RadioButton relativesYes = new RadioButton("Yes");
        RadioButton relativesNo = new RadioButton("No");
        relativesYes.setToggleGroup(relativesGroup);
        relativesNo.setToggleGroup(relativesGroup);
        HBox relativesBox = new HBox(10, relativesYes, relativesNo);
        grid.add(relativesBox, 1, 11);

        Label relativesDetailsLabel = new Label("Relatives Details:");
        grid.add(relativesDetailsLabel, 0, 12);
        relativesDetailsArea = new TextArea();
        relativesDetailsArea.setPrefRowCount(2);
        grid.add(relativesDetailsArea, 1, 12);

        // Signature
        Label signatureLabel = new Label("Signature:");
        grid.add(signatureLabel, 0, 13);
        signatureField = new TextField();
        grid.add(signatureField, 1, 13);

        Button saveButton = new Button("Submit Application");
        HBox hBox = new HBox(10);
        hBox.setAlignment(Pos.BOTTOM_RIGHT);
        hBox.getChildren().add(saveButton);
        grid.add(hBox, 1, 14);

        saveButton.setOnAction(actionEvent -> {
            String fullName = fullNameField.getText().trim();
            String address = addressArea.getText().trim();
            String contact = contactField.getText().trim();
            String education = educationField.getText().trim();
            String email = emailField.getText().trim();
            String gender = genderComboBox.getValue();
            LocalDate dateAvailable = datePicker.getValue();
            String position = positionField.getText().trim();
            String salaryText = salaryField.getText().trim();
            RadioButton selectedWorkAuth = (RadioButton) workAuthGroup.getSelectedToggle();
            RadioButton selectedRelatives = (RadioButton) relativesGroup.getSelectedToggle();
            String relativesDetails = relativesDetailsArea.getText().trim();
            String signature = signatureField.getText().trim();
            
            if (!fullName.isEmpty() && !address.isEmpty() && !contact.isEmpty() && 
                !education.isEmpty() && !email.isEmpty() && gender != null && 
                dateAvailable != null && !position.isEmpty() && !salaryText.isEmpty() &&
                selectedWorkAuth != null && selectedRelatives != null && !signature.isEmpty()) {
                
                try {
                    double salary = Double.parseDouble(salaryText);
                    boolean workAuthorized = "Yes".equals(selectedWorkAuth.getText());
                    boolean hasRelatives = "Yes".equals(selectedRelatives.getText());
                    
                    if (!applicationDao.applicationExists(email)) {
                        EmploymentApplication application = this.createApplicationObject(
                            fullName, address, contact, education, email, gender, 
                            dateAvailable, position, salary, workAuthorized, 
                            hasRelatives, relativesDetails, signature
                        );
                        int applicationId = applicationDao.saveApplication(application);
                        if (applicationId > 0) {
                            this.alert("Success", "Application submitted successfully! ID: " + applicationId, AlertType.INFORMATION);
                            clearForm();
                        } else {
                            this.alert("Error", "Failed to submit application!", AlertType.ERROR);
                        }
                    } else {
                        this.alert("Error", "Application with this email already exists!", AlertType.ERROR);
                    }
                } catch (NumberFormatException e) {
                    this.alert("Error", "Please enter a valid salary amount!", AlertType.ERROR);
                } catch (Exception ex) {
                    System.out.println("Exception occurred");
                    System.out.println(ex.getMessage());
                    this.alert("Error", "An error occurred: " + ex.getMessage(), AlertType.ERROR);
                }
            } else {
                this.alert("Error", "Please complete all fields!", AlertType.ERROR);
            }
        });

        Scene scene = new Scene(grid, 600, 800);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void alert(String title, String message, AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public EmploymentApplication createApplicationObject(String fullName, String address, String contact, 
                                                        String education, String email, String gender, 
                                                        LocalDate dateAvailable, String position, double salary, 
                                                        boolean workAuthorized, boolean hasRelatives, 
                                                        String relativesDetails, String signature) {
        EmploymentApplication application = new EmploymentApplication();
        application.setFullName(fullName);
        application.setCurrentAddress(address);
        application.setContactNumber(contact);
        application.setHighestEducation(education);
        application.setEmailAddress(email);
        application.setGender(gender);
        application.setDateAvailable(dateAvailable);
        application.setDesiredPosition(position);
        application.setDesiredSalary(salary);
        application.setWorkAuthorized(workAuthorized);
        application.setHasRelatives(hasRelatives);
        application.setRelativesDetails(relativesDetails);
        application.setSignature(signature);
        return application;
    }

    private void clearForm() {
        fullNameField.clear();
        addressArea.clear();
        contactField.clear();
        educationField.clear();
        emailField.clear();
        genderComboBox.setValue(null);
        datePicker.setValue(null);
        positionField.clear();
        salaryField.clear();
        workAuthGroup.selectToggle(null);
        relativesGroup.selectToggle(null);
        relativesDetailsArea.clear();
        signatureField.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}