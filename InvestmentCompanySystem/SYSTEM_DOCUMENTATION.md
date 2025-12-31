# Investment Company System - Documentation
# نظام شركة الاستثمار - التوثيق الكامل

---

## 📋 فهرس المحتويات
1. [نظرة عامة على المشروع](#نظرة-عامة-على-المشروع)
2. [البنية المعمارية](#البنية-المعمارية)
3. [شرح الملفات بالتفصيل](#شرح-الملفات-بالتفصيل)
4. [العلاقات بين الكلاسات](#العلاقات-بين-الكلاسات)
5. [كيفية الاستخدام](#كيفية-الاستخدام)
6. [الأمثلة](#الأمثلة)

---

## 🎯 نظرة عامة على المشروع

**Investment Company System** هو نظام إدارة شركة استثمار مبنى بلغة Java. يتيح النظام:
- إدارة المستثمرين (Investors)
- إدارة المحافظ الاستثمارية (Portfolios)
- تتبع الاستثمارات (Investments)
- تسجيل المعاملات المالية (Transactions)
- حساب الأداء والربح/الخسارة
- إدارة الأرصدة والإيداع/السحب

---

## 🏗️ البنية المعمارية

```
┌─────────────────────────────────────────┐
│                 Main.java                │
│  (واجهة المستخدم + المنطق الأساسي)      │
└─────────────────────────────────────────┘
                     │
                     ↓
         ┌───────────────────────┐
         │    User.java          │
         │  (كلاس أساسي)         │
         └───────────────────────┘
                     ↑
                     │ (inherits)
                     ↓
         ┌───────────────────────┐
         │   Investor.java       │
         │  (مستثمر)             │
         └───────────────────────┘
                     │
                     ↓ (has-many)
         ┌───────────────────────┐
         │   Portfolio.java      │
         │  (محفظة استثمارية)    │
         └───────────────────────┘
                  │        │
         (has-many)│        │(has-many)
                  ↓        ↓
      ┌──────────────┐  ┌──────────────┐
      │ Investment.java│  │Transaction.java│
      │  (استثمار)      │  │ (معاملة)       │
      └──────────────┘  └──────────────┘
```

---

## 📁 شرح الملفات بالتفصيل

### 1️⃣ User.java - كلاس المستخدم الأساسي

**الغرض:** كلاس أساسي يمثل أي مستخدم في النظام (Base Class)

#### الحقول (Fields):
```java
private int userID;        // رقم المستخدم
private String name;       // الاسم
private String email;      // البريد الإلكتروني
private String password;   // كلمة المرور
private String role;       // الدور (User, Investor, Admin)
```

#### البناء (Constructor):
```java
public User(int userID, String name, String email, String password, String role)
```

#### الطرق (Methods):
- `getUserID()` - إرجاع رقم المستخدم
- `getName()` - إرجاع الاسم
- `getEmail()` - إرجاع البريد الإلكتروني
- `getPassword()` - إرجاع كلمة المرور
- `getRole()` - إرجاع الدور
- `toString()` - إرجاع معلومات المستخدم كسلسلة

---

### 2️⃣ Investor.java - كلاس المستثمر

**الغرض:** يمثل مستثمر في النظام، ويرث من User

#### العلاقة:
```
Investor extends User
```

#### الحقول الإضافية:
```java
private double balance;           // الرصيد الحالي
private String riskLevel;          // مستوى المخاطرة (Low/Medium/High)
private List<Portfolio> portfolios; // قائمة المحافظ الاستثمارية
```

#### البناء (Constructor):
```java
public Investor(int userID, String name, String email, String password, 
                double balance, String riskLevel)
```

#### الطرق الرئيسية:

**1. `addPortfolio(Portfolio p)`**
```java
// إضافة محفظة جديدة للمستثمر
public void addPortfolio(Portfolio p) {
    portfolios.add(p);
}
```

**2. `viewPortfolio()`**
```java
// عرض عدد المحافظ
public void viewPortfolio() {
    System.out.println(getName() + " has " + portfolios.size() + " portfolios.");
}
```

**3. `depositFunds(double amount)`**
```java
// إيداع أموال
public void depositFunds(double amount) {
    balance += amount;
    System.out.println("Deposited: " + amount);
}
```

**4. `withdrawFunds(double amount)`**
```java
// سحب أموال
public void withdrawFunds(double amount) {
    if (amount <= balance) {
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    } else {
        System.out.println("Insufficient funds.");
    }
}
```

---

### 3️⃣ Portfolio.java - كلاس المحفظة الاستثمارية

**الغرض:** يمثل محفظة استثمارية تخص مستثمر معين

#### الحقول:
```java
private int id;                                    // رقم المحفظة
private Investor owner;                           // المالك (المستثمر)
private List<Investment> investments;             // قائمة الاستثمارات
private List<Transaction> transactions;          // قائمة المعاملات
```

#### البناء:
```java
public Portfolio(int id, Investor owner)
```

#### الطرق الرئيسية:

**1. `addInvestment(Investment inv)`**
```java
// إضافة استثمار جديد للمحفظة
public void addInvestment(Investment inv) {
    investments.add(inv);
    System.out.println("Investment added to portfolio " + id + ": " + inv.getName());
}
```

**2. `addTransaction(Transaction t)`**
```java
// إضافة معاملة للمحفظة
public void addTransaction(Transaction t) {
    transactions.add(t);
    System.out.println("Transaction added to portfolio " + id + ": " + t);
}
```

**3. `calculatePerformance()` - حساب الأداء**
```java
// حساب أداء المحفظة (المستثمر مقابل القيمة الحالية)
public void calculatePerformance() {
    double invested = 0.0;  // القيمة المستثمرة
    double current = 0.0;    // القيمة الحالية
    
    for (Investment i : investments) {
        invested += i.getQuantity() * i.getPrice();         // سعر الشراء × الكمية
        current += i.getQuantity() * i.getCurrentPrice(); // السعر الحالي × الكمية
    }
    
    System.out.println("Portfolio " + id + " performance: invested=" + invested 
                      + ", current=" + current);
}
```

---

### 4️⃣ Investment.java - كلاس الاستثمار

**الغرض:** يمثل استثمار فردي (سهم، سند، إلخ)

#### الحقول:
```java
private int investmentID;      // رقم الاستثمار
private String name;           // اسم الاستثمار (مثلاً: "Apple Stock")
private String type;           // نوع الاستثمار (Equity, Bond, etc.)
private int quantity;          // الكمية (عدد الأسهم)
private double purchasePrice;  // سعر الشراء
private double currentPrice;   // السعر الحالي
```

#### البناء:
```java
public Investment(int investmentID, String name, String type, int quantity, 
                  double purchasePrice, double currentPrice)
```

#### الطرق الرئيسية:

**1. `calculateProfitLoss()` - حساب الربح/الخسارة**
```java
public double calculateProfitLoss() {
    return (currentPrice - purchasePrice) * quantity;
}
// مثال: إذا اشتريت 10 أسهم بسعر 150، والآن السعر 170
// الربح = (170 - 150) * 10 = 200
```

**2. `updatePrice(double newPrice)`**
```java
// تحديث السعر الحالي للاستثمار
public void updatePrice(double newPrice) {
    this.currentPrice = newPrice;
}
```

---

### 5️⃣ Transaction.java - كلاس المعاملة

**الغرض:** يمثل معاملة مالية (شراء، بيع)

#### الحقول:
```java
private int transactionID;  // رقم المعاملة
private String type;        // نوع المعاملة (Buy/Sell)
private double amount;     // المبلغ
private String date;        // التاريخ
private String status;      // الحالة (Pending/Completed/Cancelled)
```

#### البناء:
```java
public Transaction(int transactionID, String type, double amount, String date)
// الحالة الافتراضية: "Pending"
```

#### الطرق:

**1. `executeTransaction()`**
```java
// تنفيذ المعاملة
public void executeTransaction() {
    status = "Completed";
    System.out.println("Transaction executed: " + transactionID);
}
```

**2. `cancelTransaction()`**
```java
// إلغاء المعاملة
public void cancelTransaction() {
    status = "Cancelled";
    System.out.println("Transaction cancelled: " + transactionID);
}
```

---

### 6️⃣ Main.java - الملف الرئيسي

**الغرض:** يمثل الواجهة التفاعلية مع المستخدم

#### المتغيرات الساكنة:
```java
private static ArrayList<Investor> investors = new ArrayList<>();  // قائمة المستثمرين
private static Scanner scanner = new Scanner(System.in);           // للإدخال من المستخدم
private static int investorIDCounter = 1;      // عداد للمستثمرين
private static int portfolioIDCounter = 1;     // عداد للمحافظ
private static int investmentIDCounter = 1;  // عداد للاستثمارات
private static int transactionIDCounter = 1;  // عداد للمعاملات
```

#### القائمة الرئيسية:
1. Add New Investor - إضافة مستثمر جديد
2. Display All Investors - عرض جميع المستثمرين
3. Manage Portfolios - إدارة المحافظ
4. Manage Investments - إدارة الاستثمارات
5. Manage Transactions - إدارة المعاملات
6. Deposit/Withdraw Funds - إيداع/سحب الأموال
7. View Reports - عرض التقارير
8. Exit - خروج

#### طرق مهمة:

**1. `addInvestor()`**
- يطلب معلومات المستثمر
- ينشئ كائن Investor
- يضيفه للقائمة

**2. `managePortfolio()`**
- يسمح بإضافة محافظ أو عرض المحافظ الموجودة

**3. `manageInvestments()`**
- يطلب بيانات الاستثمار
- يضيف الاستثمار للمحفظة المختارة

**4. `depositOrWithdraw()`**
- يسمح بالإيداع أو السحب
- يتحقق من الرصيد قبل السحب

**5. `viewReports()`**
- يعرض تقرير شامل عن:
  - معلومات المستثمر
  - المحافظ والاستثمارات
  - الربح/الخسارة لكل استثمار
  - جميع المعاملات

---

## 🔗 العلاقات بين الكلاسات

### 1. وراثة (Inheritance):
```
User (Parent)
  ↓ extends
Investor (Child)
```

### 2. التجميع (Aggregation):
```
Investor
  ↓ has-many
Portfolio
  ↓ has-many       ↓ has-many
Investment        Transaction
```

### 3. التعاون (Collaboration):
- Main.java يستخدم جميع الكلاسات الأخرى
- Portfolio يحتاج Investor (في البناء)
- Investment و Transaction مرتبطين بـ Portfolio

---

## 🚀 كيفية الاستخدام

### تشغيل المشروع:
```bash
# 1. تجميع الملفات
javac *.java

# 2. التشغيل
java Main

# أو استخدام ملف التشغيل
run.bat  (Windows)
```

### السيناريو الكامل:

```
┌─────────────────────────────────────────┐
│ 1. إنشاء مستثمر                        │
│    - Name: Ahmed                        │
│    - Email: ahmed@example.com          │
│    - Balance: $10,000                  │
│    - Risk: Medium                      │
└─────────────────────────────────────────┘
            ↓
┌─────────────────────────────────────────┐
│ 2. إنشاء محفظة                         │
│    - Portfolio #1 للمستثمر Ahmed        │
└─────────────────────────────────────────┘
            ↓
┌─────────────────────────────────────────┐
│ 3. إضافة استثمار                        │
│    - Name: Apple Stock                  │
│    - Type: Equity                       │
│    - Quantity: 10                       │
│    - Purchase Price: $150              │
│    - Current Price: $170               │
└─────────────────────────────────────────┘
            ↓
┌─────────────────────────────────────────┐
│ 4. إضافة معاملة                         │
│    - Type: Buy                          │
│    - Amount: $1,500                     │
│    - Date: 2025-10-22                   │
└─────────────────────────────────────────┘
            ↓
┌─────────────────────────────────────────┐
│ 5. إيداع أموال إضافية                   │
│    - Deposit: $5,000                   │
│    - New Balance: $15,000              │
└─────────────────────────────────────────┘
            ↓
┌─────────────────────────────────────────┐
│ 6. عرض الأداء والتقارير                 │
│    - Profit/Loss per investment        │
│    - Portfolio performance             │
│    - Transaction history               │
└─────────────────────────────────────────┘
```

---

## 📊 أمثلة على البيانات

### مثال كامل:

```java
// 1. إنشاء مستثمر
Investor ahmed = new Investor(1, "Ahmed", "ahmed@example.com", "1234", 
                              10000, "Medium");

// 2. إنشاء محفظة
Portfolio portfolio = new Portfolio(101, ahmed);
ahmed.addPortfolio(portfolio);

// 3. إضافة استثمار
Investment apple = new Investment(201, "Apple Stock", "Equity", 
                                   10, 150, 170);
portfolio.addInvestment(apple);

// 4. إضافة معاملة
Transaction buy = new Transaction(301, "Buy", 1500, "2025-10-22");
portfolio.addTransaction(buy);

// 5. إيداع أموال
ahmed.depositFunds(5000);

// 6. حساب الأداء
portfolio.calculatePerformance();
// Output: Portfolio 101 performance: invested=1500.0, current=1700.0

// 7. تنفيذ المعاملة
buy.executeTransaction();
// Output: Transaction executed: 301

// 8. حساب الربح/الخسارة
double profit = apple.calculateProfitLoss();
// Output: 200.0 (ربح $200)
```

---

## 🎓 مفاهيم البرمجة المستخدمة

1. **Object-Oriented Programming (OOP)**
   - Encapsulation (التغليف)
   - Inheritance (الوراثة)
   - Polymorphism (التعددية)

2. **Data Structures**
   - ArrayList
   - List

3. **Input/Output**
   - Scanner للـ Input
   - System.out للـ Output

4. **Error Handling**
   - التحقق من الرصيد قبل السحب
   - التحقق من وجود مستثمرين/محافظ

---

## 📈 الميزات الحالية

✅ إدارة المستثمرين (إضافة، عرض)
✅ إدارة المحافظ الاستثمارية
✅ تتبع الاستثمارات
✅ حساب الربح/الخسارة
✅ تسجيل المعاملات المالية
✅ إدارة الأرصدة
✅ عرض التقارير
✅ واجهة تفاعلية ديناميكية

---

## 🔮 التطوير المستقبلي

- [ ] قاعدة بيانات لتخزين البيانات بشكل دائم
- [ ] واجهة مستخدم رسومية (GUI)
- [ ] نظام المصادقة والتسجيل (Login)
- [ ] تقارير PDF
- [ ] تقارير بيانية (Graphs)
- [ ] نظام إشعارات
- [ ] دعم عملات متعددة
- [ ] API للربط مع أنظمة خارجية

---

## 📝 ملاحظات مهمة

1. **تخزين البيانات:** حالياً البيانات تُخزن في الذاكرة فقط (RAM)، عند إغلاق البرنامج تُفقد البيانات
2. **المصادقة:** لا يوجد نظام كلمات مرور فعلي - البيانات موجودة لكن غير مستخدمة في التحقق
3. **Validation:** يحتاج المزيد من التحقق من صحة المدخلات

---

## 👥 نمط الاستخدام

```
Session Starting
  ↓
[User Input]
  ↓
[Business Logic Processing]
  ↓
[Data Storage/Memory]
  ↓
[Output to Console]
  ↓
[Back to Menu]
  ↓
Continue Until Exit
```

---

© 2025 Investment Company System

