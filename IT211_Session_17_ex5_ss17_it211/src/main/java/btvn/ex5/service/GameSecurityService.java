package btvn.ex5.service;

import org.springframework.stereotype.Service;

@Service("gameSecurityService")
public class GameSecurityService {

    public boolean isOwner(
            Long gameId,
            String username) {

        return true;
    }

    public boolean canModerate(
            Long gameId,
            String username) {

        return true;
    }
}