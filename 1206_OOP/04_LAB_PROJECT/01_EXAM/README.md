<div align="center">
  <h1>🏆 Lab Exam 1 — Bank Account System</h1>
  <p><em>SE 1206L Object-Oriented Concepts Lab — Timed Exam Submission</em></p>
  <hr>
</div>

<details open>
  <summary><b>📋 EXAM INFO</b></summary>
  <br>
  <table>
    <tbody>
      <tr>
        <td align="left" width="30%"><b>📅 Type</b></td>
        <td align="left" width="70%"><code>OOP Lab Exam 1 (60 Minutes · 20 Marks)</code></td>
      </tr>
      <tr>
        <td align="left"><b>📅 Date</b></td>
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
  <summary><b>🛠️ SOURCE FILES</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="28%">Class</th>
        <th align="left" width="47%">Description</th>
        <th align="center" width="25%">Source File</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td><code>BankAccount</code></td>
        <td>Protects customer fields with <code>private</code> access, validates <code>$100.0</code> minimum opening deposit, sets transaction limit by gender (<code>5000</code> / <code>4500</code>), and implements <code>deposit()</code>, <code>withdraw()</code>, <code>transfer()</code>, <code>getBalance()</code>, and <code>getDetails()</code></td>
        <td align="center">📄 <a href="BankAccount.java"><code>BankAccount.java</code></a></td>
      </tr>
      <tr>
        <td><code>AccountManagement_Terminal</code></td>
        <td>Interactive <code>Scanner</code> driver simulating Female &amp; Male accounts, deposit/withdrawal, inter-account transfer, and summary display</td>
        <td align="center">📄 <a href="AccountManagement_Terminal.java"><code>AccountManagement_Terminal.java</code></a></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>⚙️ KEY RULES IMPLEMENTED</b></summary>
  <br>
  <ul>
    <li>Minimum opening deposit of <code>$100.0</code> (otherwise balance initializes to <code>$0.0</code> with a warning)</li>
    <li>Single transaction limit: <code>5000</code> for <code>Female</code> and <code>4500</code> for <code>Male</code></li>
    <li>Deposits accepted for <code>0 &lt; amount &lt;= 20000.0</code></li>
    <li>Withdrawals and transfers verify positive amount, transaction limit, and sufficient balance</li>
  </ul>
</details>
