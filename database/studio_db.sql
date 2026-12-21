-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 21, 2026 at 12:44 PM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `studio_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `albums`
--

CREATE TABLE `albums` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `albums`
--

INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`, `is_archived`) VALUES
(1, 'Limasawa Street', 2019, 1, 0),
(2, 'Eraserheads Album', 1993, 2, 0),
(3, 'Circus', 1994, 2, 0),
(4, 'Cutterpillow', 1995, 2, 0),
(5, 'Parokya Album', 1999, 3, 0),
(6, 'Malaya', 2018, 4, 0),
(7, 'Michael Album', 2016, 5, 0),
(8, 'Episode', 2022, 6, 0),
(9, 'Langit Numina', 2018, 7, 0),
(10, 'Capacities', 2012, 8, 0),
(13, 'Updated Album', 2026, 1, 0);

-- --------------------------------------------------------

--
-- Table structure for table `artists`
--

CREATE TABLE `artists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `artists`
--

INSERT INTO `artists` (`id`, `name`, `is_archived`) VALUES
(1, 'Ben&Ben', 0),
(2, 'Eraserheads', 0),
(3, 'Parokya ni Edgar', 0),
(4, 'Moira Dela Torre', 0),
(5, 'Michael Pangilinan', 0),
(6, 'Zack Tabudlo', 0),
(7, 'December Avenue', 0),
(8, 'Up Dharma Down', 0),
(9, 'Kamikazee', 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlists`
--

CREATE TABLE `playlists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlists`
--

INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`, `is_archived`) VALUES
(1, 'OPM Essentials', '2026-12-16 10:00:42', 1, 0),
(2, 'Throwback Rock', '2026-12-15 10:00:42', 2, 0),
(3, 'Heartbreak Hours', '2026-12-14 10:00:42', 3, 0),
(4, 'Chill Vibes', '2026-12-13 10:00:42', 4, 0),
(5, 'Best Road Trip OPM', '2026-12-12 10:00:42', 5, 0),
(7, 'Ren Playlist', '2026-12-21 11:19:44', 6, 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlist_songs`
--

CREATE TABLE `playlist_songs` (
  `playlist_id` int(11) NOT NULL,
  `song_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlist_songs`
--

INSERT INTO `playlist_songs` (`playlist_id`, `song_id`) VALUES
(1, 1),
(1, 2),
(1, 5),
(2, 1),
(2, 2),
(2, 5),
(2, 25),
(3, 3),
(3, 4),
(3, 5),
(4, 3),
(4, 4),
(4, 5),
(5, 2),
(5, 3),
(5, 5);

-- --------------------------------------------------------

--
-- Table structure for table `songs`
--

CREATE TABLE `songs` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `songs`
--

INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`, `is_archived`) VALUES
(1, 'Araw-Araw', 'OPM', '3:42', 1, 0),
(2, 'Kathang Isip', 'OPM', '4:20', 1, 0),
(3, 'Pagtingin', 'OPM', '4:04', 1, 0),
(4, 'Pare Ko', 'Rock', '3:59', 2, 0),
(5, 'Ligaya', 'Rock', '4:08', 2, 0),
(6, 'Toyang', 'Rock', '3:25', 2, 0),
(7, 'Magasin', 'Rock', '4:16', 3, 0),
(8, 'Alapaap', 'Rock', '4:20', 3, 0),
(9, 'Ang Huling El Bimbo', 'OPM', '7:11', 4, 0),
(10, 'Overdrive', 'Rock', '3:55', 4, 0),
(11, 'Harana', 'OPM', '4:23', 5, 0),
(12, 'Mr. Suave', 'Pop Rock', '4:06', 5, 0),
(13, 'Malaya', 'Pop', '4:08', 6, 0),
(14, 'Tagpuan', 'Pop', '4:14', 6, 0),
(15, 'Titibo-tibo', 'Pop', '3:54', 6, 0),
(16, 'Hanggang Kailan', 'OPM', '3:25', 7, 0),
(17, 'Binibini', 'Pop', '3:12', 8, 0),
(18, 'Give Me Your Forever', 'Pop', '3:36', 8, 0),
(19, 'Sa Ngalan ng Pag-ibig', 'Pop Rock', '4:40', 9, 0),
(20, 'Kahit Di Mo Alam', 'Pop Rock', '4:20', 9, 0),
(21, 'Tadhana', 'Alternative', '4:49', 10, 0),
(22, 'Oblivion', 'Alternative', '4:36', 10, 0),
(25, 'Updated Song', 'Updated OPM', '3:33', 1, 0);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`, `is_archived`) VALUES
(1, 'admin', '$2a$10$LCihgl0j.csy4xAIcKvjTefEj5n9p9IwUrx.qZ.d235qK/qaGDB5O', 'admin@gmail.com', 'ADMIN', '2026-12-21 11:08:25', 0),
(2, 'user1', '$2a$10$3.6FwX/ufBEAhsW2dQPlCuhRAlIBeDxkrlPSvO.zYWWEt0A4VIm4C', 'user1@gmail.com', 'USER', '2026-12-21 11:08:25', 0),
(3, 'user2', '$2a$10$qhL3YCxT7ViGYoWs691z7eZyS/5cu81ZjObGVbc7AXSH3qeD33nXO', 'user2@gmail.com', 'USER', '2026-12-21 11:08:25', 0),
(4, 'user3', '$2a$10$gPhnW6DKGqri8pRstuqs2.NnHlF78zGUG3f./YX3V0/8hTUjnlzeK', 'user3@gmail.com', 'USER', '2026-12-21 11:08:25', 0),
(5, 'user4', '$2a$10$QS1DLrwa.eCOJwpv8Zg.luc2HUWW4zhlLssoaJw3/7/SZBnyX/u/a', 'user4@gmail.com', 'USER', '2026-12-21 11:08:25', 0),
(6, 'renren', '$2a$10$sPGehe6UnXtqRpzBdmj.Ru8EZB3CdKbR2u51MwdJQ0GO1ZTjdZIS.', 'ren@gmail.com', 'USER', '2026-12-21 11:18:41', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `albums`
--
ALTER TABLE `albums`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_albums_artists_id` (`artist_id`);

--
-- Indexes for table `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `playlists`
--
ALTER TABLE `playlists`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `user_id` (`user_id`);

--
-- Indexes for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD PRIMARY KEY (`playlist_id`,`song_id`),
  ADD KEY `fk_playlist_songs_song_id` (`song_id`);

--
-- Indexes for table `songs`
--
ALTER TABLE `songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_songs_albums_id` (`album_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `albums`
--
ALTER TABLE `albums`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT for table `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `playlists`
--
ALTER TABLE `playlists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `songs`
--
ALTER TABLE `songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=27;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `albums`
--
ALTER TABLE `albums`
  ADD CONSTRAINT `fk_albums_artists_id` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `playlists`
--
ALTER TABLE `playlists`
  ADD CONSTRAINT `fk_playlists_users_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD CONSTRAINT `fk_playlist_songs_playlist_id` FOREIGN KEY (`playlist_id`) REFERENCES `playlists` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_playlist_songs_song_id` FOREIGN KEY (`song_id`) REFERENCES `songs` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `songs`
--
ALTER TABLE `songs`
  ADD CONSTRAINT `fk_songs_albums_id` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
