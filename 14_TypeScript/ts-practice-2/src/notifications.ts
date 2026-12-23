export interface User {
    id: number;
    name: string;
    email?: string;
}

type EmailNotification = { kind: "email"; recipient: User; subject: string };
type SmsNotification = { kind: "sms"; phone: string; text: string };
type SystemNotification = { kind: "system"; code: number; details: string };

export type Notification = EmailNotification | SmsNotification | SystemNotification;

// Сначала проверяем тип значения и только затем обращаемся к полям объекта.
export function parseRecipient(value: unknown): string {
    if (typeof value === "string" && value.trim() !== "") {
        return value.trim();
    }
    if (typeof value !== "object" || value === null ||
        !("id" in value) || typeof value.id !== "number" || !Number.isInteger(value.id) ||
        !("name" in value) || typeof value.name !== "string" || !value.name.trim()) {
        throw new TypeError("Некорректный получатель");
    }

    if ("email" in value && value.email !== undefined) {
        if (typeof value.email !== "string" || !value.email.trim()) {
            throw new TypeError("Некорректный адрес");
        }
        return `${value.name.trim()} <${value.email.trim()}>`;
    }
    return value.name.trim();
}

function assertNever(value: never): never {
    throw new Error(`Необработанное уведомление: ${JSON.stringify(value)}`);
}

export function formatNotification(notification: Notification): string {
    // Поле kind однозначно определяет доступные поля в каждой ветке.
    switch (notification.kind) {
        case "email":
            return `Email → ${parseRecipient(notification.recipient)}: ${notification.subject}`;
        case "sms":
            return `SMS → ${notification.phone}: ${notification.text}`;
        case "system":
            return `Система [${notification.code}]: ${notification.details}`;
        default:
            return assertNever(notification);
    }
}

export function send(notification: Notification): void {
    console.log(formatNotification(notification));
}

const notifications: Notification[] = [
    { kind: "email", recipient: { id: 1, name: "Анна", email: "anna@example.org" }, subject: "План занятий" },
    { kind: "sms", phone: "+7 000 000-00-00", text: "Начало занятия в 10:00" },
    { kind: "system", code: 200, details: "Расписание обновлено" },
    { kind: "email", recipient: { id: 2, name: "Иван" }, subject: "Материалы к практике" }
];

for (const notification of notifications) {
    send(notification);
}
