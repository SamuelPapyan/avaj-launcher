
FROM eclipse-temurin:21-jdk

RUN apt-get update && \
    apt-get install -y make && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Keep the container running for interactive access
CMD ["bash"]
