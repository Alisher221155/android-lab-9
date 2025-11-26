<?php
include "DataBase.php";

$name = $_POST['name'];
$email = $_POST['email'];
$password = $_POST['password'];

$sql = "INSERT INTO users (name, email, password) VALUES ('$name','$email','$password')";
$result = mysqli_query($conn, $sql);

echo json_encode(["success" => $result]);
?>
