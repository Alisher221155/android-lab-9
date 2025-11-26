<?php
include "DataBase.php";

$user_id = $_POST['user_id'];
$title = $_POST['title'];
$description = $_POST['description'];

$sql = "INSERT INTO tasks (user_id, title, description, created_at)
        VALUES ('$user_id', '$title', '$description', NOW())";

$result = mysqli_query($conn, $sql);

echo json_encode(["success" => $result]);
?>
