import java.util.ArrayList;
import java.util.Collections;

public class ContactSync {
    public static void main(String[] args) {


        ArrayList<String> contactsInPhone = new ArrayList<>();
        contactsInPhone.add("Ali");
        contactsInPhone.add("Elhan");
        contactsInPhone.add("Mira");

        ArrayList<String> contactsInSim = new ArrayList<>();
        contactsInSim.add("Elhan");
        contactsInSim.add("Aida");
        contactsInSim.add("Timur");

        ArrayList<String> allContacts = new ArrayList<>();

        for (String contact : contactsInPhone) {
            if (!allContacts.contains(contact)) {
                allContacts.add(contact);
            }
        }

        for (String contact : contactsInSim) {
            if (!allContacts.contains(contact)) {
                allContacts.add(contact);
            }
        }

        Collections.sort(allContacts);

        System.out.println("Общий список контактов:");
        for (String name : allContacts) {
            System.out.println(name);
        }
    }
}