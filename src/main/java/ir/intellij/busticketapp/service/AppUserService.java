package ir.intellij.busticketapp.service;

import ir.intellij.busticketapp.model.AppUser;

public interface AppUserService {
    AppUser findByUsername(String username);
}
