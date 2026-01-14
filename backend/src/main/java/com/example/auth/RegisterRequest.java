package com.example.auth;


public record RegisterRequest(
  String email,
  String password,
  String firstName,
  String lastName
)
{}
