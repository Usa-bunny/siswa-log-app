# siswa-log-app

> This is Simple Aplication desktop for manage student data made with java

---

## 🚀 Getting Started

### Installation
1. Clone the repository:
~~~bash
git clone https://github.com/Usa-bunny/siswa-log-app.git
cd siswa-log-app
~~~
2. Setup Database
```bash
mysql -u root -p
CREATE DATABASE javaform;
USE javaform;
CREATE TABLE `users` (
  `name` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL
)
CREATE TABLE `siswa` (
  `nisn` varchar(255) NOT NULL,
  `nama` varchar(255) NOT NULL,
  `kelas` varchar(255) NOT NULL,
  `jurusan` varchar(255) NOT NULL,
  `alamat` varchar(255) NOT NULL
)
```
3. Run File `Menu.java` use F6 or run immediately with apache neatbean

---

<p align="center">🎮 <strong>Created by <a href="https://github.com/Usa-bunny">Usa-bunny</a></strong></p>
