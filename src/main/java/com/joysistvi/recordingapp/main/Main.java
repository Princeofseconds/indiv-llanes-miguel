package com.joysistvi.recordingapp.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/recording_studio_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

        // Try these one at a time with IDs and values that exist in your database.
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // createAlbum("Sample Album", 2026, 1);
        // updateAlbum(1, "Updated Album", 2026, 1);
        // deleteAlbum(1);
        // archiveAlbum(1);
        // restoreAlbum(1);
        // createSong("Sample Song", "Pop", "3:45", 1);
        // updateSong(1, "Updated Song", "Pop", "3:50", 1);
        // deleteSong(1);
        // archiveSong(1);
        // restoreSong(1);
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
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

    // ALBUMS

    static void viewAllAlbums() {
        String sql = "SELECT albums.id AS album_id, albums.name AS album_name, "
                + "albums.year, artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 0 ORDER BY albums.id";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Active Albums -----");
            System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-8d %-25s%n",
                        result.getInt("album_id"), result.getString("album_name"),
                        result.getInt("year"), result.getString("artist_name"));
            }
            if (!found) System.out.println("No active albums found.");
        } catch (SQLException e) {
            System.out.println("Could not read albums: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String sql = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, year);
            statement.setInt(3, artistId);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album added successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album was added.");
            }
        } catch (SQLException e) {
            System.out.println("Could not create album: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String sql = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, year);
            statement.setInt(3, artistId);
            statement.setInt(4, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album was updated. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not update album: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String sql = "DELETE FROM albums WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album deleted permanently.");
                viewAllAlbums();
            } else {
                System.out.println("No album was deleted. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not delete album. It may still be referenced by songs: " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String sql = "SELECT albums.id AS album_id, albums.name AS album_name, "
                + "albums.year, artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.name LIKE ? AND albums.is_archived = 0 ORDER BY albums.id";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + keyword + "%");
            try (ResultSet result = statement.executeQuery()) {
                System.out.println("\n----- Album Search Results -----");
                System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.printf("%-5d %-30s %-8d %-25s%n",
                            result.getInt("album_id"), result.getString("album_name"),
                            result.getInt("year"), result.getString("artist_name"));
                }
                if (!found) System.out.println("No matching active albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not search albums: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String sql = "SELECT albums.id AS album_id, albums.name AS album_name, "
                + "albums.year, artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 1 ORDER BY albums.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-5s %-30s %-8s %-25s%n", "ID", "Album", "Year", "Artist");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-8d %-25s%n",
                        result.getInt("album_id"), result.getString("album_name"),
                        result.getInt("year"), result.getString("artist_name"));
            }
            if (!found) System.out.println("No archived albums found.");
        } catch (SQLException e) {
            System.out.println("Could not read archived albums: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 1 WHERE id = ? AND is_archived = 0";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No active album was archived. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not archive album: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String sql = "UPDATE albums SET is_archived = 0 WHERE id = ? AND is_archived = 1";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Album restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No archived album was restored. Check the album ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not restore album: " + e.getMessage());
        }
    }

    // SONGS

    static void viewAllSongs() {
        String sql = "SELECT songs.id AS song_id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 0 ORDER BY songs.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Active Songs -----");
            System.out.printf("%-5s %-30s %-18s %-12s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");
            boolean found = false;
            while (result.next()) {
                found = true;
                String archivedText = result.getInt("is_archived") == 1 ? "Yes" : "No";
                System.out.printf("%-5d %-30s %-18s %-12s %-10s %-25s%n",
                        result.getInt("song_id"), result.getString("title"),
                        result.getString("genre"), result.getString("length"),
                        archivedText, result.getString("album_name"));
            }
            if (!found) System.out.println("No active songs found.");
        } catch (SQLException e) {
            System.out.println("Could not read songs: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String sql = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, genre);
            statement.setString(3, length);
            statement.setInt(4, albumId);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song added successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song was added.");
            }
        } catch (SQLException e) {
            System.out.println("Could not create song: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String sql = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, genre);
            statement.setString(3, length);
            statement.setInt(4, albumId);
            statement.setInt(5, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song was updated. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not update song: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String sql = "DELETE FROM songs WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song deleted permanently.");
                viewAllSongs();
            } else {
                System.out.println("No song was deleted. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not delete song: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String sql = "SELECT songs.id AS song_id, songs.title, songs.genre, songs.length, "
                + "albums.name AS album_name FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.title LIKE ? AND songs.is_archived = 0 ORDER BY songs.id";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + keyword + "%");
            try (ResultSet result = statement.executeQuery()) {
                System.out.println("\n----- Song Search Results -----");
                System.out.printf("%-5s %-30s %-18s %-12s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Album");
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.printf("%-5d %-30s %-18s %-12s %-25s%n",
                            result.getInt("song_id"), result.getString("title"),
                            result.getString("genre"), result.getString("length"),
                            result.getString("album_name"));
                }
                if (!found) System.out.println("No matching active songs found.");
            }
        } catch (SQLException e) {
            System.out.println("Could not search songs: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String sql = "SELECT songs.id AS song_id, songs.title, songs.genre, songs.length, "
                + "albums.name AS album_name FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 1 ORDER BY songs.id";
        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-5s %-30s %-18s %-12s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Album");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-30s %-18s %-12s %-25s%n",
                        result.getInt("song_id"), result.getString("title"),
                        result.getString("genre"), result.getString("length"),
                        result.getString("album_name"));
            }
            if (!found) System.out.println("No archived songs found.");
        } catch (SQLException e) {
            System.out.println("Could not read archived songs: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String sql = "UPDATE songs SET is_archived = 1 WHERE id = ? AND is_archived = 0";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("No active song was archived. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not archive song: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String sql = "UPDATE songs SET is_archived = 0 WHERE id = ? AND is_archived = 1";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Song restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("No archived song was restored. Check the song ID.");
            }
        } catch (SQLException e) {
            System.out.println("Could not restore song: " + e.getMessage());
        }
    }
}