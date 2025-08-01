// server.js

const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');
const app = express();
const PORT = 5000;

app.use(cors());
app.use(bodyParser.json());

let todos = [
  { id: 1, title: "Buy groceries" },
  { id: 2, title: "Study QA assignment" }
  
];

const USER = { username: 'admin', password: '1234' };

// Login route
app.post('/login', (req, res) => {
  const { username, password } = req.body;
  if (username === USER.username && password === USER.password) {
    res.status(200).json({ message: 'Login successful' });
  } else {
    res.status(401).json({ message: 'Invalid credentials' });
  }
});
// Get all todos
app.get('/items', (req, res) => {
  res.json(todos);
});

// Add a todo
app.post('/items', (req, res) => {
  console.log("Received body:", req.body); 

  const { title } = req.body;

  if (!title || title.trim() === '') {
    return res.status(400).json({ error: 'Title is required' });
  }

  const newItem = { id: Date.now(), title: title.trim() };
  todos.push(newItem);
  res.status(201).json(newItem);
});


// Update a todo
app.put('/items/:id', (req, res) => {
  const id = parseInt(req.params.id);
  const index = todos.findIndex(item => item.id === id);
  if (index !== -1) {
    todos[index].title = req.body.title;
    res.json(todos[index]);
  } else {
    res.status(404).json({ message: 'Item not found' });
  }
});

// Delete a todo

app.delete('/items/:id', (req, res) => {
  const id = parseInt(req.params.id);
  const index = todos.findIndex(item => item.id === id);
  console.log('Trying to delete ID:', id, 'Found at index:', index);

  if (index === -1) {
    return res.status(404).json({ message: 'Item not found' });
  }

  todos.splice(index, 1);
  res.json({ message: 'Item deleted' });
});

app.listen(PORT, () => {
  console.log(`Server running on http://localhost:${PORT}`);
});
