package model;

import exception.InvalidPinException;
import util.Validator;

public class User {
    private String name;
    private String phoneNumber;
    private String nid;
    private Gender gender;
    private String pin;

    public User(String name, String phoneNumber, String nid, Gender gender, String pin) {
        if (!Validator.isValidName(name)) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (!Validator.isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone must be 11 digits starting with 01.");
        }
        if (!Validator.isValidNid(nid)) {
            throw new IllegalArgumentException("NID must be 10, 13 or 17 digits.");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Gender is required.");
        }
        if (!Validator.isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 5 digits.");
        }
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.nid = nid;
        this.gender = gender;
        this.pin = pin;
    }

    public String getName(){return name;}
    public String getPhoneNumber() {return phoneNumber;}
    public String getNid() {return nid;}
    public Gender getGender() {return gender;}


    public boolean verifyPin(String enteredPin){
        return pin.equals(enteredPin);
    }

    public void changePin(String oldPin, String newPin) throws InvalidPinException {
        if (!verifyPin(oldPin)){
            throw new InvalidPinException("Failed : Old PIN is incorrect.");
        }
        if(!Validator.isValidPin(newPin)){
            throw new InvalidPinException("Failed : New PIN must be exactly 5 digits");
        }
        pin = newPin;
    }
}
