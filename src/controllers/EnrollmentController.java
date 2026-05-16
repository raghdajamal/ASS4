package controllers;

import dao.EnrollmentDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import models.Enrollment;

import java.sql.Date;

public class EnrollmentController {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField courseIdField;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<Enrollment> table;

    @FXML
    private TableColumn<Enrollment, Integer> idColumn;

    @FXML
    private TableColumn<Enrollment, String> studentColumn;

    @FXML
    private TableColumn<Enrollment, String> courseColumn;

    @FXML
    private TableColumn<Enrollment, Date> dateColumn;

    private EnrollmentDAO dao = new EnrollmentDAO();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("id")
        );

        studentColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("studentId")
        );

        courseColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("courseId")
        );

        dateColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("enrollmentDate")
        );

        loadData();
    }

    public void loadData() {

        table.setItems(
                FXCollections.observableArrayList(
                        dao.getAll()
                )
        );
    }

    @FXML
    public void add() {

        Enrollment enrollment = new Enrollment(
                studentIdField.getText(),
                courseIdField.getText(),
                Date.valueOf(datePicker.getValue())
        );

        dao.save(enrollment);

        loadData();

        clear();
    }

    @FXML
    public void delete() {

        Enrollment enrollment =
                table.getSelectionModel().getSelectedItem();

        if (enrollment != null) {

            dao.delete(enrollment.getId());

            loadData();
        }
    }

    @FXML
    public void update() {

        Enrollment enrollment =
                table.getSelectionModel().getSelectedItem();

        if (enrollment != null) {

            enrollment.setStudentId(studentIdField.getText());

            enrollment.setCourseId(courseIdField.getText());

            enrollment.setEnrollmentDate(
                    Date.valueOf(datePicker.getValue())
            );

            dao.update(enrollment);

            loadData();

            clear();
        }
    }

    @FXML
    public void clear() {

        studentIdField.clear();

        courseIdField.clear();

        datePicker.setValue(null);
    }
}