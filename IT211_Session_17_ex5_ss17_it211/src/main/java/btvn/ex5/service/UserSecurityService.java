package btvn.ex5.service;

import org.springframework.stereotype.Service;

@Service("userSecurityService")
public class UserSecurityService {

    public boolean isProfileOwner(
            Long userId,
            String username) {

        return true;
    }
}