package com.zadanie.__1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "Kuba") String name) {
        // Pobieramy aktualną datę i godzinę z systemu
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDate = now.format(formatter);

        // Numer stanowiska z Twojego promptu
        String stanowisko = "133ST106";

        // Składamy wszystko w jeden czytelny tekst (używamy HTML <br>, żeby w przeglądarce były nowe linie)
        return String.format(
                "<html><body>" +
                        "<h1>Zadanie zaliczeniowe</h1>" +
                        "<b>Imię i Nazwisko:</b> %s Kondraszuk<br>" +
                        "<b>Numer indeksu:</b> 75205<br>" +
                        "<b>Data i godzina:</b> %s<br>" +
                        "<b>Stanowisko komputerowe:</b> %s<br>" +
                        "<br><p><i>Status: Aplikacja działa poprawnie!</i></p>" +
                        "</body></html>",
                name, formattedDate, stanowisko
        );
    }

    @GetMapping("/")
    public String index() {
        return "Serwer Spring Boot pracuje. Przejdź do /hello aby zobaczyć dane.";
    }
}