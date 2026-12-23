interface User {
    id: number;
    name: string;
    email?: string;
}

type EmailNotification = {
    kind: "email";
    recipient: User;
    subject: string;
};

type SmsNotification = {
    kind: "sms";
    phone: string;
    text: string;
};

type SystemNotification = {
    kind: "system";
    code: number;
    details: string;
};

type Notification = EmailNotification | SmsNotification | SystemNotification;

// Проверяем строку перед тем, как использовать её в сообщении.
export function parseRecipient(value: unknown): string {
    if (typeof value !== "string" || value.trim() === "") {
        throw new TypeError("Не указан получатель");
    }
    return value.trim();
}

function assertNever(value: never): never {
    throw new Error("Неизвестный вид уведомления");
}

function formatNotification(notification: Notification): string {
    // По kind компилятор понимает, какие поля есть у уведомления.
    switch (notification.kind) {
        case "email":
            const user = notification.recipient;
            let name = parseRecipient(user.name);
            if (user.email) {
                name += " <" + user.email + ">";
            }
            return "Email → " + name + ": " + notification.subject;
        case "sms":
            return "SMS → " + notification.phone + ": " + notification.text;
        case "system":
            return "Система [" + notification.code + "]: " + notification.details;
        default:
            return assertNever(notification);
    }
}

function send(notification: Notification): void {
    console.log(formatNotification(notification));
}

const anna: User = { id: 1, name: "Анна", email: "anna@example.org" };
const ivan: User = { id: 2, name: "Иван" };

const notifications: Notification[] = [
    { kind: "email", recipient: anna, subject: "План занятий" },
    { kind: "sms", phone: "+7 000 000-00-00", text: "Начало занятия в 10:00" },
    { kind: "system", code: 200, details: "Расписание обновлено" },
    { kind: "email", recipient: ivan, subject: "Материалы к практике" }
];

for (const item of notifications) {
    send(item);
}
