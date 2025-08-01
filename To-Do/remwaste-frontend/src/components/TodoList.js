import React, { useEffect, useState } from 'react';

function TodoList() {
  const [todos, setTodos] = useState([]);
  const [newTitle, setNewTitle] = useState('');
  const [editingId, setEditingId] = useState(null);
  const [editingTitle, setEditingTitle] = useState('');
  const [error, setError] = useState('');

  const fetchTodos = async () => {
    try {
      const res = await fetch('http://localhost:5000/items');
      const data = await res.json();
      setTodos(data);
    } catch {
      setError('Failed to fetch todos');
    }
  };

  useEffect(() => {
    fetchTodos();
  }, []);

  const addTodo = async () => {
    if (!newTitle.trim()) return;
    try {
      const res = await fetch('http://localhost:5000/items', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title: newTitle }),
      });
      if (res.ok) {
        const todo = await res.json();
        setTodos([...todos, todo]);
        setNewTitle('');
      } else {
        setError('Failed to add todo');
      }
    } catch {
      setError('Server error');
    }
  };

  const deleteTodo = async (id) => {
    try {
      const res = await fetch(`http://localhost:5000/items/${id}`, { method: 'DELETE' });
      if (res.ok) {
        setTodos(todos.filter((t) => t.id !== id));
      } else {
        setError('Failed to delete todo');
      }
    } catch {
      setError('Server error');
    }
  };

  const startEditing = (id, currentTitle) => {
    setEditingId(id);
    setEditingTitle(currentTitle);
    setError('');
  };

  const cancelEditing = () => {
    setEditingId(null);
    setEditingTitle('');
    setError('');
  };

  const saveEditing = async (id) => {
    if (!editingTitle.trim()) return;
    try {
      const res = await fetch(`http://localhost:5000/items/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title: editingTitle }),
      });
      if (res.ok) {
        const updated = await res.json();
        setTodos(todos.map(t => (t.id === id ? updated : t)));
        cancelEditing();
      } else {
        setError('Failed to update todo');
      }
    } catch {
      setError('Server error');
    }
  };

  return (
    <div>
      <h2>Todo List</h2>
      <input
        value={newTitle}
        onChange={(e) => setNewTitle(e.target.value)}
        placeholder="New todo"
      />
      <button onClick={addTodo}>Add</button>
      {error && <p style={{ color: 'red' }}>{error}</p>}
      <ul>
        {todos.map((todo) => (
          <li key={todo.id}>
            {editingId === todo.id ? (
              <>
                <input
                  value={editingTitle}
                  onChange={(e) => setEditingTitle(e.target.value)}
                />
                <button onClick={() => saveEditing(todo.id)}>Save</button>
                <button onClick={cancelEditing}>Cancel</button>
              </>
            ) : (
              <>
                {todo.title}{' '}
                <button onClick={() => startEditing(todo.id, todo.title)}>Edit</button>{' '}
                <button onClick={() => deleteTodo(todo.id)}>Delete</button>
              </>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default TodoList;
