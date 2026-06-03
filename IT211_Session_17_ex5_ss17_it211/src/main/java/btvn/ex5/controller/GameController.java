package btvn.ex5.controller;

import btvn.ex5.service.GameSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
@RequiredArgsConstructor
public class GameController {

    private final GameSecurityService gameSecurityService;

    /**
     * PLAYER, ADMIN, MODERATOR đã đăng nhập đều có thể chơi game
     */
    @Secured({
            "ROLE_PLAYER",
            "ROLE_GAME_MODERATOR",
            "ROLE_ADMIN"
    })
    @PostMapping("/play")
    public String playGame() {

        return "Đang chơi game...";
    }

    /**
     * PLAYER được mua vật phẩm
     */
    @Secured({
            "ROLE_PLAYER",
            "ROLE_ADMIN"
    })
    @PostMapping("/items/buy")
    public String buyItem() {

        return "Mua vật phẩm thành công.";
    }

    /**
     * Moderator hoặc Admin chỉnh sửa game
     */
    @PreAuthorize(
            "hasRole('GAME_MODERATOR') or hasRole('ADMIN')"
    )
    @PutMapping("/moderator/{gameId}")
    public String editGame(
            @PathVariable Long gameId) {

        return "Game " + gameId + " đã được chỉnh sửa.";
    }

    /**
     * Admin hoặc Moderator có quyền trên game đó
     */
    @PreAuthorize(
            "hasRole('ADMIN') or " +
                    "@gameSecurityService.canModerate(#gameId, authentication.name)"
    )
    @DeleteMapping("/moderator/{gameId}")
    public String deleteGame(
            @PathVariable Long gameId) {

        return "Game " + gameId + " đã được xóa.";
    }

    /**
     * Xem danh sách game
     */
    @GetMapping
    public String getAllGames() {

        return "Danh sách game.";
    }

    /**
     * Xem chi tiết game
     */
    @GetMapping("/{gameId}")
    public String getGame(
            @PathVariable Long gameId) {

        return "Chi tiết game " + gameId;
    }
}