-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Máy chủ: 127.0.0.1
-- Thời gian đã tạo: Th4 04, 2026 lúc 10:10 AM
-- Phiên bản máy phục vụ: 10.4.32-MariaDB
-- Phiên bản PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Cơ sở dữ liệu: `toi_db`
--

-- --------------------------------------------------------

--
-- Cấu trúc bảng cho bảng `bangnhanvien`
--

CREATE TABLE `bangnhanvien` (
  `id` int(10) NOT NULL,
  `name` varchar(50) DEFAULT NULL,
  `year` int(4) DEFAULT NULL,
  `sdt` varchar(10) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `chucvu` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Đang đổ dữ liệu cho bảng `bangnhanvien`
--

INSERT INTO `bangnhanvien` (`id`, `name`, `year`, `sdt`, `email`, `chucvu`) VALUES
(2, 'nhat', 2000, '071726312', 'nhatlv@gmail.com', 'Nhan vien'),
(4, 'Toi', 2004, '0385458332', 'ricardomilos@gmail.com', 'Nhan vien'),
(5, 'HUNG', 2004, '0928184489', 'hung2k4@gmail.com', 'Sinh vien'),
(16, 'Nguyen Van Duong', 2004, '0281914929', 'duongnv2795@gmail.com', 'Nhan vien'),
(17, 'Phung Dinh Dat', 2004, '0957895628', 'datphung66@gmail.com', 'Quan ly KTV'),
(18, 'Dung', 2007, '0276345987', 'dunglt@gmail.com', 'Truong phong'),
(19, 'Nam', 2004, '0928184912', 'namnh@gmail.com', 'Nhan vien');

--
-- Chỉ mục cho các bảng đã đổ
--

--
-- Chỉ mục cho bảng `bangnhanvien`
--
ALTER TABLE `bangnhanvien`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT cho các bảng đã đổ
--

--
-- AUTO_INCREMENT cho bảng `bangnhanvien`
--
ALTER TABLE `bangnhanvien`
  MODIFY `id` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
