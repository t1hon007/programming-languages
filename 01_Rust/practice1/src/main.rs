use std::io::{self, Write};

fn read(prompt: &str) -> String {
    print!("{prompt}");
    io::stdout().flush().unwrap();
    let mut line = String::new();
    io::stdin().read_line(&mut line).unwrap();
    line.trim().to_string()
}

fn main() {
    let a = read("Первое число: ").replace(',', ".").parse::<f64>();
    let op = read("Операция (+, -, *, /): ");
    let b = read("Второе число: ").replace(',', ".").parse::<f64>();
    let (Ok(a), Ok(b)) = (a, b) else {
        println!("Ошибка ввода числа");
        return;
    };
    if !a.is_finite() || !b.is_finite() {
        println!("Нужны конечные числа");
        return;
    }
    match op.as_str() {
        "+" => println!("{a} + {b} = {}", a + b),
        "-" => println!("{a} - {b} = {}", a - b),
        "*" => println!("{a} * {b} = {}", a * b),
        "/" if b == 0.0 => println!("Делить на ноль нельзя"),
        "/" => println!("{a} / {b} = {}", a / b),
        _ => println!("Неизвестная операция"),
    }
}
