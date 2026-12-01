<div align="center">
  <h1>🔬 SE 1206L - Lab Experiments</h1>
  <p><em>Hands-on Object-Oriented Programming Tasks (Java)</em></p>
  <hr>
</div>

<details open>
  <summary><b>📅 LAB LOG</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="20%">Lab Session</th>
        <th align="left" width="60%">Tasks / Topics</th>
        <th align="center" width="20%">Date</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>Week 1</td>
        <td>Class Modeling Scenarios — <code>StudentIDCard</code>, <code>VendingItem</code>, <code>BankAccount</code> &amp; <code>AccountManagement</code></td>
        <td align="center"><code>09/11/2026</code></td>
      </tr>
      <tr>
        <td>Week 2</td>
        <td>Logical Operations &amp; Interactive Drivers — Terminal, <code>JOptionPane</code> &amp; Swing GUI (<code>week2</code>)</td>
        <td align="center"><code>16/11/2026</code></td>
      </tr>
      <tr>
        <td>Week 3</td>
        <td>Lab Exam 1 &amp; Lab Project 1 Submission (see <a href="../04_LAB_PROJECT/01_EXAM/"><code>04_LAB_PROJECT/01_EXAM/</code></a> &amp; <a href="../03_ASSIGNMENT/01_ASSIGNMENT/"><code>03_ASSIGNMENT/01_ASSIGNMENT/</code></a>)</td>
        <td align="center"><code>01/12/2026</code></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>📂 LAB FOLDERS</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="25%">Folder</th>
        <th align="left" width="55%">Description</th>
        <th align="center" width="20%">Date</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>🧪 <a href="01_WEEK/"><code>01_WEEK/</code></a></td>
        <td>Case studies mapping nouns/verbs into Java classes, constructors, private fields, and methods</td>
        <td align="center"><code>09/11/2026</code></td>
      </tr>
      <tr>
        <td>🧪 <a href="02_WEEK/"><code>02_WEEK/</code></a></td>
        <td>BankAccount with logical validation plus Terminal, <code>JOptionPane</code>, and Swing GUI drivers</td>
        <td align="center"><code>16/11/2026</code></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>🛠️ EXPERIMENT DETAILS</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="30%">Program</th>
        <th align="left" width="45%">Description</th>
        <th align="center" width="25%">Source File</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>Digital Student ID Card</td>
        <td>Tracks <code>studentName</code>, <code>studentId</code>, and <code>printBalance</code> with top-up and print fee deduction</td>
        <td align="center">🧪 <a href="01_WEEK/StudentIDCard.java"><code>StudentIDCard.java</code></a></td>
      </tr>
      <tr>
        <td>Vending Machine Item</td>
        <td>Manages item name, unit price, and stock quantity with purchase, restock, and stock check methods</td>
        <td align="center">🧪 <a href="01_WEEK/VendingItem.java"><code>VendingItem.java</code></a></td>
      </tr>
      <tr>
        <td>Bank Account (Week 1)</td>
        <td>Encapsulates account holder, account number, and balance with overloaded constructors</td>
        <td align="center">🧪 <a href="01_WEEK/BankAccount.java"><code>BankAccount.java</code></a></td>
      </tr>
      <tr>
        <td>Week 1 Driver</td>
        <td>Exercises <code>StudentIDCard</code>, <code>VendingItem</code>, and <code>BankAccount</code> instances in <code>main</code></td>
        <td align="center">🧪 <a href="01_WEEK/AccountManagement.java"><code>AccountManagement.java</code></a></td>
      </tr>
      <tr>
        <td>Bank Account (Week 2)</td>
        <td>Adds <code>isActive</code> state and compound logical (<code>&amp;&amp;</code>) validation for deposits and withdrawals</td>
        <td align="center">🧪 <a href="02_WEEK/BankAccount.java"><code>BankAccount.java</code></a></td>
      </tr>
      <tr>
        <td>Terminal Account Manager</td>
        <td>Interactive <code>Scanner</code> console driver for creating an account and executing transactions</td>
        <td align="center">🧪 <a href="02_WEEK/AccountManagement_Terminal.java"><code>AccountManagement_Terminal.java</code></a></td>
      </tr>
      <tr>
        <td>Dialog UI Account Manager</td>
        <td>Interactive dialog-driven version using <code>javax.swing.JOptionPane</code></td>
        <td align="center">🧪 <a href="02_WEEK/AccountManagement_UI.java"><code>AccountManagement_UI.java</code></a></td>
      </tr>
      <tr>
        <td>Swing GUI Account Manager</td>
        <td>Event-driven <code>JFrame</code> desktop form (<code>AccountManagement_UI_v2</code>) with action buttons</td>
        <td align="center">🧪 <a href="02_WEEK/AccountManagement_UI_v2.java"><code>AccountManagement_UI_v2.java</code></a></td>
      </tr>
    </tbody>
  </table>
</details>
