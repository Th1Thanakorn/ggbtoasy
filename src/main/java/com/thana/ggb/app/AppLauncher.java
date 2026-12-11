package com.thana.ggb.app;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.utils.GGBFileHelper;
import com.thana.ggb.utils.XMLParser;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.w3c.dom.Document;

import java.io.File;

public class AppLauncher extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        TextField filePathField = new TextField();
        filePathField.setPromptText("Select a file...");
        filePathField.setEditable(false);

        // Browse button
        Button browseButton = new Button("Browse");
        HBox fileBar = new HBox(10);

        Label fileLabel = new Label("File:");
        fileBar.getChildren().addAll(fileLabel, filePathField, browseButton);
        fileBar.setAlignment(Pos.CENTER_LEFT);
        fileBar.setPadding(new Insets(10));

        filePathField.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(filePathField, javafx.scene.layout.Priority.ALWAYS);

        // .asy code display
        TextArea asyCodeArea = new TextArea();
        asyCodeArea.setPromptText("Generated .asy code will appear here...");
        asyCodeArea.setEditable(false);
        asyCodeArea.setWrapText(false);

        browseButton.setOnAction(event -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select File");

            File selectedFile = fileChooser.showOpenDialog(stage);

            if (selectedFile != null) {
                filePathField.setText(selectedFile.getAbsolutePath());
                // read ggb -> asy
                Document document = GGBFileHelper.ggbFileReader(selectedFile);
                GGBConstruction construction = XMLParser.ggbParse(document);
                construction.mapToAsy();

                asyCodeArea.setText(construction.compileToAsy());
            }
        });

        // Main layout
        BorderPane root = new BorderPane();
        root.setTop(fileBar);
        root.setCenter(asyCodeArea);
        BorderPane.setMargin(asyCodeArea, new Insets(0, 10, 10, 10));

        // Scene
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("ggbtoasy");
        stage.setScene(scene);
        stage.show();
    }
}
