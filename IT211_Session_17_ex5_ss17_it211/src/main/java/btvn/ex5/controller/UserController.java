package btvn.ex5.controller;

import btvn.ex5.service.UserSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserSecurityService userSecurityService;

    /**
     * Chỉ ADMIN xem thống kê hệ thống
     */
    @Secured("ROLE_ADMIN")
    @GetMapping("/admin/statistics")
    public String viewStatistics() {

        return "System statistics";
    }

    /**
     * Chỉ ADMIN quản lý tài khoản người dùng
     */
    @Secured("ROLE_ADMIN")
    @GetMapping("/admin/accounts")
    public String manageAccounts() {

        return "User management";
    }

    /**
     * Người dùng xem profile của chính mình
     * hoặc ADMIN
     */
    @PreAuthorize(
            "@userSecurityService.isProfileOwner(" +
                    "#userId, authentication.name) " +
                    "or hasRole('ADMIN')"
    )
    @GetMapping("/profile/{userId}")
    public String viewProfile(
            @PathVariable Long userId) {

        return "Thông tin người dùng " + userId;
    }

    /**
     * Người dùng sửa profile của chính mình
     * hoặc ADMIN
     */
    @PreAuthorize(
            "@userSecurityService.isProfileOwner(" +
                    "#userId, authentication.name) " +
                    "or hasRole('ADMIN')"
    )
    @PutMapping("/profile/{userId}")
    public String updateProfile(
            @PathVariable Long userId) {

        return "Đã cập nhật profile " + userId;
    }

    /**
     * Người dùng gửi bình luận
     */
    @Secured({
            "ROLE_PLAYER",
            "ROLE_GAME_MODERATOR",
            "ROLE_ADMIN"
    })
    @PostMapping("/comments")
    public String createComment() {

        return "Comment created";
    }

    /**
     * Moderator hoặc Admin duyệt bình luận
     */
    @PreAuthorize(
            "hasRole('GAME_MODERATOR') or hasRole('ADMIN')"
    )
    @PutMapping("/moderator/comments/{commentId}")
    public String approveComment(
            @PathVariable Long commentId) {

        return "Comment " + commentId + " approved";
    }
}