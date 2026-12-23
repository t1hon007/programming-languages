// None означает, что аргумент пропущен.
fn draw_matrix(n: Option<usize>, m: Option<usize>, sym: Option<char>) {
    let rows = n.unwrap_or(10);
    let columns = m.unwrap_or(10);
    let symbol = sym.unwrap_or('*');
    for _ in 0..rows {
        for _ in 0..columns {
            print!("{symbol} ");
        }
        println!();
    }
}

fn main() {
    draw_matrix(Some(3), Some(2), None);
    draw_matrix(Some(5), Some(5), Some('#'));
}
