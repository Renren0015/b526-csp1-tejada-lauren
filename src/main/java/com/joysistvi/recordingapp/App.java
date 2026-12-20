package com.joysistvi.recordingapp;

import com.joysistvi.recordingapp.cliview.AlbumView;
import com.joysistvi.recordingapp.cliview.ArtistView;
import com.joysistvi.recordingapp.cliview.SongView;
import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import com.joysistvi.recordingapp.repository.AlbumRepositoryImpl;
import com.joysistvi.recordingapp.repository.ArtistRepository;
import com.joysistvi.recordingapp.repository.ArtistRepositoryImpl;
import com.joysistvi.recordingapp.repository.SongRepository;
import com.joysistvi.recordingapp.repository.SongRepositoryImpl;
import com.joysistvi.recordingapp.service.AlbumService;
import com.joysistvi.recordingapp.service.AlbumServiceImpl;
import com.joysistvi.recordingapp.service.ArtistService;
import com.joysistvi.recordingapp.service.ArtistServiceImpl;
import com.joysistvi.recordingapp.service.SongService;
import com.joysistvi.recordingapp.service.SongServiceImpl;

import java.util.Scanner;

// Starting point: creates the dependencies and navigates between views
public class App {

    private final Scanner scanner;
    private final ArtistView artistView;
    private final AlbumView albumView;
    private final SongView songView;

    public App(Scanner scanner, ArtistView artistView, AlbumView albumView, SongView songView) {
        this.scanner = scanner;
        this.artistView = artistView;
        this.albumView = albumView;
        this.songView = songView;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DbConnection db = new DbConnection();

        // 1. Wire Artist (Repository -> Service -> View)
        ArtistRepository artistRepository = new ArtistRepositoryImpl(db);
        ArtistService artistService = new ArtistServiceImpl(artistRepository);
        ArtistView artistView = new ArtistView(artistService, scanner);

        // 2. Wire Album (Repository -> Service -> View)
        AlbumRepository albumRepository = new AlbumRepositoryImpl(db);
        AlbumService albumService = new AlbumServiceImpl(albumRepository, artistRepository);
        AlbumView albumView = new AlbumView(albumService, scanner);

        // 3. Wire Song (Repository -> Service -> View)
        SongRepository songRepository = new SongRepositoryImpl(db);
        SongService songService = new SongServiceImpl(songRepository, albumRepository);
        SongView songView = new SongView(songService, scanner);

        App app = new App(scanner, artistView, albumView, songView);
        app.run();

        scanner.close();
    }

    public void run() {
        while (true) {
            System.out.println("\n=== RECORDING STUDIO APP ===");
            System.out.println("1. Artist Management");
            System.out.println("2. Album Management");
            System.out.println("3. Song Management");
            System.out.println("0. Exit");

            int choice = promptForInt("Choose an option: ");

            switch (choice) {
                case 1 -> artistView.handleMenu();
                case 2 -> albumView.handleMenu();
                case 3 -> songView.handleMenu();
                case 0 -> {
                    System.out.println("\nExiting Recording Studio App. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private int promptForInt(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

/*
===============================================================================
                             Build & Wiring Order (Bottom-Up)
===============================================================================

    DbConnection -> Repository -> Service -> CLI View -> App

===============================================================================
                    DATA FLOW (Top-Down)
===============================================================================

    App -> CLI View -> Service -> Repository -> Database
 */
