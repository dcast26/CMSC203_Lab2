


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed.  
 * Before beginning to implement, design the structure of your GUI in order to 
 * understand what panels go inside which ones, and what buttons or other components
 * go in which panels.  
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	//student Task #2:
	//  declare five buttons, a label, and a textfield
	//  declare two HBoxes
	
	//student Task #4:
	//  declare an instance of DataManager
	DataManager manage;
	/**
	 * The MainPanel constructor sets up the entire GUI in this approach.  Remember to
	 * wait to add a component to its containing component until the container has
	 * been created.  This is the only constraint on the order in which the following 
	 * statements appear.
	 */
	private Button btn1; 
	private Button btn2; 
	private Button btn3; 
	private Button btn4; 
	private Button btn5;
	private TextField text;
	private Label lb;
	
	FXMainPane() {
		//student Task #2:
		//  instantiate the buttons, label, and textfield
		btn1 = new Button("Hello");
		btn2 = new Button("Howdy");
		btn3 = new Button("Chinese");
		btn4 = new Button("Clear");
		btn5 = new Button("Exit");
		text = new TextField();
		lb = new Label("Feedback");
		
		//  instantiate the HBoxes
		HBox hBox1 = new HBox();
		HBox hBox2 = new HBox();
		
		//student Task #4:
		//  instantiate the DataManager instance
		manage = new DataManager();
		//  set margins and set alignment of the components
		Insets inset = new Insets(10);
		HBox.setMargin(btn1, inset);
        HBox.setMargin(btn2, inset);
        HBox.setMargin(btn3, inset);
        HBox.setMargin(btn4, inset);
        HBox.setMargin(btn5, inset);
        HBox.setMargin(text, inset);
        HBox.setMargin(lb, inset);

        hBox1.setAlignment(Pos.CENTER);
        hBox2.setAlignment(Pos.CENTER);

        ButtonHandler handler = new ButtonHandler();
		btn1.setOnAction(handler);
		btn2.setOnAction(handler);
		btn3.setOnAction(handler);
		btn4.setOnAction(handler);
		btn5.setOnAction(handler);

		
		//student Task #3:
		hBox1.getChildren().addAll(btn1,btn2,btn3,btn4,btn5);
		hBox2.getChildren().addAll(text,lb);
		//  add the label and textfield to one of the HBoxes
		//  add the buttons to the other HBox
		//  add the HBoxes to this FXMainPanel (a VBox)
		this.getChildren().addAll(hBox1, hBox2);
		
		
	}
	
	//Task #4:
	//  create a private inner class to handle the button clicks
	private class ButtonHandler implements EventHandler<ActionEvent>{
		
		public void handle(ActionEvent event) {
			Object source = event.getTarget();
			
			if(source == btn1) {
				text.setText(manage.getHello());
			} else if(source == btn2) {
				text.setText(manage.getHowdy());
			} else if(source == btn3) {
				text.setText(manage.getChinese());
			} else if(source == btn4) {
				text.setText("");
			} else if(source == btn5) {
				Platform.exit();
				System.exit(0);
			}
		}
	}
	

}
	
