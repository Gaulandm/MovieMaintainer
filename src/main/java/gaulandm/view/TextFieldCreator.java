package gaulandm.view;

import javax.swing.*;
import javax.swing.text.DefaultFormatter;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Responsible for creating the necessary formatted text fields
 */
public class TextFieldCreator {

    /**
     * Creates the appropriate date field
     * @param data the value the field will first hold
     * @return the field
     */
    public static JFormattedTextField createDateField(Date data) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        JFormattedTextField field = new JFormattedTextField(format);
        setFieldDefaults(field, data);

        return field;
    }

    /**
     * Creates the appropriate integer field
     * @param data the value the field will first hold
     * @return the field
     */
    public static JFormattedTextField createIntField(Integer data) {
        NumberFormatter format = new NumberFormatter(NumberFormat.getNumberInstance());
        format.setValueClass(Integer.class);
        format.setOverwriteMode(false);

        JFormattedTextField field = new JFormattedTextField(format);
        setFieldDefaults(field, data);


        return field;
    }

    /**
     * Creates the appropriate text field
     * @param data the value the field will first hold
     * @return the field
     */
    public static JFormattedTextField createTextField(String data) {
        DefaultFormatter format = new DefaultFormatter();
        format.setOverwriteMode(false);

        JFormattedTextField field = new JFormattedTextField(format);
        setFieldDefaults(field, data);

        return field;
    }

    /**
     * Sets values that are true for all fields
     * @param field the field
     * @param data the value the field will first hold
     */
    public static void setFieldDefaults(JFormattedTextField field, Object data) {
        field.setSize(50, 20);
        field.setPreferredSize(new Dimension(50, 20));

        if (data != null) {
            field.setValue(data);
        }
    }


}
