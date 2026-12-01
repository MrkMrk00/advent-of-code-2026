<?php

$testInput = <<<EOF
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
EOF;

function solve(string $input, callable $sortFunc): int {
    $occurences = [];

    foreach (explode("\n", $input) as $line) {
        if ($line === '') {
            continue;
        }

        if (!array_key_exists((int)$line, $occurences)) {
            $occurences[(int)$line] = 1;
        } else {
            $occurences[(int)$line] += 1;
        }
    }

    $sortFunc($occurences);

    return array_reduce(array_keys(array_slice($occurences, 0, 3, true)), fn ($a, $b) => $a * $b, 1);
}

$input = file_get_contents('./inputs/01.txt');

echo 'Solution 1:'.PHP_EOL;
echo ((string) solve($testInput, arsort(...))).PHP_EOL;
echo ((string) solve($input, arsort(...))).PHP_EOL;

echo PHP_EOL;

echo 'Solution 2:'.PHP_EOL;
echo ((string) solve($testInput, asort(...))).PHP_EOL;
echo ((string) solve($input, asort(...))).PHP_EOL;

