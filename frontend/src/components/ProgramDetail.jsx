import {formatTime} from "../utils/formatTime.js";

function ProgramDetail({ program, onBack, onDuplicate, onDelete }) {
    return (
        <main className="app">
            <button className="back" onClick={onBack}>Back</button>
            <h1>{program.name}</h1>
            <p className="muted">
                {program.totalSets} sets, {formatTime(program.totalRestSeconds)} total rest
            </p>
            <ul className="exercises">
                {program.exercises.map((exercise) => (
                    <li key={exercise.id}>
                        <strong>{exercise.name}</strong>
                        <span className="muted">
                            {exercise.sets} x {exercise.reps}, rest {formatTime(exercise.restSeconds)}
                        </span>
                    </li>
                ))}
            </ul>
            <div className="buttons">
                <button className="plain" onClick={onDuplicate}>Duplicate</button>
                <button className="plain" onClick={onDelete}>Delete program</button>
            </div>

        </main>
    )
}

export default ProgramDetail