package com.tenet.ob.core.notification.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // 1. List the authenticated user's notifications
    @GetMapping
    public Page<NotificationResponse> getNotifications(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) NotificationStatus status,
            @PageableDefault(size = 20) Pageable pageable) {

        UUID userId = getUserId(jwt);

        return notificationService.getNotifications(
                userId, status, pageable);
    }

    // 2. Get one notification
    @GetMapping("/{notificationId}")
    public NotificationResponse getNotification(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID notificationId) {

        UUID userId = getUserId(jwt);

        return notificationService.getNotification(
                userId, notificationId);
    }

    // 3. Mark one notification as read
    @PatchMapping("/{notificationId}/read")
    public NotificationResponse markAsRead(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID notificationId) {

        UUID userId = getUserId(jwt);

        return notificationService.markAsRead(
                userId, notificationId);
    }

    // 4. Mark all notifications as read
    @PatchMapping("/read-all")
    public MarkAllReadResponse markAllAsRead(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = getUserId(jwt);

        int updatedCount = notificationService.markAllAsRead(userId);

        return new MarkAllReadResponse(updatedCount);
    }

    // 5. Archive a notification
    @PatchMapping("/{notificationId}/archive")
    public NotificationResponse archiveNotification(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID notificationId) {

        UUID userId = getUserId(jwt);

        return notificationService.archiveNotification(
                userId, notificationId);
    }

    // 6. Get the unread notification count
    @GetMapping("/unread-count")
    public UnreadCountResponse getUnreadCount(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = getUserId(jwt);

        long count = notificationService.getUnreadCount(userId);

        return new UnreadCountResponse(count);
    }

    private UUID getUserId(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }
}
