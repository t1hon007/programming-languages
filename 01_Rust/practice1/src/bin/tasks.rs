fn main() {
    // 1. Регистр буквы
    let chr: char = 'a';
    if chr.is_lowercase() {
        println!("{} — нижний регистр", chr);
    } else if chr.is_uppercase() {
        println!("{} — верхний регистр", chr);
    } else {
        println!("У символа нет регистра");
    }

    // 2. Пока последняя цифра равна нулю, убираем её из числа.
    let num: i16 = 12000;
    let mut n = num;
    let mut zeros = String::new();
    while n != 0 && n % 10 == 0 {
        zeros.push('0');
        n /= 10;
    }
    println!("Нули в конце {}: {}", num, zeros);

    // 3. Числа, кратные пяти, выводит программа multiples.rs.

    // 4. До первого нуля заполняем левую часть, затем правую.
    let arr = [1, 2, 3, 0, 4, 5];
    let mut left = Vec::new();
    let mut right = Vec::new();
    let mut after_zero = false;

    for x in arr {
        if x == 0 {
            after_zero = true;
        } else if after_zero {
            right.push(x);
        } else {
            left.push(x);
        }
    }
    println!("До нуля: {:?}", left);
    println!("После нуля: {:?}", right);

    // 5. Замена подчёркиваний
    let text = "abc_abc_abc";
    println!("{}", text.replace('_', " "));
}
