package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Album;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlbumRepositoryImpl implements AlbumRepository {
    private final DbConnection dbConnection;

    public AlbumRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Album> findAllActive() {
        List<Album> albums = new ArrayList<>();
        String query = "SELECT a.id, a.name, a.year, a.artist_id, a.is_archived, ar.name AS artist_name " +
                "FROM albums a " +
                "JOIN artists ar ON a.artist_id = ar.id " +
                "WHERE a.is_archived = 0 " +
                "ORDER BY a.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query);
             ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                albums.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (findAllActive): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public List<Album> findAllArchived() {
        List<Album> albums = new ArrayList<>();
        String query = "SELECT a.id, a.name, a.year, a.artist_id, a.is_archived, ar.name AS artist_name " +
                "FROM albums a " +
                "JOIN artists ar ON a.artist_id = ar.id " +
                "WHERE a.is_archived = 1 " +
                "ORDER BY a.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query);
             ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                albums.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (findAllArchived): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public boolean save(Album album) {
        // SELECT ... FROM artists inserts a row only when the artist exists
        String query = "INSERT INTO albums (name, year, artist_id) " +
                "SELECT ?, ?, id FROM artists WHERE id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, album.getName());
            prep.setInt(2, album.getYear());
            prep.setInt(3, album.getArtistId());
            boolean saved = prep.executeUpdate() > 0;
            if (!saved) {
                System.out.println("Repository Error (save): Artist ID " + album.getArtistId() + " does not exist.");
            }
            return saved;
        } catch (SQLException e) {
            System.out.println("Repository Error (save): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Album album) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? " +
                "WHERE id = ? AND EXISTS (SELECT 1 FROM artists WHERE id = ?)";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, album.getName());
            prep.setInt(2, album.getYear());
            prep.setInt(3, album.getArtistId());
            prep.setInt(4, album.getId());
            prep.setInt(5, album.getArtistId());
            boolean updated = prep.executeUpdate() > 0;
            if (!updated) {
                System.out.println("Repository Error (update): Album ID " + album.getId()
                        + " or Artist ID " + album.getArtistId() + " does not exist.");
            }
            return updated;
        } catch (SQLException e) {
            System.out.println("Repository Error (update): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (deleteById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archiveById(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (archiveById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restoreById(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            return prep.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Repository Error (restoreById): " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Album> searchByName(String keyword) {
        List<Album> albums = new ArrayList<>();
        String query = "SELECT a.id, a.name, a.year, a.artist_id, a.is_archived, ar.name AS artist_name " +
                "FROM albums a " +
                "JOIN artists ar ON a.artist_id = ar.id " +
                "WHERE a.is_archived = 0 AND a.name LIKE ? " +
                "ORDER BY a.id ASC";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    albums.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (searchByName): " + e.getMessage());
        }
        return albums;
    }

    @Override
    public Album findById(int id) {
        String query = "SELECT a.id, a.name, a.year, a.artist_id, a.is_archived, ar.name AS artist_name " +
                "FROM albums a " +
                "LEFT JOIN artists ar ON a.artist_id = ar.id " +
                "WHERE a.id = ?";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Repository Error (findById): " + e.getMessage());
        }
        return null;
    }

    private Album mapRow(ResultSet rs) throws SQLException {
        return new Album(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("year"),
                rs.getInt("artist_id"),
                rs.getString("artist_name"),
                rs.getInt("is_archived") == 1
        );
    }
}
