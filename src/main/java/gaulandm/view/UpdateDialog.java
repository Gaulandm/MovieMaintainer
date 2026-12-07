package gaulandm.view;





import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class UpdateDialog extends JDialog {

    private final List<JFormattedTextField> fields;
    private final JPanel labelPane;
    private final JPanel fieldPane;
    private final JButton submit;
    private final String submitActionCommand;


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

    public HashMap<String, Object> getContent() {
        HashMap<String, Object> datas = new HashMap<>();
        for (JFormattedTextField field : fields) {
            datas.put(field.getName(), field.getValue());
        }
        return datas;
    }

    public void refreshUpdateDialog() {
        repaint();
        pack();
    }


    public void setVisibility(boolean visibility) {
        setVisible(visibility);
    }

}
