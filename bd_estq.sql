

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";




CREATE TABLE `tb_epi` (
  `id_epi` int(11) NOT NULL,
  `nm_epi` varchar(100) NOT NULL,
  `ca` int(11) NOT NULL,
  `validade_epi` date NOT NULL,
  `quantidade` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;



INSERT INTO `tb_epi` (`id_epi`, `nm_epi`, `ca`, `validade_epi`, `quantidade`) VALUES
(1, 'avental plastico', 1102923, '2023-01-22', 50);



ALTER TABLE `tb_epi`
  ADD PRIMARY KEY (`id_epi`);


ALTER TABLE `tb_epi`
  MODIFY `id_epi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

