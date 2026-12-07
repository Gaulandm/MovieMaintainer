package gaulandm.view;


import gaulandm.view.tableModel.ButtonProperty;
import gaulandm.view.tableModel.MovieTableModel;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Responsible for displaying all the movies
 */
public class MovieTable extends JPanel {


    private final JTable table;
    private final JPanel bottomPane;
    private final JButton button;
    private final TableRowSorter<MovieTableModel> sorter;

    /**
     * Initializes the movie panel to create the appropriate table
     * @param model the model of the table that uses
     * @param listener this what buttons of the table will listen
     */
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

    /**
     * Necessary for test case since JTable's methods are private by default and sorter's effect only works with this
     * @param row the movie index we want to get the value from
     * @param column the property we want to get from the movie
     * @return the data we wanted
     */
    public Object getValueAt(int row, int column) {
        return table.getValueAt(row, column);
    }

    /**
     * Sets the sorter to show only registered movies or not
     * @param onlyRegistered true of we want only user's registered movies
     */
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

    /**
     * Refreshes the table and show changes for the gui
     */
    public void refreshTable() {
        repaint();
        ((MovieTableModel)table.getModel()).fireTableDataChanged();

    }

    /**
     * Creates the create button which is independent of the table
     * @param enabled whether we want the button shown
     */
    public void enableCreateButton(boolean enabled) {
        if (enabled) {
            bottomPane.add(button);
        }
        else {
            bottomPane.remove(button);
        }
    }
}
