use std::io;

fn main() {
    let arr = [3, 5, 11, 15, -20, 0, 22, 35];
    println!("Массив: {:?}", arr);
    print!("Кратны 5: ");
    for x in arr {
        if x % 5 == 0 {
            print!("{} ", x);
        }
    }

    println!();
    println!("Нажмите Enter для выхода");
    let mut line = String::new();
    io::stdin().read_line(&mut line).unwrap();
}
