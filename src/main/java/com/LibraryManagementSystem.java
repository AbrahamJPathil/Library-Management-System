package com.library;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.time.LocalDate;

public class LibraryManagementSystem extends Application {
    
    // Sample data for tables
    private ObservableList<Book> books = FXCollections.observableArrayList(
        new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", "1234567890", true),
        new Book("To Kill a Mockingbird", "Harper Lee", "Fiction", "1234567891", true),
        new Book("1984", "George Orwell", "Fiction", "1234567892", false)
    );
    
    private ObservableList<Transaction> transactions = FXCollections.observableArrayList(
        new Transaction("The Great Gatsby", "John Doe", LocalDate.now(), LocalDate.now().plusDays(14), false),
        new Transaction("1984", "Jane Smith", LocalDate.now().minusDays(10), LocalDate.now().plusDays(4), true)
    );
    
    private ObservableList<User> users = FXCollections.observableArrayList(
        new User("John Doe", "john@example.com", "Student", LocalDate.now().minusDays(30)),
        new User("Jane Smith", "jane@example.com", "Student", LocalDate.now().minusDays(15)),
        new User("Admin User", "admin@library.com", "Administrator", LocalDate.now().minusDays(100))
    );
    
    private Stage primaryStage;
    private BorderPane rootLayout;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Library Management System");
        
        initRootLayout();
        showLoginScreen();
    }
    
    private void initRootLayout() {
    rootLayout = new BorderPane();
    Scene scene = new Scene(rootLayout, 1000, 650);
    
    // Try this alternative approach
    try {
        scene.getStylesheets().add(getClass().getClassLoader().getResource("application.css").toExternalForm());
        System.out.println("CSS loaded successfully");
    } catch (Exception e) {
        System.out.println("Could not load CSS: " + e.getMessage());
    }
    
    primaryStage.setScene(scene);
    primaryStage.show();
    }
    
    private void showLoginScreen() {
        GridPane loginPane = new GridPane();
        loginPane.setAlignment(Pos.CENTER);
        loginPane.setHgap(10);
        loginPane.setVgap(10);
        loginPane.setPadding(new Insets(25, 25, 25, 25));
        
        // Title
        Label titleLabel = new Label("Library Management System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        loginPane.add(titleLabel, 0, 0, 2, 1);
        
        // Username
        Label userName = new Label("Email:");
        loginPane.add(userName, 0, 1);
        TextField userTextField = new TextField();
        loginPane.add(userTextField, 1, 1);
        
        // Password
        Label pw = new Label("Password:");
        loginPane.add(pw, 0, 2);
        PasswordField pwBox = new PasswordField();
        loginPane.add(pwBox, 1, 2);
        
        // Login button
        Button loginBtn = new Button("Sign in");
        loginBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        HBox hbBtn = new HBox(10);
        hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
        hbBtn.getChildren().add(loginBtn);
        loginPane.add(hbBtn, 1, 4);
        
        // Register link
        Hyperlink registerLink = new Hyperlink("Register here");
        loginPane.add(registerLink, 1, 5);
        
        // Event handlers
        loginBtn.setOnAction(e -> {
            // For demo purposes, navigate directly to student dashboard
            // In real app, would verify credentials and determine user type
            showStudentDashboard();
        });
        
        registerLink.setOnAction(e -> {
            // Would show registration screen in real app
            showRegistrationScreen();
        });
        
        rootLayout.setCenter(loginPane);
    }
    
    private void showRegistrationScreen() {
        VBox registrationPane = new VBox(20);
        registrationPane.setAlignment(Pos.CENTER);
        registrationPane.setPadding(new Insets(25, 25, 25, 25));
        
        Label titleLabel = new Label("Create New Account");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        
        GridPane formPane = new GridPane();
        formPane.setAlignment(Pos.CENTER);
        formPane.setHgap(10);
        formPane.setVgap(10);
        
        // Form fields
        formPane.add(new Label("Full Name:"), 0, 0);
        TextField nameField = new TextField();
        formPane.add(nameField, 1, 0);
        
        formPane.add(new Label("Email:"), 0, 1);
        TextField emailField = new TextField();
        formPane.add(emailField, 1, 1);
        
        formPane.add(new Label("Password:"), 0, 2);
        PasswordField passwordField = new PasswordField();
        formPane.add(passwordField, 1, 2);
        
        formPane.add(new Label("Confirm Password:"), 0, 3);
        PasswordField confirmPasswordField = new PasswordField();
        formPane.add(confirmPasswordField, 1, 3);
        
        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        
        Button backBtn = new Button("Back to Login");
        backBtn.setOnAction(e -> showLoginScreen());
        
        HBox buttonBox = new HBox(10, backBtn, registerBtn);
        buttonBox.setAlignment(Pos.CENTER);
        
        registrationPane.getChildren().addAll(titleLabel, formPane, buttonBox);
        rootLayout.setCenter(registrationPane);
    }
    
    private void showStudentDashboard() {
        BorderPane dashboard = new BorderPane();
        
        // Header
        HBox header = createHeader("Student Dashboard");
        dashboard.setTop(header);
        
        // Content
        TabPane tabPane = new TabPane();
        
        // Dashboard Tab
        Tab dashboardTab = new Tab("Dashboard");
        dashboardTab.setClosable(false);
        dashboardTab.setContent(createStudentDashboardContent());
        
        // Books Tab
        Tab booksTab = new Tab("Browse Books");
        booksTab.setClosable(false);
        booksTab.setContent(createBooksContent());
        
        // My Books Tab
        Tab myBooksTab = new Tab("My Books");
        myBooksTab.setClosable(false);
        myBooksTab.setContent(createMyBooksContent());
        
        tabPane.getTabs().addAll(dashboardTab, booksTab, myBooksTab);
        dashboard.setCenter(tabPane);
        
        rootLayout.setCenter(dashboard);
    }
    
    private void showAdminDashboard() {
        BorderPane dashboard = new BorderPane();
        
        // Header
        HBox header = createHeader("Admin Dashboard");
        dashboard.setTop(header);
        
        // Content
        TabPane tabPane = new TabPane();
        
        // Dashboard Tab
        Tab dashboardTab = new Tab("Dashboard");
        dashboardTab.setClosable(false);
        dashboardTab.setContent(createAdminDashboardContent());
        
        // User Management Tab
        Tab usersTab = new Tab("User Management");
        usersTab.setClosable(false);
        usersTab.setContent(createUsersContent());
        
        // Book Management Tab
        Tab booksTab = new Tab("Book Management");
        booksTab.setClosable(false);
        booksTab.setContent(createBookManagementContent());
        
        // Transactions Tab
        Tab transactionsTab = new Tab("Transactions");
        transactionsTab.setClosable(false);
        transactionsTab.setContent(createTransactionsContent());
        
        // Reports Tab
        Tab reportsTab = new Tab("Reports");
        reportsTab.setClosable(false);
        reportsTab.setContent(createReportsContent());
        
        tabPane.getTabs().addAll(dashboardTab, usersTab, booksTab, transactionsTab, reportsTab);
        dashboard.setCenter(tabPane);
        
        rootLayout.setCenter(dashboard);
    }
    
private HBox createHeader(String title) {
    HBox header = new HBox();
    header.setPadding(new Insets(15, 12, 15, 12));
    header.setStyle("-fx-background-color: #2E86AB;");
    header.setAlignment(Pos.CENTER_LEFT);
    
    Label titleLabel = new Label(title);
    titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
    
    // Spacer
    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);
    
    // Use a regular Button instead of MenuButton to avoid the JavaFX bug
    Button userButton = new Button("User Name ▼");
    userButton.setStyle("-fx-text-fill: white; -fx-background-color: transparent; -fx-border-color: transparent;");
    
    // Create a context menu for the user options
    ContextMenu userMenu = new ContextMenu();
    MenuItem profileItem = new MenuItem("Profile");
    MenuItem switchViewItem = new MenuItem("Switch to Admin View");
    MenuItem logoutItem = new MenuItem("Logout");
    
    logoutItem.setOnAction(e -> showLoginScreen());
    switchViewItem.setOnAction(e -> {
        if (title.equals("Student Dashboard")) {
            showAdminDashboard();
        } else {
            showStudentDashboard();
        }
    });
    
    userMenu.getItems().addAll(profileItem, switchViewItem, new SeparatorMenuItem(), logoutItem);
    
    // Show menu when button is clicked
    userButton.setOnAction(e -> {
        userMenu.show(userButton, Side.BOTTOM, 0, 0);
    });
    
    header.getChildren().addAll(titleLabel, spacer, userButton);
    return header;
}
    
    private VBox createStudentDashboardContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Statistics
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        
        VBox booksRead = createStatCard("Books Read", "27");
        VBox favoriteGenre = createStatCard("Favorite Genre", "Fiction");
        VBox readingProgress = createStatCard("Reading Progress", "75%");
        
        statsBox.getChildren().addAll(booksRead, favoriteGenre, readingProgress);
        
        // Overdue books alert
        VBox overdueBox = new VBox(10);
        overdueBox.setPadding(new Insets(15));
        overdueBox.setStyle("-fx-background-color: #FFF3CD; -fx-border-color: #FFEEBA; -fx-border-radius: 5;");
        
        Label overdueTitle = new Label("Overdue Books");
        overdueTitle.setStyle("-fx-font-weight: bold; -fx-text-fill: #856404;");
        
        ListView<String> overdueList = new ListView<>();
        overdueList.getItems().add("1984 - Due 3 days ago");
        overdueList.setPrefHeight(80);
        
        overdueBox.getChildren().addAll(overdueTitle, overdueList);
        
        // Currently reading section
        Label currentTitle = new Label("Currently Reading");
        currentTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        TableView<Book> currentBooksTable = new TableView<>();
        currentBooksTable.setPrefHeight(150);
        
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        
        TableColumn<Book, String> dueDateCol = new TableColumn<>("Due Date");
        dueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        
        currentBooksTable.getColumns().addAll(titleCol, dueDateCol);
        
        // Search section
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search books...");
        searchField.setPrefWidth(300);
        
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        
        searchBox.getChildren().addAll(searchField, searchBtn);
        
        content.getChildren().addAll(statsBox, overdueBox, currentTitle, currentBooksTable, searchBox);
        return content;
    }
    
    private VBox createStatCard(String title, String value) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: #F8F9FA; -fx-border-color: #DEE2E6; -fx-border-radius: 5;");
        card.setPrefWidth(150);
        
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #6C757D;");
        
        card.getChildren().addAll(valueLabel, titleLabel);
        return card;
    }
    
    private VBox createAdminDashboardContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Statistics
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        
        VBox totalUsers = createStatCard("Total Users", "153");
        VBox totalBooks = createStatCard("Total Books", "2,487");
        VBox issuedBooks = createStatCard("Issued Books", "327");
        VBox dueReturns = createStatCard("Due Returns", "28");
        
        statsBox.getChildren().addAll(totalUsers, totalBooks, issuedBooks, dueReturns);
        
        // Recent transactions
        Label transactionsTitle = new Label("Recent Transactions");
        transactionsTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        TableView<Transaction> transactionsTable = new TableView<>();
        transactionsTable.setItems(transactions);
        transactionsTable.setPrefHeight(200);
        
        TableColumn<Transaction, String> bookCol = new TableColumn<>("Book");
        bookCol.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        
        TableColumn<Transaction, String> userCol = new TableColumn<>("User");
        userCol.setCellValueFactory(new PropertyValueFactory<>("userName"));
        
        TableColumn<Transaction, LocalDate> issueCol = new TableColumn<>("Issue Date");
        issueCol.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        
        TableColumn<Transaction, LocalDate> dueCol = new TableColumn<>("Due Date");
        dueCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        
        TableColumn<Transaction, Boolean> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("returned"));
        
        transactionsTable.getColumns().addAll(bookCol, userCol, issueCol, dueCol, statusCol);
        
        content.getChildren().addAll(statsBox, transactionsTitle, transactionsTable);
        return content;
    }
    
    private VBox createBooksContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Search and filter
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search books...");
        searchField.setPrefWidth(250);
        
        ComboBox<String> genreFilter = new ComboBox<>();
        genreFilter.getItems().addAll("All", "Fiction", "Non-Fiction", "Science", "Technology", "History", "Biography");
        genreFilter.setValue("All");
        
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        
        searchBox.getChildren().addAll(searchField, genreFilter, searchBtn);
        
        // Books table
        TableView<Book> booksTable = new TableView<>();
        booksTable.setItems(books);
        
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleCol.setPrefWidth(200);
        
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        authorCol.setPrefWidth(150);
        
        TableColumn<Book, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        
        TableColumn<Book, String> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        
        TableColumn<Book, Boolean> availableCol = new TableColumn<>("Available");
        availableCol.setCellValueFactory(new PropertyValueFactory<>("available"));
        
        TableColumn<Book, Void> actionCol = new TableColumn<>("Action");
        actionCol.setPrefWidth(100);
        actionCol.setCellFactory(param -> new TableCell<Book, Void>() {
            private final Button requestBtn = new Button("Request");
            
            {
                requestBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
                requestBtn.setOnAction(event -> {
                    Book book = getTableView().getItems().get(getIndex());
                    // Handle request action
                    System.out.println("Requested: " + book.getTitle());
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(requestBtn);
                }
            }
        });
        
        booksTable.getColumns().addAll(titleCol, authorCol, genreCol, isbnCol, availableCol, actionCol);
        
        content.getChildren().addAll(searchBox, booksTable);
        return content;
    }
    
    private VBox createMyBooksContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        Label titleLabel = new Label("My Books");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Currently borrowed books
        Label currentLabel = new Label("Currently Borrowed");
        currentLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        TableView<Book> currentTable = new TableView<>();
        currentTable.setPrefHeight(150);
        
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        
        TableColumn<Book, LocalDate> dueCol = new TableColumn<>("Due Date");
        dueCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        
        currentTable.getColumns().addAll(titleCol, authorCol, dueCol);
        
        // Reading history
        Label historyLabel = new Label("Reading History");
        historyLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        TableView<Book> historyTable = new TableView<>();
        historyTable.setPrefHeight(150);
        
        TableColumn<Book, String> historyTitleCol = new TableColumn<>("Title");
        historyTitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        
        TableColumn<Book, String> historyAuthorCol = new TableColumn<>("Author");
        historyAuthorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        
        TableColumn<Book, LocalDate> returnDateCol = new TableColumn<>("Return Date");
        returnDateCol.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        
        historyTable.getColumns().addAll(historyTitleCol, historyAuthorCol, returnDateCol);
        
        content.getChildren().addAll(titleLabel, currentLabel, currentTable, historyLabel, historyTable);
        return content;
    }
    
    private VBox createUsersContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Toolbar
        HBox toolbar = new HBox(10);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        
        Button addUserBtn = new Button("Add New User");
        addUserBtn.setStyle("-fx-background-color: #28A745; -fx-text-fill: white;");
        
        toolbar.getChildren().addAll(addUserBtn);
        
        // Users table
        TableView<User> usersTable = new TableView<>();
        usersTable.setItems(users);
        
        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        TableColumn<User, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));
        
        TableColumn<User, LocalDate> joinDateCol = new TableColumn<>("Join Date");
        joinDateCol.setCellValueFactory(new PropertyValueFactory<>("joinDate"));
        
        TableColumn<User, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setPrefWidth(150);
        actionCol.setCellFactory(param -> new TableCell<User, Void>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");
            
            {
                editBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
                deleteBtn.setStyle("-fx-background-color: #DC3545; -fx-text-fill: white;");
                
                HBox btnBox = new HBox(5, editBtn, deleteBtn);
                setGraphic(btnBox);
                
                editBtn.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    // Handle edit action
                    System.out.println("Edit: " + user.getName());
                });
                
                deleteBtn.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    // Handle delete action
                    System.out.println("Delete: " + user.getName());
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                }
            }
        });
        
        usersTable.getColumns().addAll(nameCol, emailCol, roleCol, joinDateCol, actionCol);
        
        content.getChildren().addAll(toolbar, usersTable);
        return content;
    }
    
    private VBox createBookManagementContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Toolbar
        HBox toolbar = new HBox(10);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        
        Button addBookBtn = new Button("Add New Book");
        addBookBtn.setStyle("-fx-background-color: #28A745; -fx-text-fill: white;");
        
        toolbar.getChildren().addAll(addBookBtn);
        
        // Books table
        TableView<Book> booksTable = new TableView<>();
        booksTable.setItems(books);
        
        TableColumn<Book, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        
        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        
        TableColumn<Book, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        
        TableColumn<Book, String> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        
        TableColumn<Book, Boolean> availableCol = new TableColumn<>("Available");
        availableCol.setCellValueFactory(new PropertyValueFactory<>("available"));
        
        TableColumn<Book, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setPrefWidth(150);
        actionCol.setCellFactory(param -> new TableCell<Book, Void>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");
            
            {
                editBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
                deleteBtn.setStyle("-fx-background-color: #DC3545; -fx-text-fill: white;");
                
                HBox btnBox = new HBox(5, editBtn, deleteBtn);
                setGraphic(btnBox);
                
                editBtn.setOnAction(event -> {
                    Book book = getTableView().getItems().get(getIndex());
                    // Handle edit action
                    System.out.println("Edit: " + book.getTitle());
                });
                
                deleteBtn.setOnAction(event -> {
                    Book book = getTableView().getItems().get(getIndex());
                    // Handle delete action
                    System.out.println("Delete: " + book.getTitle());
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                }
            }
        });
        
        booksTable.getColumns().addAll(titleCol, authorCol, genreCol, isbnCol, availableCol, actionCol);
        
        content.getChildren().addAll(toolbar, booksTable);
        return content;
    }
    
    private VBox createTransactionsContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        // Toolbar with issue and return buttons
        HBox toolbar = new HBox(10);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        
        Button issueBookBtn = new Button("Issue Book");
        issueBookBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        
        Button returnBookBtn = new Button("Return Book");
        returnBookBtn.setStyle("-fx-background-color: #28A745; -fx-text-fill: white;");
        
        toolbar.getChildren().addAll(issueBookBtn, returnBookBtn);
        
        // Transactions table
        TableView<Transaction> transactionsTable = new TableView<>();
        transactionsTable.setItems(transactions);
        
        TableColumn<Transaction, String> bookCol = new TableColumn<>("Book");
        bookCol.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        
        TableColumn<Transaction, String> userCol = new TableColumn<>("User");
        userCol.setCellValueFactory(new PropertyValueFactory<>("userName"));
        
        TableColumn<Transaction, LocalDate> issueCol = new TableColumn<>("Issue Date");
        issueCol.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        
        TableColumn<Transaction, LocalDate> dueCol = new TableColumn<>("Due Date");
        dueCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        
        TableColumn<Transaction, Boolean> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("returned"));
        
        TableColumn<Transaction, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setPrefWidth(100);
        actionCol.setCellFactory(param -> new TableCell<Transaction, Void>() {
            private final Button returnBtn = new Button("Mark Returned");
            
            {
                returnBtn.setStyle("-fx-background-color: #28A745; -fx-text-fill: white;");
                returnBtn.setOnAction(event -> {
                    Transaction transaction = getTableView().getItems().get(getIndex());
                    // Handle return action
                    System.out.println("Mark returned: " + transaction.getBookTitle());
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Transaction transaction = getTableView().getItems().get(getIndex());
                    if (!transaction.isReturned()) {
                        setGraphic(returnBtn);
                    } else {
                        setGraphic(null);
                    }
                }
            }
        });
        
        transactionsTable.getColumns().addAll(bookCol, userCol, issueCol, dueCol, statusCol, actionCol);
        
        content.getChildren().addAll(toolbar, transactionsTable);
        return content;
    }
    
    private VBox createReportsContent() {
        VBox content = new VBox(20);
        content.setPadding(new Insets(20));
        
        Label titleLabel = new Label("Reports & Analytics");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Report options
        VBox reportOptions = new VBox(10);
        reportOptions.setPadding(new Insets(15));
        reportOptions.setStyle("-fx-background-color: #F8F9FA; -fx-border-color: #DEE2E6; -fx-border-radius: 5;");
        
        Label optionsTitle = new Label("Generate Report");
        optionsTitle.setStyle("-fx-font-weight: bold;");
        
        ComboBox<String> reportType = new ComboBox<>();
        reportType.getItems().addAll(
            "Borrowing Statistics",
            "User Activity",
            "Book Popularity",
            "Overdue Reports",
            "Inventory Status"
        );
        reportType.setValue("Borrowing Statistics");
        
        DatePicker startDate = new DatePicker();
        startDate.setPromptText("Start Date");
        
        DatePicker endDate = new DatePicker();
        endDate.setPromptText("End Date");
        
        Button generateBtn = new Button("Generate Report");
        generateBtn.setStyle("-fx-background-color: #2E86AB; -fx-text-fill: white;");
        
        reportOptions.getChildren().addAll(optionsTitle, reportType, startDate, endDate, generateBtn);
        
        // Sample chart area (would be a real chart in a complete implementation)
        VBox chartArea = new VBox(10);
        chartArea.setPadding(new Insets(15));
        chartArea.setStyle("-fx-background-color: white; -fx-border-color: #DEE2E6; -fx-border-radius: 5;");
        chartArea.setPrefHeight(300);
        
        Label chartTitle = new Label("Borrowing Statistics - Last 30 Days");
        chartTitle.setStyle("-fx-font-weight: bold;");
        
        Label chartPlaceholder = new Label("Chart visualization would appear here");
        chartPlaceholder.setStyle("-fx-text-fill: #6C757D;");
        chartPlaceholder.setAlignment(Pos.CENTER);
        
        chartArea.getChildren().addAll(chartTitle, chartPlaceholder);
        
        content.getChildren().addAll(titleLabel, reportOptions, chartArea);
        return content;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}

// Data model classes
/*class Book {
    private String title;
    private String author;
    private String genre;
    private String isbn;
    private boolean available;
    
    public Book(String title, String author, String genre, String isbn, boolean available) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isbn = isbn;
        this.available = available;
    }
    
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }
}

class Transaction {
    private String bookTitle;
    private String userName;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private boolean returned;
    
    public Transaction(String bookTitle, String userName, LocalDate issueDate, LocalDate dueDate, boolean returned) {
        this.bookTitle = bookTitle;
        this.userName = userName;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returned = returned;
    }
    
    public String getBookTitle() { return bookTitle; }
    public String getUserName() { return userName; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isReturned() { return returned; }
}

class User {
    private String name;
    private String email;
    private String role;
    private LocalDate joinDate;
    
    public User(String name, String email, String role, LocalDate joinDate) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.joinDate = joinDate;
    }
    
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public LocalDate getJoinDate() { return joinDate; }
}
*/
