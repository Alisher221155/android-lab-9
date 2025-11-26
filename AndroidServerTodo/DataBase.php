<?php
include "DataBaseConfig.php";

$conn = mysqli_connect($DB_HOST, $DB_USER, $DB_PASS, $DB_NAME);

if (!$conn) {
    die("DB connection error");
}
?>
