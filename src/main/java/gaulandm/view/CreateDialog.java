package gaulandm.view;



import gaulandm.view.tableModel.MovieTableModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class CreateDialog extends JDialog {


    private final List<JFormattedTextField> fields;
    private final JPanel labelPane;
    private final JPanel fieldPane;


    public CreateDialog(JFrame frame, ActionListener listener, MovieTableModel model) {
        super(frame, true);
        setLayout(new BorderLayout());
        setTitle("Create Movie");
        setLocationRelativeTo(frame);
        setPreferredSize(new Dimension(300,300));
        this.fields = new ArrayList<>();

        JPanel all = new JPanel(new GridLayout(0, 2));

        this.labelPane = new JPanel(new GridLayout(0,1));
        this.fieldPane = new JPanel(new GridLayout(0, 1));

        List<JFormattedTextField> fields = model.getFields();
        List<String> titles = model.getTitles();

        for (int i = 0; i < fields.size(); i++) {
            JFormattedTextField field = fields.get(i);

            if (field != null) {
                addField(field, titles.get(i));
            }
        }

        all.add(labelPane);
        all.add(fieldPane);

        add(all, BorderLayout.NORTH);

        JButton submit = new JButton("Submit");
        submit.setActionCommand("submitCreate");
        submit.addActionListener(listener);

        add(submit, BorderLayout.PAGE_END);

        setResizable(false);
        pack();
    }

    public void addField(JFormattedTextField field, String labelName) {
        JLabel label = new JLabel(labelName);
        field.setName(labelName);
        label.setLabelFor(field);
        labelPane.add(label);
        fieldPane.add(field);
        fields.add(field);
        pack();
    }

    public void setVisibility(boolean enabled) {
        setVisible(enabled);

        if (!enabled) {
            for (JFormattedTextField field : fields) {
                field.setValue(null);
            }
        }

    }


    public HashMap<String, Object> getContent() {
        HashMap<String, Object> datas = new HashMap<>();
        for (JFormattedTextField field : fields) {
            datas.put(field.getName(), field.getValue());
        }
        return datas;
    }
}
