export interface Feedback {
    id: string;
    name: string;
    message: string;
    createdAt: string;
}

export interface FeedbackForm {
    name: string;
    message: string;
}
