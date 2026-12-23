use std::io::{self, Write};

fn main() {
    let months = [
        "Январь",
        "Февраль",
        "Март",
        "Апрель",
        "Май",
        "Июнь",
        "Июль",
        "Август",
        "Сентябрь",
        "Октябрь",
        "Ноябрь",
        "Декабрь",
    ];

    print!("Введите номер месяца (1–12): ");
    io::stdout().flush().unwrap();
    let mut line = String::new();
    io::stdin().read_line(&mut line).unwrap();
    match line.trim().parse::<usize>() {
        Ok(number @ 1..=12) => println!("{}", months[number - 1]),
        _ => println!("Ошибка: нужно целое число от 1 до 12"),
    }
}
