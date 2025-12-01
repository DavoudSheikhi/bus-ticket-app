package ir.intellij.busticketapp.service.impl;

import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.repository.AppUserRepository;
import ir.intellij.busticketapp.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {
    private final AppUserRepository appUserRepository;

    @Override
    public AppUser findByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }
}
