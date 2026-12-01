<div align="center">
  <h1>🔬 CSE 1215 - Lab Experiments</h1>
  <p><em>Hands-on Data Structures &amp; Algorithms Tasks (C)</em></p>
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
        <td>Session 1 (Labs 01–03)</td>
        <td>Memory Addresses, Student Struct Array &amp; Struct Pointers</td>
        <td align="center"><code>09/11/2026</code></td>
      </tr>
      <tr>
        <td>Session 2 (Labs 04–05)</td>
        <td>Linked List Basics &amp; Chained Student Records; Lab Project 1 (<a href="../04_LAB_PROJECT/01_STUDENT/"><code>01_STUDENT/</code></a>)</td>
        <td align="center"><code>16/11/2026</code></td>
      </tr>
      <tr>
        <td>Session 3 (Lab 06)</td>
        <td>Dynamic Singly Linked List — Head/Tail/Position Insertion &amp; Deletion by Value</td>
        <td align="center"><code>23/11/2026</code></td>
      </tr>
      <tr>
        <td>Session 4 (Labs 07–09)</td>
        <td>Recursive Factorial, Fibonacci Sequence &amp; Binary Search</td>
        <td align="center"><code>30/11/2026</code></td>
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
        <th align="center" width="6%">#</th>
        <th align="left" width="27%">Program</th>
        <th align="left" width="42%">Description</th>
        <th align="center" width="25%">Source File</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td align="center">1</td>
        <td>Memory Address Inspector</td>
        <td>Prints memory addresses (<code>%p</code>) of scalar variables and contiguous array elements.</td>
        <td align="center">🧪 <a href="01_lab_find_add.c"><code>01_lab_find_add.c</code></a></td>
      </tr>
      <tr>
        <td align="center">2</td>
        <td>Student Struct Array</td>
        <td>Reads 10 student records (<code>roll</code>, <code>name</code>, <code>cgpa</code>) from <code>input.txt</code> into a global <code>Student</code> array.</td>
        <td align="center">🧪 <a href="02_student_struct.c"><code>02_student_struct.c</code></a></td>
      </tr>
      <tr>
        <td align="center">3</td>
        <td>Student Struct Pointers</td>
        <td>Passes <code>Student *</code> pointers to <code>add_student()</code> and <code>get_student()</code> using <code>ptr-&gt;</code> access.</td>
        <td align="center">🧪 <a href="03_student_struct_ptr.c"><code>03_student_struct_ptr.c</code></a></td>
      </tr>
      <tr>
        <td align="center">4</td>
        <td>Linked Student Records</td>
        <td>Reads records from <code>data/student_input.txt</code>, chains <code>struct Student *next</code> links, and traverses the list.</td>
        <td align="center">🧪 <a href="04_link_list_student.c"><code>04_link_list_student.c</code></a></td>
      </tr>
      <tr>
        <td align="center">5</td>
        <td>Basic Linked List</td>
        <td>Manually links three stack-allocated <code>Student</code> structs (<code>a -&gt; b -&gt; c -&gt; NULL</code>) and prints node addresses.</td>
        <td align="center">🧪 <a href="05_link_list_basic.c"><code>05_link_list_basic.c</code></a></td>
      </tr>
      <tr>
        <td align="center">6</td>
        <td>Linked List Insert &amp; Delete</td>
        <td>Heap-allocated singly linked list with <code>insertAtHead</code>, <code>insertAtTail</code>, <code>insertAtPosition</code>, <code>deleteNode</code>, and <code>deleteList</code> reading from <code>data/input.txt</code>.</td>
        <td align="center">🧪 <a href="06_link_insert_delete.c"><code>06_link_insert_delete.c</code></a></td>
      </tr>
      <tr>
        <td align="center">7</td>
        <td>Recursive Factorial</td>
        <td>Computes <code>n!</code> using a recursive <code>factorial(int n)</code> function.</td>
        <td align="center">🧪 <a href="07_factorial.c"><code>07_factorial.c</code></a></td>
      </tr>
    </tbody>
  </table>
</details>

<br>

<details open>
  <summary><b>📁 DATA &amp; SCHEDULE FILES</b></summary>
  <br>
  <table>
    <thead>
      <tr>
        <th align="left" width="35%">Item</th>
        <th align="left" width="65%">Description</th>
      </tr>
    </thead>
    <tbody>
      <tr>
        <td>📁 <a href="data/"><code>data/</code></a></td>
        <td>Input and output files (<code>input.txt</code>, <code>student_input.txt</code>, <code>student_output.bin</code>)</td>
      </tr>
      <tr>
        <td>📝 <a href="robots.txt"><code>robots.txt</code></a></td>
        <td>Chronological log of lab session dates</td>
      </tr>
    </tbody>
  </table>
</details>
