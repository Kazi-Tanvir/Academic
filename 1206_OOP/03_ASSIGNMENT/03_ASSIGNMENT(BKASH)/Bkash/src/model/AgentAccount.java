package model;

import exception.InvalidAmountException;

public class AgentAccount extends Account {

    public AgentAccount(User owner) {
        super(owner);
        try {
            credit(100000);
        } catch (InvalidAmountException e) {
            throw new IllegalStateException(e);
        }
    }
}