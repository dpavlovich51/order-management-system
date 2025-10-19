#!/bin/bash
count=3
echo "Kafka data folders creating... for $count nodes"

for i in $(seq 1 $count); do
  dir="data/kafka${i}/data"

  mkdir -p "$dir"
  sudo chmod -R 777 "$dir"
  sudo chown -R 1000:1000 "$dir"
done

echo "Folders are created"
