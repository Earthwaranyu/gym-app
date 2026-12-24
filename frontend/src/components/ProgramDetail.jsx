import {formatTime} from "../utils/formatTime.js";
import {useState} from "react";
import RestTimer from "./RestTimer.jsx";

function ProgramDetail({ program, onBack, onDuplicate, onDelete }) {
    const [resting, setResting] = useState(null)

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
                        <button className="plain" onClick={() => setResting(exercise)}>Rest</button>

                    </li>
                ))}
            </ul>
            <div className="buttons">
                <button className="plain" onClick={onDuplicate}>Duplicate</button>
                <button className="plain" onClick={onDelete}>Delete program</button>
            </div>
            {resting && (
                <RestTimer
                    key={resting.id}
                    name={resting.name}
                    seconds={resting.restSeconds}
                    onClose={() => setResting(null)}
                />
            )}

        </main>
    )
}

export default ProgramDetail