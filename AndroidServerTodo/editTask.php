<?php
include "DataBase.php";

$id = $_POST['id'];
$title = $_POST['title'];
$description = $_POST['description'];

$sql = "UPDATE tasks SET title='$title', description='$description' WHERE id=$id";

$result = mysqli_query($conn, $sql);

echo json_encode(["success" => $result]);
?>
