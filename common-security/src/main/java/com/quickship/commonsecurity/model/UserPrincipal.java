package com.quickship.commonsecurity.model;

public record UserPrincipal(
        Long userId,
        String email,
        String role
) {}

// record java 16 tarvatha introduce ayyindhii indhulohh Fields ,constructors,getters(userId(),equals(),hashcode(),,toString() automatic gaa osthaii malli manam thirigii annotations pettalsina paniledhuu