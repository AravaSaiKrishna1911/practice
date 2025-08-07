#include <iostream>
#include <vector>
using namespace std;

class Account {
protected:
    int number;
    double balance;

public:
    Account(int num, double bal) : number(num), balance(bal) {}
    virtual void credit(double amount) { balance += amount; }
    virtual void debit(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            cout << "Insufficient balance!" << endl;
    }
    virtual void info() {
        cout << "Account Number: " << number << " Balance: " << balance << endl;
    }
};

class Saving : public Account {
public:
    Saving(int num, double bal) : Account(num, bal) {}
    void interest() {
        balance += balance * 0.03; // Adding 3% interest
    }
    void info() override {
        cout << "Savings Account - Number: " << number << " Balance: " << balance << endl;
    }
};

class Client {
public:
    string name;
    string address;
    vector<Account *> accounts;

    Client(string n, string addr) : name(n), address(addr) {}
    void addAccount(Account *acc) { accounts.push_back(acc); }
    void display() {
        cout << "Client: " << name << " Address: " << address << endl;
        for (auto acc : accounts) {
            acc->info();
        }
    }
};

class Bank {
public:
    vector<Account *> accounts;
    vector<Client *> clients;

    void addAccount(Account *acc) { accounts.push_back(acc); }
    void addClient(Client *client) { clients.push_back(client); }
    void showAccounts() {
        for (auto acc : accounts) {
            acc->info();
        }
    }
    void showClients() {
        for (auto client : clients) {
            client->display();
        }
    }
};

int main() {
    Bank bank;
    Client *client1 = new Client("John Doe", "123 Main St");
    Client *client2 = new Client("Jane Smith", "456 Elm St");

    Account *acc1 = new Saving(101, 1000);
    Account *acc2 = new Saving(102, 2000);
    
    client1->addAccount(acc1);
    client2->addAccount(acc2);

    bank.addClient(client1);
    bank.addClient(client2);
    bank.addAccount(acc1);
    bank.addAccount(acc2);

    cout << "Bank Clients and Accounts:\n";
    bank.showClients();

    acc1->credit(500);
    acc2->debit(1000);
    dynamic_cast<Saving *>(acc1)->interest();

    cout << "\nAfter Transactions:\n";
    bank.showClients();

    return 0;
}
