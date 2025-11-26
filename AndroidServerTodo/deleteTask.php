<?php
include "DataBase.php";

$id = $_POST['id'];

$sql = "DELETE FROM tasks WHERE id=$id";
$result = mysqli_query($conn, $sql);

echo json_encode(["success" => $result]);
?>
