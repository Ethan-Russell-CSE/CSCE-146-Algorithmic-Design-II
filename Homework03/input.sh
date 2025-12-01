#!/usr/bin/env bash
set -euo pipefail

# Files and commands
FIFO="input.fifo"
INPUT_FILE="input.txt"
OUTPUT_FILE="output.txt"
TRACE_LOG="trace.log"

# Clean up on exit
cleanup() {
    echo "[*] Cleaning up..." >&2
    rm -f "$FIFO" "$TRACE_LOG"
    pkill -P $$ || true
}
trap cleanup EXIT

# Create named pipe
rm -f "$FIFO"
mkfifo "$FIFO"

# Ensure input file exists
echo "Hello from line 1" > "$INPUT_FILE"
echo "Another line" >> "$INPUT_FILE"

# Start the target program (cat) under strace
strace -s 0 -e trace=read -o "$TRACE_LOG" cat < "$FIFO" > "$OUTPUT_FILE" &
STRACE_PID=$!

# Let strace spin up and cat block on read
sleep 0.2

# Start the feeder: wait for read(0,...) to appear in strace log, then send a line
(
    tail -n0 -F "$TRACE_LOG" | \
    while read -r line; do
        if [[ $line == read\(0,* ]]; then
            if IFS= read -r next <&3; then
                echo ">>> Feeding line: $next"
                printf '%s\n' "$next" > "$FIFO"
            else
                echo "[*] No more lines. Closing FIFO."
                exec 3<&-
                break
            fi
        fi
    done
) 3<"$INPUT_FILE" &

# Wait for cat (and strace) to finish
wait "$STRACE_PID"

# Show output
echo "=== Output from cat ==="
cat "$OUTPUT_FILE"

