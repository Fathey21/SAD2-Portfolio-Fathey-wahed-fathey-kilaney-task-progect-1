# ملخص المشروع - Investment Company System

## 📌 نظرة سريعة

نظام إدارة شركة استثمار مكتوب بلغة Java، يتيح إدارة كاملة للمستثمرين ومحافظهم الاستثمارية.

---

## 📁 الملفات الرئيسية (6 ملفات)

### 1. **User.java** (41 سطر)
- **الوظيفة:** كلاس أساسي يمثل أي مستخدم
- **الحقول:** رقم المستخدم، الاسم، البريد، كلمة المرور، الدور
- **الأهمية:** أساسي للوراثة - Investor يرث منه

### 2. **Investor.java** (53 سطر) ⭐
- **الوظيفة:** يمثل مستثمر في النظام
- **يرث من:** User
- **الحقول الإضافية:** 
  - الرصيد (balance)
  - مستوى المخاطرة (riskLevel)
  - قائمة المحافظ (portfolios)
- **الوظائف الرئيسية:**
  - إضافة محفظة
  - إيداع أموال
  - سحب أموال
  - عرض المحافظ

### 3. **Portfolio.java** (58 سطر) ⭐
- **الوظيفة:** يمثل محفظة استثمارية
- **الحقول:**
  - رقم المحفظة
  - المالك (Investor)
  - قائمة الاستثمارات
  - قائمة المعاملات
- **الوظائف الرئيسية:**
  - إضافة استثمار
  - إضافة معاملة
  - **حساب الأداء** (أهم وظيفة)

### 4. **Investment.java** (63 سطر) ⭐
- **الوظيفة:** يمثل استثمار فردي (سهم، سند، إلخ)
- **الحقول:** اسم، نوع، كمية، سعر الشراء، السعر الحالي
- **الوظائف الرئيسية:**
  - **حساب الربح/الخسارة**
  - تحديث السعر

### 5. **Transaction.java** (57 سطر)
- **الوظيفة:** يمثل معاملة مالية
- **الحقول:** رقم، نوع (Buy/Sell)، المبلغ، التاريخ، الحالة
- **الوظائف الرئيسية:**
  - تنفيذ المعاملة
  - إلغاء المعاملة

### 6. **Main.java** (378 سطر) 🎯
- **الوظيفة:** الواجهة التفاعلية للنظام
- **المتغيرات:**
  - قائمة المستثمرين
  - عدادات للأرقام التسلسلية
  - Scanner للإدخال
- **القائمة الرئيسية (8 خيارات):**
  1. Add New Investor
  2. Display All Investors
  3. Manage Portfolios
  4. Manage Investments
  5. Manage Transactions
  6. Deposit/Withdraw Funds
  7. View Reports
  8. Exit

---

## 🔄 العلاقات بين الكلاسات

### 1. وراثة (Inheritance)
```
User (الأب)
  ↓
Investor (الابن)
```

### 2. التجميع (Aggregation)
```
Investor
  ├─ has-many → Portfolio
      ├─ has-many → Investment
      └─ has-many → Transaction
```

---

## 🎯 السير الكامل (Workflow)

```
1. Start Application (Main.java)
   ↓
2. Main Menu appears
   ↓
3. User chooses option (1-8)
   ↓
4. Execute selected function
   ↓
5. Back to menu or Exit
```

---

## 💻 مثال عملي

```java
// 1️⃣ إنشاء مستثمر
Investor ahmed = new Investor(1, "Ahmed", "ahmed@example.com", 
                               "1234", 10000, "Medium");

// 2️⃣ إنشاء محفظة
Portfolio portfolio = new Portfolio(101, ahmed);
ahmed.addPortfolio(portfolio);

// 3️⃣ إضافة استثمار
Investment appleStock = new Investment(201, "Apple Stock", 
                                       "Equity", 10, 150, 170);
portfolio.addInvestment(appleStock);

// 4️⃣ إضافة معاملة
Transaction buy = new Transaction(301, "Buy", 1500, "2025-10-22");
portfolio.addTransaction(buy);

// 5️⃣ إيداع أموال
ahmed.depositFunds(5000);

// 6️⃣ حساب الأداء
portfolio.calculatePerformance();
// Output: Portfolio 101 performance: invested=1500.0, current=1700.0

// 7️⃣ حساب الربح
double profit = appleStock.calculateProfitLoss();
// Output: 200.0 (ربح 200 دولار)
```

---

## 📊 الميزات الرئيسية

✅ نظام إدارة مستثمرين كامل
✅ إدارة محافظ متعددة
✅ تتبع الاستثمارات
✅ حساب الربح/الخسارة التلقائي
✅ تسجيل المعاملات المالية
✅ إدارة الأرصدة
✅ عرض تقارير مفصلة
✅ واجهة تفاعلية سهلة الاستخدام

---

## 🚀 كيفية التشغيل

```bash
# التجميع
javac *.java

# التشغيل
java Main
```

---

## 📂 بنية الملفات

```
InvestmentCompanySystem/
├── User.java              (كلاس أساسي)
├── Investor.java          (كلاس المستثمر)
├── Portfolio.java         (كلاس المحفظة)
├── Investment.java        (كلاس الاستثمار)
├── Transaction.java       (كلاس المعاملة)
├── Main.java              (البرنامج الرئيسي)
├── SYSTEM_DOCUMENTATION.md (توثيق شامل)
├── QUICK_GUIDE.md         (دليل سريع)
├── SUMMARY_AR.md          (هذا الملف)
├── README.md              (دليل المشروع)
├── run.bat               (تشغيل Windows)
└── run.ps1               (تشغيل PowerShell)
```

---

## 📌 ملاحظات مهمة

1. **تخزين البيانات:** حالياً في الذاكرة فقط (تفقد عند إغلاق البرنامج)
2. **عدم وجود نظام تسجيل دخول فعلي**
3. **التحقق من المدخلات:** بسيط حالياً
4. **التقارير:** تُعرض في Console فقط

---

## 🎓 ما تعلمته

### مفاهيم Java:
- Object-Oriented Programming
- Inheritance
- Encapsulation
- ArrayList
- Scanner
- Exception Handling

### أنماط التصميم:
- Base Class / Derived Class
- Aggregation (Has-Many)
- Static Methods
- Singleton Pattern (Scanner)

---

## 📈 الإحصائيات

- **عدد الملفات:** 6 ملفات Java
- **إجمالي الأسطر:** ~650 سطر
- **الكلاسات:** 5 كلاسات
- **الطرق:** ~40 method
- **الوظائف التفاعلية:** 8 وظائف رئيسية

---

## 🔮 التحسينات المقترحة

1. إضافة قاعدة بيانات (MySQL/PostgreSQL)
2. واجهة رسومية (JavaFX/Swing)
3. نظام تسجيل دخول
4. حفظ البيانات في ملفات
5. تقارير PDF
6. دعم العملات المتعددة

---

تم إعداد التوثيق الكامل للمشروع! 🎉

