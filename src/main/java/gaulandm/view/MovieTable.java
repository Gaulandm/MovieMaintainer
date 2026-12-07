package gaulandm.view;


import gaulandm.view.tableModel.ButtonProperty;
import gaulandm.view.tableModel.MovieTableModel;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionListener;

public class MovieTable extends JPanel {


    private final JTable table;
    private final JPanel bottomPane;
    private final JButton button;
    private final TableRowSorter<MovieTableModel> sorter;

    public MovieTable(MovieTableModel model, ActionListener listener) {
        super(new BorderLayout());
        setPreferredSize(new Dimension(1000, 500));

        this.bottomPane = new JPanel(new GridLayout(1, 0));
        this.button = new JButton("Create");
        this.sorter = new TableRowSorter<>(model);
        this.table = new JTable();

        table.setModel(model);
        ButtonEditor buttonEditor = new ButtonEditor(listener);
        table.setDefaultRenderer(ButtonProperty.class, new ButtonRenderer());
        table.setDefaultRenderer(Boolean.class, new CheckBoxRenderer());
        table.setDefaultEditor(ButtonProperty.class, buttonEditor);
        table.setRowSorter(sorter);

        JScrollPane pane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        JButton back = new JButton("Back");
        back.addActionListener(listener);

        button.addActionListener(listener);
        button.setActionCommand("Create");

        bottomPane.add(back);

        add(pane, BorderLayout.CENTER);
        add(bottomPane, BorderLayout.PAGE_END);
    }

    public void filterRegisteredOnly(boolean onlyRegistered) {
        if (!onlyRegistered) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(new RowFilter<>() {

                @Override
                public boolean include(Entry<? extends MovieTableModel, ? extends Integer> entry) {
                    return (Boolean)entry.getValue(((MovieTableModel)table.getModel()).getRegisteredColumn());
                }
            });
        }
    }

    public void refreshTable() {
        repaint();
        ((MovieTableModel)table.getModel()).fireTableDataChanged();

    }

    public void enableCreateButton(boolean enabled) {
        if (enabled) {
            bottomPane.add(button);
        }
        else {
            bottomPane.remove(button);
        }
    }
}
