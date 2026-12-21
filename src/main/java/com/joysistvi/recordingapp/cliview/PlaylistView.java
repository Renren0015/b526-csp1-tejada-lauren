package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.PlaylistService;
import com.joysistvi.recordingapp.service.SongService;

import java.util.List;
import java.util.Scanner;

public class PlaylistView {
    private final PlaylistService playlistService;
    private final SongService songService;
    private final Scanner scanner;
    private int currentUserId;

    public PlaylistView(PlaylistService playlistService, SongService songService, Scanner scanner) {
        this.playlistService = playlistService;
        this.songService = songService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            clearScreen();
            System.out.println("\n=== PLAYLIST MANAGEMENT ===");
            System.out.println("1. View Active Playlists");
            System.out.println("2. Create Playlist");
            System.out.println("3. Update Playlist");
            System.out.println("4. Search Playlists");
            System.out.println("5. Archive Playlist");
            System.out.println("6. Restore Playlist");
            System.out.println("7. Permanently Delete Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1 -> {
                    displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
                    pressEnterToContinue();
                }
                case 2 -> {
                    promptCreatePlaylist();
                    pressEnterToContinue();
                }
                case 3 -> {
                    promptUpdatePlaylist();
                    pressEnterToContinue();
                }
                case 4 -> {
                    promptSearchPlaylists();
                    pressEnterToContinue();
                }
                case 5 -> {
                    promptArchivePlaylist();
                    pressEnterToContinue();
                }
                case 6 -> {
                    if (promptRestorePlaylist()) {
                        pressEnterToContinue();
                    }
                }
                case 7 -> {
                    promptDeletePlaylist();
                    pressEnterToContinue();
                }
                case 0 -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                }
            }
        }
    }

    public void handleManageSongsInPlaylist(int userId) {
        List<Playlist> userPlaylist = playlistService.getPlaylistsByUser(userId);

        if (userPlaylist.isEmpty()) {
            System.out.println("\nNo playlist found for this user. Please create a playlist!");
            pressEnterToContinue();
            return;
        }

        Playlist playlist = userPlaylist.get(0);

        while (true) {
            clearScreen();
            System.out.println("\n=== MANAGE SONGS(" + playlist.getName() + ") ===");
            System.out.println("1. Add Song to Playlist");
            System.out.println("2. Remove Song to Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choice: ");

            switch (choice) {
                case 1 -> {
                    printSongListTable("----- Available Songs -----", songService.getAllActiveSongs());
                    int songId = promptForInt("Enter song ID to add: ");
                    if (songService.getSongById(songId) == null) {
                        System.out.println("No song found with ID " + songId + ". Please check the ID and try again.");
                    } else if (playlistService.addSongToPlaylist(playlist.getId(), songId)) {
                        System.out.println("Song added to playlist.");
                    } else {
                        System.out.println("Failed to add song to playlist.");
                    }
                    printSongListTable("----- Current Songs in Playlist -----", playlistService.getSongsInPlaylist(playlist.getId()));
                    pressEnterToContinue();
                }
                case 2 -> {
                    printSongListTable("----- Current Songs in Playlist -----", playlistService.getSongsInPlaylist(playlist.getId()));
                    int songId = promptForInt("Enter song ID to remove: ");
                    if (confirm("Remove song ID " + songId + " from the playlist?")
                            && playlistService.removeSongFromPlaylist(playlist.getId(), songId)) {
                        System.out.println("Song removed from playlist.");
                        printSongListTable("----- Current Songs in Playlist -----", playlistService.getSongsInPlaylist(playlist.getId()));
                    } else {
                        System.out.println("No song was removed.");
                    }
                    pressEnterToContinue();
                }

                case 0 -> {
                    return;
                }

                default -> {
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                }
            }
        }

    }

    private void printSongListTable(String header, List<Song> songs) {
        String border = "+-------+------------------------+-----------------+----------+----------------------+";

        System.out.println("\n" + header);
        System.out.println(border);
        System.out.printf("| %-5s | %-22s | %-15s | %-8s | %-20s |%n",
                "ID", "Title", "Genre", "Length", "Album");
        System.out.println(border);

        if (songs == null || songs.isEmpty()) {
            System.out.printf("| %-82s |%n", truncate("No songs found.", 82));
            System.out.println(border);
            return;
        }

        for (Song s : songs) {
            String title = s.getTitle() != null ? s.getTitle() : "";
            String genre = s.getGenre() != null ? s.getGenre() : "";
            String album = s.getAlbumName() != null ? s.getAlbumName() : "";

            System.out.printf("| %-5d | %-22s | %-15s | %-8s | %-20s |%n",
                    s.getId(),
                    truncate(title, 22),
                    truncate(genre, 15),
                    s.getLength(),
                    truncate(album, 20));
        }

        System.out.println(border);
    }

    public void handleUserMenu(int userId) {
        currentUserId = userId;

        while (true) {
            clearScreen();
            System.out.println("\n=== MANAGE PLAYLIST ===");
            System.out.println("1. View Playlist");
            System.out.println("2. Create Playlist");
            System.out.println("3. Delete Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choice: ");

            switch (choice) {
                case 1 -> {
                    handleViewUserPlaylists(currentUserId);
                    pressEnterToContinue();
                }
                case 2 -> {
                    promptCreatePlaylist(currentUserId);
                    pressEnterToContinue();
                }
                case 3 -> {
                    promptDeleteUserPlaylist(currentUserId);
                    pressEnterToContinue();
                }
                case 0 -> { return; }
                default -> {
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                }

            }
        }
    }

    public void promptCreatePlaylist(int userId) {
        System.out.println("\n--- Create Playlist ---");
        if (!playlistService.getPlaylistsByUser(userId).isEmpty()) {
            System.out.println("You already have a playlist. Only one playlist is allowed per user.");
            return;
        }

        System.out.print("Enter playlist name: ");
        String name = scanner.nextLine();

        if (playlistService.createPlaylist(name, userId)) {
            System.out.println("Playlist created successfully.");
        } else {
            System.out.println("Failed to create playlist. If yours was archived, ask an admin to restore it.");
        }
    }

    public void handleViewUserPlaylists(int userId) {
        List<Playlist> userPlaylists = playlistService.getPlaylistsByUser(userId);
        if (userPlaylists.isEmpty()) {
            System.out.println("\nNo playlist found.");
            return;
        }

        for (Playlist playlist : userPlaylists) {
            System.out.println("\nPlaylist: " + playlist.getName());
            List<Song> songs = playlistService.getSongsInPlaylist(playlist.getId());
            printSongListTable("----- Current Songs in Playlist -----", songs);
        }
    }

    public void promptDeleteUserPlaylist(int userId) {
        System.out.println("\n--- Delete Playlist ---");
        List<Playlist> userPlaylists = playlistService.getPlaylistsByUser(userId);
        if (userPlaylists.isEmpty()) {
            System.out.println("No playlist found to delete.");
            return;
        }

        Playlist playlist = userPlaylists.get(0);
        if (!confirm("Delete playlist \"" + playlist.getName() + "\"?")) {
            return;
        }
        if (playlistService.deletePlaylist(playlist.getId())) {
            System.out.println("Playlist \"" + playlist.getName() + "\" deleted successfully.");
        } else {
            System.out.println("Failed to delete playlist.");
        }
    }

    // Additional Methods
    /*public void handleManageSongsInPlaylist(int userId) {
        List<Playlist> userPlaylists = playlistService.getPlaylistsByUser(userId);
        if (userPlaylists.isEmpty()) {
            System.out.println("\nNo playlist found for this user. Please create a playlist first.");
            pressEnterToContinue();
            return;
        }

        Playlist playlist = userPlaylists.get(0);

        while (true) {
            System.out.println("\n=== MANAGE SONGS (" + playlist.getName() + ") ===");
            System.out.println("1. Add Song to Playlist");
            System.out.println("2. Remove Song from Playlist");
            System.out.println("0. Back");

            int choice = promptForInt("Choose an option: ");
            switch (choice) {
                case 1:
                    printSongListTable("----- Available Songs -----", songService.getAllActiveSongs());
                    int addSongId = promptForInt("Enter song ID to add: ");
                    if (playlistService.addSongToPlaylist(playlist.getId(), addSongId)) {
                        System.out.println("Song added to playlist.");
                    } else {
                        System.out.println("Failed to add song to playlist.");
                    }
                    pressEnterToContinue();
                    break;
                case 2:
                    printSongListTable("----- Current Songs in Playlist -----", playlistService.getSongsInPlaylist(playlist.getId()));
                    int removeSongId = promptForInt("Enter song ID to remove: ");
                    if (playlistService.removeSongFromPlaylist(playlist.getId(), removeSongId)) {
                        System.out.println("Song removed from playlist.");
                    } else {
                        System.out.println("Failed to remove song from playlist.");
                    }
                    pressEnterToContinue();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
                    pressEnterToContinue();
                    break;
            }
        }
    }*/



    private void promptCreatePlaylist() {
        System.out.println("\n=== CREATE PLAYLIST ===");
        System.out.print("Enter playlist name: ");
        String name = scanner.nextLine();
        int userId = promptForInt("Enter owner user ID: ");

        if (playlistService.createPlaylist(name, userId)) {
            System.out.println("Playlist created successfully.");
            displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        } else {
            System.out.println("Failed to create playlist.");
        }
    }

    private void promptUpdatePlaylist() {
        System.out.println("\n=== UPDATE PLAYLIST ===");
        displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        int id = promptForInt("Enter playlist ID to update: ");
        Playlist playlist = playlistService.findById(id);

        if (playlist == null) {
            System.out.println("Active playlist with ID " + id + " not found.");
            return;
        }

        String name = promptOptionalString("Playlist Name", playlist.getName());
        int userId = promptOptionalInt("Owner User ID", playlist.getUserId());
        if (playlistService.updatePlaylist(id, name, userId)) {
            System.out.println("Playlist updated successfully.");
            displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        } else {
            System.out.println("Playlist update failed.");
        }
    }

    private void promptSearchPlaylists() {
        System.out.println("\n=== SEARCH PLAYLISTS ===");
        System.out.print("Enter playlist name keyword: ");
        String keyword = scanner.nextLine();
        displayPlaylists("----- Search Results -----", playlistService.searchPlaylists(keyword));
    }

    private void promptArchivePlaylist() {
        System.out.println("\n=== ARCHIVE PLAYLIST ===");
        displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        int id = promptForInt("Enter playlist ID to archive: ");
        if (!confirm("Archive playlist ID " + id + "?")) {
            return;
        }
        if (playlistService.archivePlaylist(id)) {
            System.out.println("Playlist archived successfully.");
            displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        } else {
            System.out.println("Playlist was not archived; check the ID.");
        }
    }

    private boolean promptRestorePlaylist() {
        System.out.println("\n=== RESTORE PLAYLIST ===");
        List<Playlist> archivedPlaylists = playlistService.getAllArchivedPlaylists();
        displayPlaylists("----- Archived Playlists -----", archivedPlaylists);
        if (archivedPlaylists.isEmpty()) {
            System.out.println("There are no archived playlists to restore.");
            return true;
        }

        int id = promptForInt("Enter playlist ID to restore: ");
        if (playlistService.restorePlaylist(id)) {
            System.out.println("Playlist restored successfully.");
            displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        } else {
            System.out.println("Playlist was not restored; check the ID.");
        }
        return true;
    }

    private void promptDeletePlaylist() {
        System.out.println("\n=== DELETE PLAYLIST ===");
        displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        int id = promptForInt("Enter playlist ID to permanently delete: ");
        if (!confirm("Permanently delete playlist ID " + id + "?")) {
            return;
        }
        if (playlistService.deletePlaylist(id)) {
            System.out.println("Playlist permanently deleted.");
            displayPlaylists("----- Active Playlists -----", playlistService.getAllActivePlaylists());
        } else {
            System.out.println("Playlist was not deleted; check the ID.");
        }
    }

    private void displayPlaylists(String header, List<Playlist> playlists) {
        String border = "+------+--------------------------------+---------+";
        System.out.println("\n" + header);
        System.out.println(border);
        System.out.printf("| %-4s | %-30s | %-7s |%n", "ID", "Playlist Name", "User ID");
        System.out.println(border);

        if (playlists == null || playlists.isEmpty()) {
            System.out.printf("| %-47s |%n", "No playlists found.");
        } else {
            for (Playlist playlist : playlists) {
                System.out.printf("| %-4d | %-30s | %-7d |%n",
                        playlist.getId(), truncate(playlist.getName(), 30), playlist.getUserId());
            }
        }
        System.out.println(border);
    }

    private String promptOptionalString(String label, String currentValue) {
        System.out.print(label + " [" + currentValue + "] (Enter to keep): ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? currentValue : input;
    }

    private int promptOptionalInt(String label, int currentValue) {
        while (true) {
            System.out.print(label + " [" + currentValue + "] (Enter to keep): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return currentValue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a valid number or press Enter to keep [" + currentValue + "].");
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

    private String truncate(String text, int maxLength) {
        if (text == null) {
            return "";
        }
        if (text.length() <= maxLength) {
            return text;
        }
        if (maxLength <= 3) {
            return text.substring(0, maxLength);
        }
        return text.substring(0, maxLength - 3) + "...";
    }

    private boolean confirm(String question) {
        System.out.print(question + " (Y/N): ");
        boolean yes = scanner.nextLine().trim().equalsIgnoreCase("Y");
        if (!yes) {
            System.out.println("Cancelled. No changes made.");
        }
        return yes;
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
