const temperatures: number[] = [12, 18, 25, 7, 21];

export function report(values: readonly number[]): void {
    if (values.length === 0) {
        console.log("Нет данных");
        return;
    }

    let sum = 0;
    let min = Infinity;
    let max = -Infinity;
    let cold = 0;
    let cool = 0;
    let warm = 0;

    for (const value of values) {
        let category: string;
        if (value < 10) {
            category = "холодно";
            cold++;
        } else if (value < 20) {
            category = "прохладно";
            cool++;
        } else {
            category = "тепло";
            warm++;
        }
        console.log(`${value} °C — ${category}`);
        sum += value;
        min = Math.min(min, value);
        max = Math.max(max, value);
    }

    const average = sum / values.length;
    console.log(`Средняя: ${average.toFixed(1)} °C; минимум: ${min} °C; максимум: ${max} °C`);
    console.log(`Холодно: ${cold}, прохладно: ${cool}, тепло: ${warm}`);
}

report(temperatures);
