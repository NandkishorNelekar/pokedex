import React, { useState } from 'react';
import './App.css';

function App() {
  const [search, setSearch] = useState('');
  const [pokemon, setPokemon] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const fetchPokemon = async (e) => {
    e.preventDefault();
    if (!search.trim()) return;

    setLoading(true);
    setError('');
    setPokemon(null);

    try {
      const res = await fetch(`http://localhost:8080/api/v1/pokemon/${search.trim().toLowerCase()}`);
      if (!res.ok) throw new Error('Pokemon not found');
      const data = await res.json();
      setPokemon(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container">
      <div className="search-box">
        <h1>Pokedex</h1><br />
        <p>Search Pokemon by name and get pokemon details</p>
        <br />
        <hr />
        <form onSubmit={fetchPokemon}>
          <input 
            type="text" 
            placeholder="Search Pokemon name... eg pikachu,abra...." 
            value={search} 
            onChange={(e) => setSearch(e.target.value)} 
          />
          <button type="submit">{loading ? '...' : 'Go'}</button>
        </form>
      </div>

      {error && <p className="error">{error}</p>}

      {pokemon && (
        <div className="card">
          <img 
            src={pokemon.sprites.other['official-artwork'].front_default || pokemon.sprites.front_default} 
            alt={pokemon.name} 
          />
          <h2>{pokemon.name.toUpperCase()}</h2>
          
          <div className="types">
            {pokemon.types.map(t => (
              <span key={t.type.name} className={`type ${t.type.name}`}>
                {t.type.name}
              </span>
            ))}
          </div>

          <div className="stats">
            <div><strong>Height:</strong> {pokemon.height / 10} m</div>
            <div><strong>Weight:</strong> {pokemon.weight / 10} kg</div>
          </div>
        </div>
      )}
    </div>
  );
}

export default App;