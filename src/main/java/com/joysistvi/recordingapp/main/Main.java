package com.joysistvi.recordingapp.main;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        Main.viewAllAlbums();
        Main.viewAllSongs();
        Main.viewAllArchivedAlbums();
        Main.viewAllArchivedSongs();

        // Test one operation at a time, then comment it again.
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);
    }

    // JDBC connection
    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // [SECTION] ARTISTS CRUD - reference methods
    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        // Try-with-resources automatically closes the JDBC objects
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String name = res.getString("name");
                System.out.printf("%-4d %-20s%n", id, name);
            }

            if (!hasRows) {
                System.out.println("No active artists found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Artists Error: " + e.getMessage());
        }
    }

    static void viewAllArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String name = res.getString("name");
                System.out.printf("%-4d %-20s%n", id, name);
            }

            if (!hasRows) {
                System.out.println("No archived artists found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Artists Error: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    static void updateArtist(int artistId, String newArtistName) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, newArtistName);
            prep.setInt(2, artistId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist updated successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was updated. Check the artist ID.");
            }
        } catch (SQLException e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    // Hard delete / permanent delete
    static void deleteArtist(int artistId) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist deleted permanently.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was deleted. Check the artist ID.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }

    // Soft delete / archive
    static void archiveArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist archived successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was archived. Check the artist ID.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int artistId) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, artistId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist restored successfully.");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was restored. Check the artist ID.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {
        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Artist Search Result -----");
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active artists found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }

    // [SECTION] ALBUMS CRUD
    public static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-25s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-4d %-25s %-10d %-20s%n", id, name, year, artistName);
            }

            if (!hasRows) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Albums Error: " + e.getMessage());
        }
    }

    public static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum " + name + " added successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    public static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was updated. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }

    // Hard delete / permanent delete
    public static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum deleted permanently.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was deleted. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error: " + e.getMessage());
        }
    }

    public static void searchAlbums(String keyword) {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Search Result -----");
                System.out.printf("%-4s %-25s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    int year = res.getInt("year");
                    String artistName = res.getString("artist_name");

                    System.out.printf("%-4d %-25s %-10d %-20s%n", id, name, year, artistName);
                }

                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    public static void viewAllArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-25s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-4d %-25s %-10d %-20s%n", id, name, year, artistName);
            }

            if (!hasRows) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }

    public static void viewArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-25s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-4d %-25s %-10d %-20s%n", id, name, year, artistName);
            }

            if (!hasRows) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }

    // Soft delete / archive
    public static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was archived. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }

    public static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was restored. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    // [SECTION] SONGS CRUD
    public static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Songs -----");
            System.out.printf("%-4s %-25s %-15s %-10s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name");
                String archivedText = isArchived == 1 ? "Yes" : "No";

                System.out.printf("%-4d %-25s %-15s %-10s %-10s %-25s%n",
                        id, title, genre, length, archivedText, albumName);
            }

            if (!hasRows) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Songs Error: " + e.getMessage());
        }
    }

    public static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong " + title + " added successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    public static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was updated. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }

    // Hard delete / permanent delete
    public static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong deleted permanently.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was deleted. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    public static void searchSongs(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Search Result -----");
                System.out.printf("%-4s %-25s %-15s %-10s %-10s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String title = res.getString("title");
                    String genre = res.getString("genre");
                    String length = res.getString("length");
                    int isArchived = res.getInt("is_archived");
                    String albumName = res.getString("album_name");
                    String archivedText = isArchived == 1 ? "Yes" : "No";

                    System.out.printf("%-4d %-25s %-15s %-10s %-10s %-25s%n",
                            id, title, genre, length, archivedText, albumName);
                }

                if (!hasRows) {
                    System.out.println("No matching active songs found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    public static void viewAllArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-4s %-25s %-15s %-10s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name");
                String archivedText = isArchived == 1 ? "Yes" : "No";

                System.out.printf("%-4d %-25s %-15s %-10s %-10s %-25s%n",
                        id, title, genre, length, archivedText, albumName);
            }

            if (!hasRows) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }

    public static void viewArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-4s %-25s %-15s %-10s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album Name");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name");
                String archivedText = isArchived == 1 ? "Yes" : "No";

                System.out.printf("%-4d %-25s %-15s %-10s %-10s %-25s%n",
                        id, title, genre, length, archivedText, albumName);
            }

            if (!hasRows) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }

    // Soft delete / archive
    public static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was archived. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }

    public static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was restored. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }
}
