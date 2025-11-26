<?php
include "DataBase.php";

$email = $_POST['email'];
$password = $_POST['password'];

$sql = "SELECT id FROM users WHERE email='$email' AND password='$password'";
$result = mysqli_query($conn, $sql);

if (mysqli_num_rows($result) == 1) {
    $row = mysqli_fetch_assoc($result);
    echo json_encode(["success" => true, "user_id" => $row["id"]]);
} else {
    echo json_encode(["success" => false]);
}
?>
