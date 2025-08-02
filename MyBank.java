import java.io.*;

// ATM interface
interface ATM {
    void withdraw(int wamount);
    void checkBalance();
}

// CDM interface
interface CDM {
    void deposit(int depositAmount);
}

// MyBank class implements both interfaces
public class MyBank implements ATM, CDM, Serializable {

    // Static variable for single-user model
    static int balance = 10000;

    // Check balance
    public void checkBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }

    // Withdraw method
    public void withdraw(int wamount) {
        if (wamount > balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
        } else {
            balance -= wamount;
            System.out.println("Rs." + wamount + " withdrawn. Remaining Balance: Rs." + balance);
        }
    }

    // Deposit method
    public void deposit(int depositAmount) {
        balance += depositAmount;
        System.out.println("Rs." + depositAmount + " deposited. Updated Balance: Rs." + balance);
    }

    // Serialize object to file
    public static void serializeObject(MyBank obj, String fileName) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(obj);
            System.out.println("Object serialized and saved to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Deserialize object from file
    public static MyBank deserializeObject(String fileName) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            MyBank obj = (MyBank) in.readObject();
            System.out.println("Object deserialized from " + fileName);
            return obj;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        String fileName = "bankData.ser";

        // Create an object and perform operations
        MyBank user1 = new MyBank();
        user1.deposit(2000);
        user1.withdraw(500);

        // Serialize the object
        serializeObject(user1, fileName);

        // Deserialize the object
        MyBank loadedUser = deserializeObject(fileName);

        // Check balance after deserialization
        if (loadedUser != null) {
            loadedUser.checkBalance();
        }
    }
}
