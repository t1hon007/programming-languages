fn draw_matrix(rows: i32, columns: i32, symbol: char) {
    for _ in 0..rows {
        for _ in 0..columns {
            print!("{} ", symbol);
        }
        println!();
    }
}

fn main() {
    draw_matrix(3, 2, '*');
    draw_matrix(5, 5, '#');
}
