-- Chay file nay trong SSMS (hoac Azure Data Studio) truoc khi chay ung dung
IF DB_ID(N'shop_db') IS NULL
    CREATE DATABASE shop_db COLLATE Vietnamese_CI_AS;
GO
