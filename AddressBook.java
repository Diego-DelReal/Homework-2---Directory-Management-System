import java.util.ArrayList;

public class AddressBook {
    public ArrayList<DirectoryEntry> theDirectory = new ArrayList<>();

    public AddressBook() {
        theDirectory = new ArrayList<>();
    }

    public void addEntry(DirectoryEntry entry) {
        theDirectory.add(entry);
    }

    public void addEntry(String name, String number) {
        theDirectory.add(new DirectoryEntry(name, number));
    }

    public int findEntryIndex(String name) {
        for (int i = 0; i < theDirectory.size(); i++) {
            if (theDirectory.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
}
