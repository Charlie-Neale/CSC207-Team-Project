package view;

import interface_adapter.main_menu.MainMenuSwitchController;
import interface_adapter.main_menu.MainMenuViewModel;
import interface_adapter.main_menu.MainMenuViewModelListener;

import javax.swing.*;
import java.awt.*;

public class MainMenuView extends BaseView implements MainMenuViewModelListener {
    private final MainMenuViewModel mainMenuViewModel;
    private MainMenuSwitchController mainMenuSwitchController = null;

    public MainMenuView(MainMenuViewModel mainMenuViewModel) {
        this.mainMenuViewModel = mainMenuViewModel;

        this.setUpDisplay();
    }

    protected void addContent() {
        // Menu Buttons
        Font buttonFont = new Font("Bernard MT Condesned", Font.PLAIN, 36);
        final JButton startGameButton = createMenuButton("Start Game", buttonFont);
        startGameButton.addActionListener(
                evt -> {
                    this.mainMenuSwitchController.execute("create teams");
                }
        );
        final JButton addQuestionsButton = createMenuButton("Add Questions", buttonFont);
        addQuestionsButton.addActionListener(
                evt -> {
                    this.mainMenuSwitchController.execute("add questions");
                }
        );

        this.add(startGameButton);
        this.add(Box.createVerticalStrut(20));
        this.add(addQuestionsButton);
    }

    private JButton createMenuButton(String buttonText, Font labelFont) {
        final JButton button = new JButton();
        button.setLayout(new BoxLayout(button, BoxLayout.Y_AXIS));
        button.setLayout(new BoxLayout(button, BoxLayout.X_AXIS));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFont(labelFont);
        button.setText(buttonText);
        button.setBackground(Color.decode("#3048B6"));
        button.setForeground(Color.decode("#F9EFE7"));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    @Override
    public void stateChanged() {
        // Not Implemented Yet
    }

    public void setMainMenuSwitchController(MainMenuSwitchController mainMenuSwitchController) {
        this.mainMenuSwitchController = mainMenuSwitchController;
    }
}
