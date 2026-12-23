use std::io;

fn read_line() -> String {
    let mut line = String::new();
    io::stdin().read_line(&mut line).unwrap();
    line.trim().to_string()
}

fn read_number() -> f64 {
    let line = read_line().replace(',', ".");
    // Если введён текст, получим специальное значение «не число».
    line.parse().unwrap_or(f64::NAN)
}

fn main() {
    println!("Введите первое число:");
    let a = read_number();
    println!("Введите знак (+, -, *, /):");
    let op = read_line();
    println!("Введите второе число:");
    let b = read_number();

    if !a.is_finite() || !b.is_finite() {
        println!("Ошибка ввода числа");
        return;
    }

    match op.as_str() {
        "+" => println!("Ответ: {}", a + b),
        "-" => println!("Ответ: {}", a - b),
        "*" => println!("Ответ: {}", a * b),
        "/" => {
            if b == 0.0 {
                println!("Делить на ноль нельзя");
            } else {
                println!("Ответ: {}", a / b);
            }
        }
        _ => println!("Неизвестная операция"),
    }
}
