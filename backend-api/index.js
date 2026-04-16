const express = require('express');
const mysql = require('mysql2');
const cors = require('cors');

const app = express();
app.use(cors());
app.use(express.json());

const db = mysql.createConnection({
  host: 'localhost',
  user: 'Your_Username',
  password: 'Your_Password', // your password
  database: 'studentdb'
});

db.connect(err => {
  if (err) {
    console.log(err);
    return;
  }
  console.log("✅ MySQL Connected");
});


// GET all students
app.get('/students', (req, res) => {
  db.query('SELECT * FROM students', (err, result) => {
    if (err) return res.status(500).send(err);
    res.json(result);
  });
});

// ADD student
app.post('/students', (req, res) => {
  const { id, name, rollno, phone, email, branch } = req.body;

  db.query(
    'INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)',
    [id, name, rollno, phone, email, branch],
    (err, result) => {
      if (err) return res.status(500).send(err);
      res.json({ message: "Student Added" });
    }
  );
});

// DELETE
app.delete('/students/:id', (req, res) => {
  db.query('DELETE FROM students WHERE id=?', [req.params.id], (err, result) => {
    if (err) return res.status(500).send(err);
    res.json({ message: "Deleted" });
  });
});

// UPDATE
app.put('/students/:id', (req, res) => {
  const { name, rollno, phone, email, branch } = req.body;

  db.query(
    'UPDATE students SET name=?, rollno=?, phone=?, email=?, branch=? WHERE id=?',
    [name, rollno, phone, email, branch, req.params.id],
    (err, result) => {
      if (err) return res.status(500).send(err);
      res.json({ message: "Updated" });
    }
  );
});

app.listen(5000, () => console.log("🚀 Server running on port 5000"));