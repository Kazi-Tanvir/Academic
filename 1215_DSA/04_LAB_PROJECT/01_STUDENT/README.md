<div align="center">
  <h1>🎓 Project 1 — Student Record Processor</h1>
  <p><em>Struct Pointers &amp; File Stream Processing in C</em></p>
  <hr>
</div>

<details open>
  <summary><b>📋 PROJECT INFO</b></summary>
  <br>
  <table>
    <tbody>
      <tr>
        <td align="left" width="30%"><b>💻 Problem</b></td>
        <td align="left" width="70%"><code>Read student records via struct pointers and export formatted output to file</code></td>
      </tr>
      <tr>
        <td align="left"><b>📅 Date</b></td>
        <td align="left"><code>16/11/2026</code></td>
      </tr>
      <tr>
        <td align="left"><b>🗂️ Language</b></td>
        <td align="left"><code>C (stdio.h)</code></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>🛠️ FILES</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="30%">File</th>
        <th align="left" width="50%">Description</th>
        <th align="center" width="20%">Status</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>📄 <a href="main.c"><code>main.c</code></a></td>
        <td>Defines <code>Student</code> struct (<code>roll</code>, <code>name</code>, <code>cgpa</code>), reads 10 records from <code>data/student_input.txt</code> via <code>add_student(Student *)</code>, and writes formatted lines to <code>data/student_output.bin</code> via <code>get_student(Student *)</code></td>
        <td align="center"><code>✅ Done</code></td>
      </tr>
      <tr>
        <td>⚙️ <a href="main.exe"><code>main.exe</code></a></td>
        <td>Compiled Windows binary</td>
        <td align="center"><code>✅ Built</code></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>⚙️ HOW IT WORKS</b></summary>
  <br>
  <ul>
    <li>Redirects <code>stdin</code> to <code>data/student_input.txt</code> using <code>freopen()</code></li>
    <li>Populates up to <code>MAX = 50</code> <code>Student</code> structs (looping 10 entries) via pointer parameter <code>ptr-&gt;</code></li>
    <li>Opens <code>data/student_output.bin</code> in <code>"w+"</code> mode and writes each record with <code>fprintf()</code></li>
  </ul>
</details>
