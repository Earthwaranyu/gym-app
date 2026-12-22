import ProgramCard from "./components/ProgramCard.jsx";
import {useEffect, useState} from "react";
import {fetchPrograms} from "./api/programs.js";
import ProgramDetail from "./components/ProgramDetail.jsx";

function App() {
  const [programs, setPrograms] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [selectedId, setSelectedId] = useState(null)
  const [search, setSearch] = useState('')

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

  if (loading) {
    return <main className="app muted">Loading...</main>
  }

  if (error) {
    return <main className="app error">Could not load programs: {error}</main>
  }

  const selectedProgram = programs.find((program) => program.id === selectedId)

  if (selectedId) {
    return <ProgramDetail program={selectedProgram} onBack={() => setSelectedId(null)} />
  }

  const visiblePrograms = programs.filter((program) =>
      program.name.toLowerCase().includes(search.toLowerCase())
  )

  return (
      <main className="app">
        <h1>My programs</h1>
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