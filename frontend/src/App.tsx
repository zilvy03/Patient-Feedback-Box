import { useEffect, useState } from 'react';
import type { ChangeEvent, FormEvent } from 'react';
import { addFeedback, getFeedback } from './api';
import type { Feedback, FeedbackForm } from './types';

export default function App() {
    const [items, setItems] = useState<Feedback[]>([]);
    const [form, setForm] = useState<FeedbackForm>({ name: '', message: '' });
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        getFeedback()
            .then(setItems)
            .catch(() => setError('Could not load feedback. Is the backend running?'));
    }, []);

    const handleChange = (e: ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
        const { name, value } = e.target;
        setForm((prev) => ({ ...prev, [name]: value }));
    };

    const handleSubmit = async (e: FormEvent<HTMLFormElement>) => {
        e.preventDefault();
        if (form.name.trim() === '' || form.message.trim() === '') {
            setError('Please enter your name and a message.');
            return;
        }
        try {
            const saved = await addFeedback({
                name: form.name.trim(),
                message: form.message.trim(),
            });
            setItems((prev) => [saved, ...prev]);
            setForm({ name: '', message: '' });
            setError(null);
        } catch {
            setError('Could not save your feedback. Please try again.');
        }
    };

    return (
        <main className="page">
            <h1>Patient Feedback Box</h1>
            <p className="muted">Tell us about your visit to Kelaniya Care Hospital.</p>
            <form className="card" onSubmit={handleSubmit}>
                <label htmlFor="name">Your name</label>
                <input id="name" name="name" value={form.name} onChange={handleChange} />
                <label htmlFor="message">Your feedback</label>
                <textarea id="message" name="message" rows={3} value={form.message} onChange={handleChange} />
                {error && <p id="error" className="error">{error}</p>}
                <button id="submit" type="submit">Submit feedback</button>
            </form>
            <h2>Recent feedback</h2>
            <ul id="feedback-list" className="list">
                {items.map((f) => (
                    <li key={f.id} className="card feedback-item">
                        <strong>{f.name}</strong>
                        <span>{f.message}</span>
                    </li>
                ))}
            </ul>
            {items.length === 0 && <p className="muted">No feedback yet. Be the first.</p>}
        </main>
    );
}
