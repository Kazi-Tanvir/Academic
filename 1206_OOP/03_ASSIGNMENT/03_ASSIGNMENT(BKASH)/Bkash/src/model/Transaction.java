package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String transactionId;
    private final TransactionType type;
    private final double amount;
    private final double fee;
    private final LocalDateTime dateTime;
    private final String sender;
    private final String receiver;

    public Transaction(String transactionId, TransactionType type, double amount, double fee,String sender, String receiver){
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.fee = fee;
        this.sender = sender;
        this.receiver = receiver;
        this.dateTime = LocalDateTime.now();
    }

    public String getTransactionId(){return transactionId;}
    public TransactionType getType(){return type;}
    public double getAmount(){return amount;}
    public double getFee(){return fee;}
    public LocalDateTime getDateTime(){return dateTime;}
    public String getSender(){return sender;}
    public String getReceiver(){return receiver;}

    public String getSummary(){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return transactionId + " | " + type
                + " | Amount: " + String.format("%.2f", amount)
                + " | Fee: " + String.format("%.2f", fee)
                + " | " + dateTime.format(format);
    }
}
