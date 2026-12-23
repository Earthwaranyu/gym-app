import {useState} from "react";
import Field from "./Field.jsx";
import ExerciseFields from "./ExerciseFields.jsx";
import {createProgram} from "../api/programs.js";

const emptyExercise = { name: '', sets: '3', reps: '10', restSeconds: '60' }

function ProgramForm({ onCreated, onCancel }) {
    const [name, setName] = useState('')
    const [exercises, setExercises] = useState([emptyExercise])
    const [errors, setErrors] = useState({})
    const [message, setMessage] = useState(null)
    const [saving, setSaving] = useState(false)

    function addExercise() {
        setExercises([...exercises, emptyExercise])
    }

    function removeExercise(index) {
        setExercises(exercises.filter((exercise, i) => i !== index))
        setErrors({})
    }

    function changeExercise(index, field, value) {
        setExercises(exercises.map((exercise, i) => {
            if (i === index) {
                return { ...exercise, [field]: value }
            }
            return exercise
        }))
    }

    async function handleSubmit(event) {
        event.preventDefault()
        const program = {
            name: name,
            exercises: exercises.map((exercise) => ({
                name: exercise.name,
                sets: Number(exercise.sets),
                reps: Number(exercise.reps),
                restSeconds: Number(exercise.restSeconds),
            })),
        }

        setSaving(true)
        try {
            const savedProgram = await createProgram(program)
            onCreated(savedProgram)
        } catch (err) {
            setMessage(err.message)
            setErrors(err.errors ?? {})
        } finally {
            setSaving(false)
        }

    }

    return (
        <main className="app">
            <h1>New program</h1>
            <form className="form" onSubmit={handleSubmit}>
                <Field label="Program name" type="text" value={name} error={errors.name} onChange={setName} />
                {exercises.map((exercise, index) => (
                    <ExerciseFields
                    key={index}
                    exercise={exercise}
                    index={index}
                    errors={errors}
                    onChange={changeExercise}
                    onRemove={removeExercise}
                />
                ))}
                <button type="button" className="plain" onClick={addExercise}>Add exercise</button>
                {message && <p className="error">{message}</p> }
                <div className="buttons">
                    <button type="submit" className="back" disabled={saving}>Save program</button>
                    <button type="button" className="plain" onClick={onCancel}>Cancel</button>
                </div>
            </form>
        </main>
    )
}

export default ProgramForm