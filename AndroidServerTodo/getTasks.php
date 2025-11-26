<?php
include "DataBase.php";

$user_id = $_GET['user_id'];
$tasks = [];

$sql = "SELECT * FROM tasks WHERE user_id=$user_id";
$result = mysqli_query($conn, $sql);

while ($row = mysqli_fetch_assoc($result)) {
    $tasks[] = $row;
}

echo json_encode($tasks);
?>
