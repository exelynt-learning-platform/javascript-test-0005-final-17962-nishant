function printNumberTriangle(n) {
    let num = 1;
    for (let i = 1; i <= n; i++) {
        let line = "";
        for (let j = 1; j <= i; j++) {
            line += num + " ";
            num++;
        }
        console.log(line.trimEnd());
    }
}

printNumberTriangle(5);
