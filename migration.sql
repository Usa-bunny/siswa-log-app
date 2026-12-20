-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Dec 20, 2026 at 02:43 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `javaform`
--
CREATE DATABASE IF NOT EXISTS `javaform` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `javaform`;

-- --------------------------------------------------------

--
-- Table structure for table `siswa`
--

CREATE TABLE `siswa` (
  `nisn` varchar(255) NOT NULL,
  `nama` varchar(255) NOT NULL,
  `kelas` varchar(255) NOT NULL,
  `jurusan` varchar(255) NOT NULL,
  `alamat` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `siswa`
--

INSERT INTO `siswa` (`nisn`, `nama`, `kelas`, `jurusan`, `alamat`) VALUES
('0000000000', 'User Test', 'XI TKJ B', 'TKJ', 'Indinesia'),
('0012345678', 'Ahmad Bani', 'XII RPL D', 'RPL', 'JL Teluk Cenderawasih'),
('0987654321', 'Dadang somay', 'XI ELIN A', 'ELIN', 'Jl teluk pacitan'),
('1592837460', 'Kevin Wijaya', 'XII RPL B', 'RPL', 'Solo'),
('1863749205', 'Fikri Wijaya', 'X METRO A', 'METRO', 'Semarang'),
('1927468305', 'Beni Kurniawan', 'X METRO B', 'METRO', 'Balikpapan'),
('1928374650', 'Ahmad Nugraha', 'XII METRO B', 'METRO', 'Makassar'),
('2158376940', 'Mira Pratama', 'XI ELIN D', 'ELIN', 'Surabaya'),
('2183947561', 'Gilang Wijaya', 'XI METRO A', 'METRO', 'Malang'),
('2378194056', 'Rendy Kurniawan', 'XII RPL C', 'RPL', 'Makassar'),
('2485917306', 'Indra Nugraha', 'X RPL D', 'RPL', 'Manado'),
('2538197406', 'Hafiz Setiawan', 'XI RPL B', 'RPL', 'Padang'),
('2574198306', 'Naya Pratama', 'X TKJ A', 'TKJ', 'Bekasi'),
('2658193740', 'Eko Nugraha', 'XI METRO D', 'METRO', 'Bogor'),
('2684179305', 'Wulan Pratama', 'X TKJ C', 'TKJ', 'Bekasi'),
('2685193740', 'Rizwan Wijaya', 'XI RPL C', 'RPL', 'Solo'),
('2746310982', 'Budi Nugraha', 'XI RPL C', 'RPL', 'Bandung'),
('2847193056', 'Bayu Setiawan', 'XI METRO B', 'METRO', 'Bandung'),
('2918473056', 'Nana Ramadhan', 'X ELIN A', 'ELIN', 'Palembang'),
('3028174659', 'Mita Maulana', 'XII ELIN B', 'ELIN', 'Pontianak'),
('3048176259', 'Dinda Pratama', 'XI TKJ C', 'TKJ', 'Bekasi'),
('3074189265', 'Lusi Ramadhan', 'XII ELIN A', 'ELIN', 'Palembang'),
('3085719264', 'Rizky Setiawan', 'XI RPL A', 'RPL', 'Padang'),
('3185729460', 'Reza Kurniawan', 'XI RPL C', 'RPL', 'Makassar'),
('3298174650', 'Galih Saputra', 'XI RPL B', 'RPL', 'Medan'),
('3417289056', 'Rosa Hidayat', 'XII TKJ D', 'TKJ', 'Jakarta'),
('3482179650', 'Fauzan Saputra', 'XI RPL D', 'RPL', 'Medan'),
('3518297406', 'Sinta Hidayat', 'X TKJ C', 'TKJ', 'Jakarta'),
('3718294506', 'Aldi Setiawan', 'X RPL C', 'RPL', 'Padang'),
('3768192054', 'Nia Permana', 'XI ELIN C', 'ELIN', 'Depok'),
('3805172946', 'Iqbal Wijaya', 'X RPL B', 'RPL', 'Solo'),
('3817462950', 'Raka Saputra', 'XII RPL D', 'RPL', 'Yogyakarta'),
('3842179650', 'Vera Hidayat', 'XI ELIN D', 'ELIN', 'Malang'),
('3948172056', 'Eka Kurniawan', 'XI METRO C', 'METRO', 'Balikpapan'),
('4057192836', 'Rafi Saputra', 'X RPL C', 'RPL', 'Medan'),
('4268193750', 'Rara Hidayat', 'XI TKJ C', 'TKJ', 'Jakarta'),
('4285197306', 'Tika Permana', 'X TKJ A', 'TKJ', 'Yogyakarta'),
('4309281756', 'Dimas Kurniawan', 'X RPL B', 'RPL', 'Bogor'),
('4376198205', 'Oki Wijaya', 'XI RPL D', 'RPL', 'Solo'),
('4382197506', 'Della Permana', 'XI TKJ D', 'TKJ', 'Yogyakarta'),
('4508172936', 'Andi Kurniawan', 'XII RPL A', 'RPL', 'Makassar'),
('4617283059', 'Rizal Nugraha', 'XII METRO D', 'METRO', 'Bogor'),
('4658172930', 'Alif Wijaya', 'X METRO B', 'METRO', 'Semarang'),
('4728193056', 'Yuni Maulana', 'X ELIN A', 'ELIN', 'Pontianak'),
('4826197305', 'Taufik Saputra', 'X METRO C', 'METRO', 'Tangerang'),
('4837192056', 'Novi Maulana', 'XI ELIN B', 'ELIN', 'Pontianak'),
('4928173056', 'Fina Hidayat', 'XI ELIN B', 'ELIN', 'Malang'),
('5147283096', 'Ika Ramadhan', 'X TKJ D', 'TKJ', 'Banjarmasin'),
('5172938406', 'Bagas Setiawan', 'XII METRO D', 'METRO', 'Bandung'),
('5192837406', 'Daffa Nugraha', 'XI METRO B', 'METRO', 'Bogor'),
('5208173946', 'Joko Nugraha', 'XII RPL C', 'RPL', 'Manado'),
('5308172946', 'Sasa Maulana', 'XII TKJ D', 'TKJ', 'Denpasar'),
('5368192740', 'Arman Wijaya', 'XII METRO A', 'METRO', 'Semarang'),
('5478192630', 'Rani Permana', 'XII ELIN C', 'ELIN', 'Depok'),
('5638291740', 'Fajar Pratama', 'X METRO D', 'METRO', 'Surabaya'),
('5648172930', 'Maya Pratama', 'XII ELIN C', 'ELIN', 'Surabaya'),
('5718392046', 'Yola Pratama', 'X ELIN D', 'ELIN', 'Surabaya'),
('5728193046', 'Ilham Kurniawan', 'X RPL D', 'RPL', 'Makassar'),
('5827193046', 'Faris Saputra', 'XII METRO A', 'METRO', 'Tangerang'),
('5917283046', 'Farhan Setiawan', 'X RPL A', 'RPL', 'Padang'),
('6048172935', 'Lina Maulana', 'XII TKJ A', 'TKJ', 'Denpasar'),
('6182739405', 'Rika Pratama', 'XII TKJ C', 'TKJ', 'Bekasi'),
('6192748305', 'Hendra Kurniawan', 'XII METRO B', 'METRO', 'Balikpapan'),
('6198372405', 'Rafi Setiawan', 'XII RPL B', 'RPL', 'Padang'),
('6372184950', 'Tari Ramadhan', 'XII TKJ A', 'TKJ', 'Banjarmasin'),
('6715294830', 'Wahyu Maulana', 'XII ELIN A', 'ELIN', 'Pontianak'),
('6749201835', 'Salsa Hidayat', 'X ELIN A', 'ELIN', 'Denpasar'),
('6753192048', 'Robby Wijaya', 'XII METRO B', 'METRO', 'Semarang'),
('6823917405', 'Yusuf Saputra', 'XII METRO C', 'METRO', 'Tangerang'),
('6840219375', 'Nabila Pratama', 'X ELIN C', 'ELIN', 'Surabaya'),
('6873192405', 'Ari Kurniawan', 'XI METRO D', 'METRO', 'Balikpapan'),
('6938172450', 'Arief Saputra', 'XII RPL B', 'RPL', 'Medan'),
('6945172830', 'Lia Maulana', 'X TKJ B', 'TKJ', 'Denpasar'),
('6958172430', 'Putri Ramadhan', 'XII ELIN C', 'ELIN', 'Jakarta'),
('7139250846', 'Intan Maulana', 'X TKJ D', 'TKJ', 'Denpasar'),
('7143829056', 'Meli Permana', 'X ELIN B', 'ELIN', 'Depok'),
('7192834506', 'Rangga Setiawan', 'XI METRO A', 'METRO', 'Bandung'),
('7205193846', 'Nanda Permana', 'XII TKJ B', 'TKJ', 'Yogyakarta'),
('7294618305', 'Ayu Ramadhan', 'X ELIN B', 'ELIN', 'Palembang'),
('7351928406', 'Rian Setiawan', 'XII RPL D', 'RPL', 'Padang'),
('7364019285', 'Dewi Permana', 'XI ELIN D', 'ELIN', 'Depok'),
('7394618205', 'Rina Hidayat', 'X TKJ B', 'TKJ', 'Jakarta'),
('7451928360', 'Siti Permana', 'XII TKJ C', 'TKJ', 'Yogyakarta'),
('7461928305', 'Nadia Permana', 'X TKJ C', 'TKJ', 'Semarang'),
('7463192058', 'Doni Nugraha', 'X METRO C', 'METRO', 'Bogor'),
('7582019346', 'Mila Ramadhan', 'XII TKJ B', 'TKJ', 'Banjarmasin'),
('7594138206', 'Danu Nugraha', 'X RPL A', 'RPL', 'Manado'),
('7682194305', 'Dani Setiawan', 'X METRO C', 'METRO', 'Bandung'),
('7893152406', 'Sari Hidayat', 'X ELIN C', 'ELIN', 'Malang'),
('8034172956', 'Mona Hidayat', 'XII ELIN D', 'ELIN', 'Malang'),
('8172936405', 'Novi Permana', 'XI TKJ A', 'TKJ', 'Yogyakarta'),
('8174293056', 'Arga Kurniawan', 'XI RPL A', 'RPL', 'Makassar'),
('8192736451', 'Zahra Hidayat', 'XII TKJ A', 'TKJ', 'Jakarta'),
('8203746159', 'Laila Ramadhan', 'X TKJ A', 'TKJ', 'Banjarmasin'),
('8263917405', 'Nina Ramadhan', 'XI TKJ D', 'TKJ', 'Banjarmasin'),
('8265173940', 'Reno Nugraha', 'XII RPL D', 'RPL', 'Manado'),
('8374619205', 'Vina Hidayat', 'XII ELIN B', 'ELIN', 'Malang'),
('8405172936', 'Dedi Saputra', 'X METRO A', 'METRO', 'Tangerang'),
('8463192750', 'Nisa Maulana', 'XI ELIN A', 'ELIN', 'Pontianak'),
('8513927406', 'Rendi Wijaya', 'XI METRO C', 'METRO', 'Semarang'),
('8573104926', 'Maya Maulana', 'XI TKJ D', 'TKJ', 'Palembang'),
('8713926405', 'Doni Nugraha', 'X METRO D', 'METRO', 'Bogor'),
('8932176405', 'Robby Setiawan', 'XII METRO C', 'METRO', 'Bandung'),
('9023174658', 'Fahmi Saputra', 'X RPL B', 'RPL', 'Medan'),
('9038172645', 'Tiara Hidayat', 'XI TKJ B', 'TKJ', 'Jakarta'),
('9053172846', 'Agus Nugraha', 'XI RPL A', 'RPL', 'Manado'),
('9054182736', 'Bima Kurniawan', 'X METRO D', 'METRO', 'Balikpapan'),
('9137250846', 'Adit Saputra', 'XI METRO A', 'METRO', 'Tangerang'),
('9147283056', 'Cahya Permana', 'X ELIN D', 'ELIN', 'Depok'),
('9254178306', 'Yoga Wijaya', 'XII RPL A', 'RPL', 'Solo'),
('9274618305', 'Citra Setiawan', 'XI ELIN B', 'ELIN', 'Medan'),
('9284617350', 'Aulia Ramadhan', 'XI ELIN C', 'ELIN', 'Palembang'),
('9346178205', 'Dina Maulana', 'XI TKJ B', 'TKJ', 'Denpasar'),
('9462173058', 'Reni Pratama', 'XI TKJ A', 'TKJ', 'Bekasi'),
('9517283046', 'Hana Pratama', 'XII TKJ D', 'TKJ', 'Bekasi'),
('9613827405', 'Siska Pratama', 'XII ELIN D', 'ELIN', 'Surabaya'),
('9813274506', 'Riska Ramadhan', 'XI ELIN A', 'ELIN', 'Palembang');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `name` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`name`, `username`, `password`) VALUES
('Usa Bunny', 'usagi', '123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `siswa`
--
ALTER TABLE `siswa`
  ADD PRIMARY KEY (`nisn`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
