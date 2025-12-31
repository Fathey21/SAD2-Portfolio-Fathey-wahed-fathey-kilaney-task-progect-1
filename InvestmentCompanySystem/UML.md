# UML Diagrams - Investment Company System

## Class Diagram
```mermaid
classDiagram
    direction TB

    class User {
      <<abstract>>
      - int userID
      - String name
      - String email
      - String password
      - String role
      + int getUserID()
      + String getName()
      + String getEmail()
      + String getPassword()
      + String getRole()
      + String toString()
    }

    class Investor {
      - double balance
      - String riskLevel
      - List~Portfolio~ portfolios
      + Investor(userID, name, email, password, balance, riskLevel)
      + void addPortfolio(Portfolio)
      + void viewPortfolio()
      + void depositFunds(double)
      + void withdrawFunds(double)
      + double getBalance()
      + String getRiskLevel()
      + List~Portfolio~ getPortfolios()
    }

    class Portfolio {
      - int id
      - Investor owner
      - List~Investment~ investments
      - List~Transaction~ transactions
      + Portfolio(id, owner)
      + int getId()
      + Investor getOwner()
      + List~Investment~ getInvestments()
      + List~Transaction~ getTransactions()
      + void addInvestment(Investment)
      + void addTransaction(Transaction)
      + void calculatePerformance()
      + String toString()
    }

    class Investment {
      - int investmentID
      - String name
      - String type
      - int quantity
      - double purchasePrice
      - double currentPrice
      + Investment(id, name, type, quantity, purchasePrice, currentPrice)
      + int getInvestmentID()
      + String getName()
      + String getType()
      + int getQuantity()
      + double getPrice()
      + double getCurrentPrice()
      + double calculateProfitLoss()
      + void updatePrice(double)
      + String toString()
    }

    class Transaction {
      - int transactionID
      - String type
      - double amount
      - String date
      - String status
      + Transaction(id, type, amount, date)
      + void executeTransaction()
      + void cancelTransaction()
      + int getTransactionID()
      + String getType()
      + double getAmount()
      + String getDate()
      + String getStatus()
      + String toString()
    }

    User <|-- Investor
    Investor "1" o-- "*" Portfolio : owns
    Portfolio "1" o-- "*" Investment : contains
    Portfolio "1" o-- "*" Transaction : records
    Portfolio "*" --> "1" Investor : owner
```

## Sequence Diagram (Typical Flow)
```mermaid
sequenceDiagram
    autonumber
    participant U as User
    participant M as Main
    participant Inv as Investor
    participant P as Portfolio
    participant I as Investment
    participant T as Transaction

    U->>M: Choose "Add New Investor"
    M->>Inv: new Investor(...)
    M-->>U: [SUCCESS] Investor ID

    U->>M: Choose "Manage Portfolios" -> Add New Portfolio
    M->>P: new Portfolio(id, investor)
    M->>Inv: addPortfolio(P)

    U->>M: Choose "Manage Investments"
    M->>I: new Investment(...)
    M->>P: addInvestment(I)

    U->>M: Choose "Manage Transactions"
    M->>T: new Transaction(...)
    M->>P: addTransaction(T)

    U->>M: Choose "View Reports"
    M->>P: calculatePerformance()
    M-->>U: Display balances, P&L, transactions
```

## Notes
- User هو كلاس مجرد (abstract) ولا يتم إنشاء كائنات منه مباشرة.
- Investor يرث من User ويحتوي على عدة محافظ.
- Portfolio تحتوي على استثمارات ومعاملات وترتبط بمالك من نوع Investor.
- Main.java يمثل واجهة التفاعل ويدير إنشاء وربط الكائنات.
