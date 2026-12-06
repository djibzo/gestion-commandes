package com.gestioncommandes.exception;

public record ApiError(int status, String message) {
}
