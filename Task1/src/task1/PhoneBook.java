/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task1;

/**
 *
 * @author ZBOOK
 */
class PhoneBook {
    String[] names;
    String[] phones;
    int phoneBookSize;
    int count = 0;
    public void setSize(int size) {
        names = new String[size];
        phones = new String[size];
        phoneBookSize = size;
    }
    public boolean addEntry(String name, String phone) {
        if (count == phoneBookSize) return false;
        // if (phone.length() != 11) return false;
        for (char ch : phone.toCharArray()) {
            if (!Character.isDigit(ch)) return false; 
        }
        names[count] = name;
        phones[count] = phone;
        count++;
        return true;
    }
    
    public boolean displayEntryAtIndex(int index) {
        if (index < 0 || index >= count) return false;
        System.out.println(names[index] + "\t" + phones[index]);
        return true;
    }
    
    public void displayEntryAtIndices(int[] arr) {
        for(int i = 0; i < count; i++) {
            if(arr[i] == 1) {
                System.out.println(names[i] + " " + phones[i]);
            }
        }
    }
    
    public void displayAll() {
        if (count == 0) {
            System.out.println("PhoneBook is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + "\t" + phones[i]);
        }
    }
    
    public void copyPB(PhoneBook pb2) {
        pb2.setSize(this.phoneBookSize);
        pb2.count = this.count;
        for (int i = 0; i < count; i++) {
            pb2.names[i] = this.names[i];
            pb2.phones[i] = this.phones[i];
        }
    }
    
    public int[] findByName(String name) {
        int[] arr = new int[count];
        for(int i = 0; i < count; i++) {
            if(names[i].contains(name)) arr[i] = 1;
            else arr[i] = 0;
        }
        return arr;
    }
    public String findByPhone(String phone) {
        String str = "";
        for(int i = 0; i < count; i++) {
            if(phones[i].equals(phone)) return names[i];
        }
        return str;
    }
     public boolean updateNameAt(String newName, int index) {
            if (index < 0 || index >= phoneBookSize || names[index] == null) return false;
            names[index] = newName;
            return true;
        }
    public boolean updatePhoneAt(String newPhone, int index) {
        if (index < 0 || index >= count) return false;
        if (newPhone.length() != 11) return false;
        for (char ch : newPhone.toCharArray()) {
            if (!Character.isDigit(ch)) return false;
        }
        phones[index] = newPhone;
        return true;
    }
}