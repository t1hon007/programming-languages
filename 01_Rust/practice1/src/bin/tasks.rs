fn main() {
    let chr: char = 'a';
    if chr.is_lowercase() {
        println!("{chr} — нижний регистр");
    } else if chr.is_uppercase() {
        println!("{chr} — верхний регистр");
    } else {
        println!("У символа {chr} нет регистра");
    }

    let num: i16 = 12000;
    let text = num.to_string();
    let prefix = text.trim_end_matches('0');
    println!("Нули в конце {num}: {}", &text[prefix.len()..]);

    // Задание 5.3 вынесено в отдельную программу multiples.exe.
    let arr = [1, 2, 3, 0, 4, 5];
    if let Some(i) = arr.iter().position(|&x| x == 0) {
        let left = arr[..i].to_vec();
        let right = arr[i + 1..].to_vec();
        println!("До нуля: {left:?}");
        println!("После нуля: {right:?}");
    }

    let line = "abc_abc_abc";
    println!("{}", line.replace('_', " "));
}
