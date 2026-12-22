function ProgramCard({ program, onSelect }) {
    return (
        <button className="card" onClick={() => onSelect(program.id)}>
            <h2>{program.name}</h2>
            <span className="muted">{program.totalSets} sets</span>
        </button>
    )
}

export default ProgramCard