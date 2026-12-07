package gaulandm.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Responsible for updating movie via gui.
 */
public class UpdateDialog extends JDialog {

    private final List<JFormattedTextField> fields;
    private final JPanel labelPane;
    private final JPanel fieldPane;
    private final JButton submit;
    private final String submitActionCommand;

    /**
     * Creates the necessary values for dialog
     * @param frame the dialog will be relative to this
     * @param submitListener this what submit button of the dialog will listen
     */
    public UpdateDialog(JFrame frame, ActionListener submitListener) {
        super(frame, true);
        setTitle("Update Movie");
        setPreferredSize(new Dimension(500, 200));

        this.fields = new ArrayList<>();

        setLayout(new BorderLayout());
        setLocationRelativeTo(frame);
        labelPane = new JPanel(new GridLayout(0,1));
        fieldPane = new JPanel(new GridLayout(0, 1));
        JPanel center = new JPanel(new GridLayout(0, 2));
        add(center, BorderLayout.CENTER);

        center.add(labelPane, BorderLayout.CENTER);
        center.add(fieldPane, BorderLayout.LINE_END);



        this.submit = new JButton("Submit");
        this.submitActionCommand = "submitUpdateMovie|";
        submit.addActionListener(submitListener);
        add(submit, BorderLayout.PAGE_END);

        setResizable(false);
        pack();
    }

    /**
     * Creates the necessary fields to initialize the dialog with the appropriate properties.
     * @param ongoingFields fields that will be used
     * @param titles the title of the fields used for labels
     * @param index the movie index of the specific movie we want to update
     */
    public void setFields(List<JFormattedTextField> ongoingFields, List<String> titles, int index) {
        labelPane.removeAll();
        fieldPane.removeAll();
        fields.clear();

        submit.setActionCommand(submitActionCommand + index);

        for (int i = 0; i < ongoingFields.size(); i++) {
            JLabel label = new JLabel(titles.get(i));
            JFormattedTextField field = ongoingFields.get(i);
            label.setLabelFor(field);
            field.setName(titles.get(i));
            field.setPreferredSize(new Dimension(140, 20));

            fields.add(field);
            labelPane.add(label);
            fieldPane.add(field);
        }
    }

    /**
     * Returns all the values fields contain
     * @return hashmap that key is title of the field and data is the value
     */
    public HashMap<String, Object> getContent() {
        HashMap<String, Object> datas = new HashMap<>();
        for (JFormattedTextField field : fields) {
            datas.put(field.getName(), field.getValue());
        }
        return datas;
    }

    /**
     * Refreshes the update dialog
     */
    public void refreshUpdateDialog() {
        repaint();
        pack();
    }

    /**
     * Opens or closes the dialog
     * @param visibility the dialog if it wants to be opened or not
     */
    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

}
