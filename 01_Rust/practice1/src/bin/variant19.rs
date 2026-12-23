use std::io;

fn main() {
    println!("Введите номер месяца от 1 до 12:");
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();

    // Если введён текст, получим 0 и перейдём в последнюю ветку.
    let number: i32 = input.trim().parse().unwrap_or(0);

    match number {
        1 => println!("Январь"),
        2 => println!("Февраль"),
        3 => println!("Март"),
        4 => println!("Апрель"),
        5 => println!("Май"),
        6 => println!("Июнь"),
        7 => println!("Июль"),
        8 => println!("Август"),
        9 => println!("Сентябрь"),
        10 => println!("Октябрь"),
        11 => println!("Ноябрь"),
        12 => println!("Декабрь"),
        _ => println!("Ошибка: нужно целое число от 1 до 12"),
    }
}
