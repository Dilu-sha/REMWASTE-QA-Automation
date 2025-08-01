import React, { useState } from 'react';
//import Login from './components/Login';
import Login from './components/Login';
import TodoList from './components/TodoList';

function App() {
  const [token, setToken] = useState(null);

  return (
    <div style={{ maxWidth: 600, margin: 'auto', padding: 20 }}>
      {!token ? (
        <Login setToken={setToken} />
      ) : (
        <TodoList token={token} />
      )}
    </div>
  );
}

export default App;