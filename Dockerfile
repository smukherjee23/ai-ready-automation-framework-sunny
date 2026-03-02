FROM maven:3.9.8-eclipse-temurin-17

RUN apt-get update && apt-get install -y wget gnupg \
  && wget -q -O - https://dl.google.com/linux/linux_signing_key.pub | gpg --dearmor > /usr/share/keyrings/google.gpg \
  && echo "deb [arch=amd64 signed-by=/usr/share/keyrings/google.gpg] http://dl.google.com/linux/chrome/deb/ stable main" > /etc/apt/sources.list.d/google.list \
  && apt-get update && apt-get install -y google-chrome-stable \
  && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY . /app

CMD ["mvn", "-q", "clean", "test", "-Denv=local", "-Dbrowser=chrome", "-Dheadless=true", "-DretryCount=0"]
