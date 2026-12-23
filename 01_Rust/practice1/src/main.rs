use std::io;

fn read_line() -> String {
    let mut line = String::new();
    io::stdin().read_line(&mut line).unwrap();
    line.trim().to_string()
}

fn main() {
    println!("Введите первое число:");
    let first = read_line().replace(',', ".");
    println!("Введите знак (+, -, *, /):");
    let op = read_line();
    println!("Введите второе число:");
    let second = read_line().replace(',', ".");

    let first_number = first.parse::<f64>();
    let second_number = second.parse::<f64>();
    if first_number.is_err() || second_number.is_err() {
        println!("Ошибка ввода числа");
        return;
    }
    let a = first_number.unwrap();
    let b = second_number.unwrap();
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
