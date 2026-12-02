package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.Student;

import java.util.List;

public class StudentView {

    private static final double SIDEBAR_WIDTH = 220.0;
    private static final double MENU_BUTTON_HEIGHT = 42.0;
    private static final double SEARCH_BAR_HEIGHT = 45.0;
    private static final double STAT_CARD_WIDTH = 200.0;

    private final BorderPane root;

    private TextField searchField;
    private Button searchButton;
    private TableView<Student> studentTable;

    private Button homeButton;
    private Button studentsButton;
    private Button reportsButton;
    private Button settingsButton;
    private Button logoutButton;

    private Button addButton;
    private Button editButton;
    private Button deleteButton;
    private Button viewButton;

    private Label totalValue;
    private Label excellentValue;
    private Label atRiskValue;

    public StudentView() {
        this.root = new BorderPane();
        initializeUI();
    }

    private void initializeUI() {
        root.getStyleClass().add("main-container");
        root.setTop(buildHeader());
        root.setLeft(buildSidebar());
        root.setCenter(buildMainContent());
    }

    private HBox buildHeader() {
        Label logo = new Label("FCI STUDENT CARE");
        logo.getStyleClass().add("header-logo");

        Label subtitle = new Label("Student Management System");
        subtitle.getStyleClass().add("header-subtitle");

        VBox branding = new VBox(3, logo, subtitle);

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Label userStatus = new Label("Admin  ● Online");
        userStatus.getStyleClass().add("user-status");

        HBox header = new HBox(20, branding, headerSpacer, userStatus);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(15, 25, 15, 25));
        header.getStyleClass().add("top-header");

        return header;
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(SIDEBAR_WIDTH);
        sidebar.getStyleClass().add("sidebar");

        Label dashboardTitle = createSectionLabel("DASHBOARD");
        homeButton = createMenuButton("🏠  Home");
        studentsButton = createMenuButton("🎓  Students");
        reportsButton = createMenuButton("📊  Reports");

        Label managementTitle = createSectionLabel("MANAGEMENT");
        addButton = createMenuButton("➕  Add Student");
        editButton = createMenuButton("✏  Edit Student");
        deleteButton = createMenuButton("🗑  Delete Student");
        viewButton = createMenuButton("👁  View Student");
        settingsButton = createMenuButton("⚙  Settings");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        logoutButton = createMenuButton("🚪  Logout");
        logoutButton.getStyleClass().add("logout-button");

        sidebar.getChildren().addAll(
                dashboardTitle,
                homeButton,
                studentsButton,
                reportsButton,
                managementTitle,
                addButton,
                editButton,
                deleteButton,
                viewButton,
                settingsButton,
                spacer,
                logoutButton
        );

        return sidebar;
    }

    private Label createSectionLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("sidebar-section-title");
        return label;
    }

    private Button createMenuButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(MENU_BUTTON_HEIGHT);
        button.setAlignment(Pos.CENTER_LEFT);
        button.getStyleClass().add("menu-button");
        return button;
    }

    private VBox buildMainContent() {
        Label title = new Label("Student Search");
        title.getStyleClass().add("page-title");

        Label description = new Label("Search and manage registered students");
        description.getStyleClass().add("page-description");

        VBox titleSection = new VBox(5, title, description);

        HBox searchSection = buildSearchSection();
        HBox statisticsSection = buildStatisticsSection();

        Label tableTitle = new Label("Registered Students");
        tableTitle.getStyleClass().add("section-heading");

        TableView<Student> table = buildStudentTable();
        VBox.setVgrow(table, Priority.ALWAYS);

        VBox content = new VBox(20, titleSection, searchSection, statisticsSection, tableTitle, table);
        content.setPadding(new Insets(30));
        content.getStyleClass().add("content-area");

        return content;
    }

    private HBox buildSearchSection() {
        searchField = new TextField();
        searchField.setPromptText("Search student name...");
        searchField.setPrefHeight(SEARCH_BAR_HEIGHT);
        searchField.setOnAction(event -> searchButton.fire());
        HBox.setHgrow(searchField, Priority.ALWAYS);

        searchButton = new Button("Search");
        searchButton.setPrefHeight(SEARCH_BAR_HEIGHT);
        searchButton.getStyleClass().add("primary-button");

        HBox searchBox = new HBox(10, searchField, searchButton);
        searchBox.setAlignment(Pos.CENTER_LEFT);

        return searchBox;
    }

    private HBox buildStatisticsSection() {
        totalValue = new Label("0");
        excellentValue = new Label("0");
        atRiskValue = new Label("0");

        return new HBox(15,
                buildStatCard("Total Students", totalValue),
                buildStatCard("Excellent (GPA ≥ 3.5)", excellentValue),
                buildStatCard("At Risk (GPA < 2.0)", atRiskValue)
        );
    }

    private VBox buildStatCard(String title, Label valueLabel) {
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("stat-card-title");
        valueLabel.getStyleClass().add("stat-card-value");

        VBox card = new VBox(8, titleLabel, valueLabel);
        card.setPadding(new Insets(15));
        card.setPrefWidth(STAT_CARD_WIDTH);
        card.getStyleClass().add("stat-card");

        return card;
    }

    public void updateStatistics(int total, int excellent, int atRisk) {
        totalValue.setText(String.valueOf(total));
        excellentValue.setText(String.valueOf(excellent));
        atRiskValue.setText(String.valueOf(atRisk));
    }

    private TableView<Student> buildStudentTable() {
        studentTable = new TableView<>();
        studentTable.setPlaceholder(new Label("No students available to display."));

        TableColumn<Student, Integer> idColumn = createColumn("ID", "id", 70);
        TableColumn<Student, String> nameColumn = createColumn("Student", "name", 250);
        TableColumn<Student, Integer> ageColumn = createColumn("Age", "age", 100);
        TableColumn<Student, Double> gpaColumn = createColumn("GPA", "gpa", 100);
        TableColumn<Student, String> statusColumn = createColumn("Status", "status", 180);

        studentTable.getColumns().addAll(
                List.of(idColumn, nameColumn, ageColumn, gpaColumn, statusColumn)
        );

        studentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        return studentTable;
    }

    private <T> TableColumn<Student, T> createColumn(String header, String propertyName, double width) {
        TableColumn<Student, T> column = new TableColumn<>(header);
        column.setCellValueFactory(new PropertyValueFactory<>(propertyName));
        column.setPrefWidth(width);
        return column;
    }

    public BorderPane getRoot() {
        return root;
    }

    public TextField getSearchField() {
        return searchField;
    }

    public Button getSearchButton() {
        return searchButton;
    }

    public Button getHomeButton() {
        return homeButton;
    }

    public Button getStudentsButton() {
        return studentsButton;
    }

    public Button getReportsButton() {
        return reportsButton;
    }

    public Button getSettingsButton() {
        return settingsButton;
    }

    public Button getLogoutButton() {
        return logoutButton;
    }

    public TableView<Student> getStudentTable() {
        return studentTable;
    }

    public Button getAddButton() {
        return addButton;
    }

    public Button getEditButton() {
        return editButton;
    }

    public Button getDeleteButton() {
        return deleteButton;
    }

    public Button getViewButton() {
        return viewButton;
    }
}