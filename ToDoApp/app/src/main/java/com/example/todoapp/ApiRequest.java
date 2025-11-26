package com.example.todoapp;

import java.io.*;
import java.net.*;
import java.util.HashMap;

public class ApiRequest {

    public static String POST(String urlStr, HashMap<String, String> params) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setConnectTimeout(5000);

        StringBuilder body = new StringBuilder();
        for (String key : params.keySet()) {
            if (body.length() != 0) body.append("&");
            body.append(URLEncoder.encode(key, "UTF-8"));
            body.append("=");
            body.append(URLEncoder.encode(params.get(key), "UTF-8"));
        }

        OutputStream os = conn.getOutputStream();
        os.write(body.toString().getBytes());
        os.flush();
        os.close();

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return br.readLine();
    }

    public static String GET(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        return br.readLine();
    }
}
