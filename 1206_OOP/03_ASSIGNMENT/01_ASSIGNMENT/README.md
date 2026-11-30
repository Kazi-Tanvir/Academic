<div align="center">
  <h1>📝 Assignment 1 — Bank Account Management System</h1>
  <p><em>Bangladesh Heritage Bank Prototype (Encapsulation, Validation &amp; Object Interaction)</em></p>
  <hr>
</div>

<details open>
  <summary><b>📋 ASSIGNMENT DETAILS</b></summary>
  <br>
  <table>
    <tbody>
      <tr>
        <td align="left" width="30%" valign="top"><b>💻 Problem</b></td>
        <td align="left" width="70%">
          Build a prototype Bank Account Management System for Bangladesh Heritage Bank with an encapsulated <code>BankAccount</code> blueprint class and an <code>AccountManagement_Terminal</code> console driver supporting deposits, withdrawals, object-to-object fund transfers, and account summaries.
        </td>
      </tr>
      <tr>
        <td align="left"><b>📅 Submission Date</b></td>
        <td align="left"><code>23/11/2026</code></td>
      </tr>
      <tr>
        <td align="left"><b>🗂️ Language</b></td>
        <td align="left"><code>Java (java.util.Scanner)</code></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>📂 SOURCE &amp; SPEC FILES</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="28%">Component</th>
        <th align="left" width="47%">Description</th>
        <th align="center" width="25%">File</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>BankAccount Blueprint</td>
        <td>Private attributes (<code>accountNumber</code>, <code>accountHolder</code>, <code>gender</code>, <code>balance</code>, <code>limit</code>), opening deposit check (<code>&gt;= $100.0</code>), gender-based limits (<code>5000</code> / <code>4500</code>), <code>deposit()</code>, <code>withdraw()</code>, <code>transfer()</code>, <code>getBalance()</code>, and <code>getDetails()</code></td>
        <td align="center">📄 <a href="BankAccount.java"><code>BankAccount.java</code></a></td>
      </tr>
      <tr>
        <td>Terminal Simulation</td>
        <td>Reads details for Account 1 (<code>Female</code>) and Account 2 (<code>Male</code>) via <code>Scanner</code>, runs deposit, withdrawal, transfer (1 → 2), and prints both summaries</td>
        <td align="center">📄 <a href="AccountManagement_Terminal.java"><code>AccountManagement_Terminal.java</code></a></td>
      </tr>
      <tr>
        <td>Problem Specification</td>
        <td>Full problem statement and console simulation requirements</td>
        <td align="center">📝 <a href="Lab%20Exam%201%20OOP.md"><code>Lab Exam 1 OOP.md</code></a></td>
      </tr>
    </tbody>
  </table>
</details>
