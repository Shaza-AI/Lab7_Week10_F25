module Lab7_Week10_Fall25 {
	requires javafx.controls;
    requires java.sql;
    requires javafx.graphics;
	
	opens application to javafx.graphics, javafx.fxml;
}
