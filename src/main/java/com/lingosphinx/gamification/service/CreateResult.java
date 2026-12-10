package com.lingosphinx.gamification.service;

public record CreateResult<T>(T value, boolean created) {
}
