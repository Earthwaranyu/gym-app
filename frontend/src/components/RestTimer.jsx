import {useState, useEffect} from "react";
import {formatTime} from "../utils/formatTime.js";

function RestTimer({ name, seconds, onClose }) {
    const [left, setLeft] = useState(seconds)
    const [paused, setPaused] = useState(false)

    useEffect(() => {
        if (paused || left === 0) {
            return
        }
        const timeoutId = setTimeout(() => setLeft(left - 1), 1000)
        return () => clearTimeout(timeoutId)
    }, [left, paused])

    return (
        <section className="timer">
            <span>{left === 0 ? 'Rest is over. Next set!' : `Rest after ${name}`}</span>
            <strong className="time">{formatTime(left)}</strong>
            <div className="buttons">
                <button className="back" onClick={() => setPaused(!paused)}>{paused ? 'Resume' : 'Paused'}</button>
                <button className="plain" onClick={() => setLeft(left + 15)}>+15 s</button>
                <button className="plain" onClick={onClose}>Close</button>
            </div>
        </section>
    )
}

export default RestTimer