import ProgramCard from "./components/ProgramCard.jsx";
import {useEffect, useState} from "react";
import {createProgram, deleteProgram, fetchPrograms} from "./api/programs.js";
import ProgramDetail from "./components/ProgramDetail.jsx";
import ProgramForm from "./components/ProgramForm.jsx";

function App() {
  const [programs, setPrograms] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [selectedId, setSelectedId] = useState(null)
  const [search, setSearch] = useState('')
  const [creating, setCreating] = useState(false)

  useEffect(() => {
    async function loadPrograms() {
      try{
        const data = await fetchPrograms()
        setPrograms(data)
      } catch (err) {
        setError(err.message)
      } finally {
        setLoading(false)
      }

    }

    loadPrograms()
  }, [])

  function handleCreated(newProgram) {
    setPrograms([...programs, newProgram])
    setCreating(false)
  }

  async function handleDuplicate(program) {
    try {
      const copy = await createProgram({ name: `${program.name} copy`, exercises: program.exercises})
      setPrograms([...programs, copy])
      setSelectedId(copy.id)
    } catch (err) {
      window.alert('Could not duplicate: ' + err.message)
    }

  }

  async function handleDelete(id) {
    if (!window.confirm('Delete this program?')) {
      return
    }
    try {
      await deleteProgram(id)
      setPrograms(programs.filter((program) => program.id !== id))
      setSelectedId(null)
    } catch (err) {
      window.alert('Could not delete: ' + err.message)
    }
  }

  if (loading) {
    return <main className="app muted">Loading...</main>
  }

  if (error) {
    return <main className="app error">Could not load programs: {error}</main>
  }

  if (creating) {
    return <ProgramForm onCreated={handleCreated} onCancel={() => setCreating(false)} />
  }

  const selectedProgram = programs.find((program) => program.id === selectedId)

  if (selectedProgram) {
    return <ProgramDetail
        program={selectedProgram}
        onBack={() => setSelectedId(null)}
        onDelete={() => handleDelete(selectedProgram.id)}
        onDuplicate={() => handleDuplicate(selectedProgram)}
    />
  }

  const visiblePrograms = programs.filter((program) =>
      program.name.toLowerCase().includes(search.toLowerCase())
  )

  return (
      <main className="app">
        <h1>My programs</h1>
        <button className="back" onClick={() => setCreating(true)}>New program</button>
        <input
          aria-label="Search programs"
          value={search}
          onChange={(event) => setSearch(event.target.value)}
        />
        <p className="muted">{visiblePrograms.length} programs</p>
        <div className="list">
          {visiblePrograms.map((program) => (
              <ProgramCard key={program.id} program={program} onSelect={setSelectedId} />
          ))}
        </div>
      </main>
  )
}

export default App