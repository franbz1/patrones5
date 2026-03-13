package com.example.notifications.ui;

import com.example.notifications.adapters.FirebasePushAdapter;
import com.example.notifications.adapters.SendGridEmailAdapter;
import com.example.notifications.adapters.TwilioSmsAdapter;
import com.example.notifications.domain.MarketingNotification;
import com.example.notifications.domain.Notification;
import com.example.notifications.domain.NotificationChannel;
import com.example.notifications.domain.OrderNotification;
import com.example.notifications.domain.SecurityNotification;
import com.example.notifications.external.FirebaseSdk;
import com.example.notifications.external.SendGridSdk;
import com.example.notifications.external.TwilioSdk;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class NotificationTestUI extends JFrame {
    private final JComboBox<String> notificationTypeCombo;
    private final JComboBox<String> channelCombo;
    private final JTextField recipientField;
    private final JTextArea messageArea;
    private final JTextArea logArea;
    private final Map<String, NotificationChannel> channels;

    public NotificationTestUI() {
        super("Bridge + Adapter Notification Tester");
        this.channels = buildChannels();

        this.notificationTypeCombo = new JComboBox<>(new String[]{"Order", "Security", "Marketing"});
        this.channelCombo = new JComboBox<>(new String[]{"Email", "SMS", "Push"});
        this.recipientField = new JTextField(24);
        this.messageArea = new JTextArea(4, 32);
        this.logArea = new JTextArea(14, 52);

        configureUi();
    }

    private void configureUi() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setBorder(BorderFactory.createTitledBorder("Notification Input"));
        controls.add(new JLabel("Type"));
        controls.add(notificationTypeCombo);
        controls.add(new JLabel("Channel"));
        controls.add(channelCombo);
        controls.add(new JLabel("Recipient"));
        controls.add(recipientField);

        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);

        JPanel messagePanel = new JPanel(new BorderLayout(8, 8));
        messagePanel.setBorder(BorderFactory.createTitledBorder("Message"));
        messagePanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        JButton sendButton = new JButton("Send Notification");
        JButton clearLogButton = new JButton("Clear Log");
        actions.add(clearLogButton);
        actions.add(sendButton);

        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        JPanel logs = new JPanel(new BorderLayout(8, 8));
        logs.setBorder(BorderFactory.createTitledBorder("Execution Log"));
        logs.add(new JScrollPane(logArea), BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(messagePanel, BorderLayout.NORTH);
        center.add(actions, BorderLayout.CENTER);
        center.add(logs, BorderLayout.SOUTH);

        add(controls, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        sendButton.addActionListener(event -> sendNotification());
        clearLogButton.addActionListener(event -> logArea.setText(""));

        setPreferredSize(new Dimension(760, 560));
        pack();
        setLocationRelativeTo(null);
    }

    private Map<String, NotificationChannel> buildChannels() {
        Map<String, NotificationChannel> map = new HashMap<>();
        map.put("Email", new SendGridEmailAdapter(new SendGridSdk(this::appendLog)));
        map.put("SMS", new TwilioSmsAdapter(new TwilioSdk(this::appendLog)));
        map.put("Push", new FirebasePushAdapter(new FirebaseSdk(this::appendLog)));
        return map;
    }

    private void sendNotification() {
        String recipient = recipientField.getText().trim();
        String message = messageArea.getText().trim();
        String notificationType = (String) notificationTypeCombo.getSelectedItem();
        String channelName = (String) channelCombo.getSelectedItem();

        if (recipient.isEmpty() || message.isEmpty() || notificationType == null || channelName == null) {
            JOptionPane.showMessageDialog(
                this,
                "Recipient and message are required.",
                "Missing Data",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        NotificationChannel selectedChannel = channels.get(channelName);
        Notification notification = createNotification(notificationType, selectedChannel);
        appendLog("Dispatching " + notificationType + " notification via " + channelName + "...");
        notification.notifyUser(recipient, message);
        appendLog("Completed.\n");
    }

    private Notification createNotification(String notificationType, NotificationChannel channel) {
        switch (notificationType) {
            case "Order":
                return new OrderNotification(channel);
            case "Security":
                return new SecurityNotification(channel);
            case "Marketing":
                return new MarketingNotification(channel);
            default:
                throw new IllegalArgumentException("Unsupported notification type: " + notificationType);
        }
    }

    private void appendLog(String line) {
        SwingUtilities.invokeLater(() -> {
            logArea.append(line + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NotificationTestUI().setVisible(true));
    }
}
