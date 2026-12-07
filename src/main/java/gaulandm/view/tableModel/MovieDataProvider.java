package gaulandm.view.tableModel;

import java.util.Date;

public interface MovieDataProvider {
    int getRowCount();
    String getTitle(int rowIndex);
    String getRoom(int rowIndex);
    Date getDate(int rowIndex);
    int getMaxUsers(int rowIndex);
    int getRegisteredUsers(int rowIndex);
    boolean isRegistered(int rowIndex);

    void setRegistered(int rowIndex, boolean value);
}
