import Field from "./Field.jsx";

function ExerciseFields( { exercise, index, errors, onChange, onRemove }) {
    return (
        <div className="exercise-box">
            <Field
                label="Exercise name"
                type="text"
                value={exercise.name}
                error={errors[`exercises[${index}].name`]}
                onChange={(value) => onChange(index, 'name', value)}
            />
            <div className="three">
                <Field
                    label="Sets"
                    type="number"
                    value={exercise.sets}
                    error={errors[`exercises[${index}].sets`]}
                    onChange={(value) => onChange(index, 'sets', value)}
                />
                <Field
                    label="Reps"
                    type="number"
                    value={exercise.reps}
                    error={errors[`exercises[${index}].reps`]}
                    onChange={(value) => onChange(index, 'reps', value)}
                />
                <Field
                    label="Rest (sec)"
                    type="number"
                    value={exercise.restSeconds}
                    error={errors[`exercises[${index}].restSeconds`]}
                    onChange={(value) => onChange(index, 'restSeconds', value)}
                />
            </div>
            <button type="button" className="plain" onClick={() => onRemove(index)}>Remove exercise</button>
        </div>
    )
}

export default ExerciseFields