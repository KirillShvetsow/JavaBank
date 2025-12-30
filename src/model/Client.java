package model;

import exception.InvalidPhoneNumberException;

public class Client {
    private int id;
    private String lastName;
    private String phone;

    public Client(int id, String lastName, String phone) {
        this.id = id;
        this.lastName = lastName;
        setPhone(phone);
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone.matches("^\\+375(29|33|25|44)\\d{7}$")) {
            this.phone = phone;
        } else {
            throw new InvalidPhoneNumberException(phone);
        }
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", lastName='" + lastName + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
