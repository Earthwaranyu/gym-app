function Field({ label, type, value, error, onChange }) {
    return (
        <label className="field">
            {label}
            <input type={type} value={value} onChange={ (event) => onChange(event.target.value)} />
            {error && <span className="error">{error}</span>}
        </label>
    )
}

export default Field