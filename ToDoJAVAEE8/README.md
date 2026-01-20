# Build
mvn clean package && docker build -t com.example/ToDoJAVAEE8 .

# RUN

docker rm -f ToDoJAVAEE8 || true && docker run -d -p 8080:8080 -p 4848:4848 --name ToDoJAVAEE8 com.example/ToDoJAVAEE8 