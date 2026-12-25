import type { Feedback, FeedbackForm } from './types';

const BASE_URL = '/api/feedback';

export async function getFeedback(): Promise<Feedback[]> {
    const response = await fetch(BASE_URL);
    if (!response.ok) throw new Error('Failed to load feedback');
    return response.json();
}

export async function addFeedback(data: FeedbackForm): Promise<Feedback> {
    const response = await fetch(BASE_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data),
    });
    if (!response.ok) throw new Error('Failed to save feedback');
    return response.json();
}
