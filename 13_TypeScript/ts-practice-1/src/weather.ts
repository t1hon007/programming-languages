const temperatures: number[] = [12, 18, 25, 7, 21];
const first = temperatures[0];

if (first === undefined) {
    console.log("Нет данных");
} else {
    let min = first;
    let max = first;
    let sum = 0;
    let cold = 0;
    let cool = 0;
    let warm = 0;

    for (const t of temperatures) {
        if (t < 10) {
            console.log(t + " °C — холодно");
            cold++;
        } else if (t < 20) {
            console.log(t + " °C — прохладно");
            cool++;
        } else {
            console.log(t + " °C — тепло");
            warm++;
        }

        sum += t;
        if (t < min) min = t;
        if (t > max) max = t;
    }

    const average = sum / temperatures.length;
    console.log(`Средняя: ${average.toFixed(1)} °C; минимум: ${min} °C; максимум: ${max} °C`);
    console.log(`Холодно: ${cold}, прохладно: ${cool}, тепло: ${warm}`);
}
