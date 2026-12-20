package org.example.jubjubapi.ticket.presentation.controller;



import lombok.RequiredArgsConstructor;
import org.example.jubjubapi.global.dto.ApiResponse;
import org.example.jubjubapi.global.security.jwt.JwtUserPrincipal;
import org.example.jubjubapi.ticket.domain.Ticket;
import org.example.jubjubapi.ticket.presentation.dto.TicketResponse;
import org.example.jubjubapi.ticket.domain.dto.TicketResult;
import org.example.jubjubapi.ticket.domain.TicketStatus;
import org.example.jubjubapi.ticket.exception.TicketErrorCode;
import org.example.jubjubapi.ticket.exception.TicketException;
import org.example.jubjubapi.ticket.application.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class TicketController {

    private final TicketService ticketService;

    //티켓목록조회
    @GetMapping("/tickets")
    public ApiResponse<TicketResponse> getTickets(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @RequestParam(required = false) Long performanceId,
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        requireUserId(principal);

        List<TicketResponse> responses = ticketService.getTickets(performanceId, status, page, size)
                .stream()
                .map(TicketResponse::from)
                .toList();

        return ApiResponse.success(responses);
    }
    //티켓단건조회
    @GetMapping("/tickets/{ticketId}")
    public ApiResponse<TicketResponse> getTicket(
            @AuthenticationPrincipal JwtUserPrincipal principal,
            @PathVariable Long ticketId) {
        requireUserId(principal);
        Ticket.TicketResult result = ticketService.getTicket(ticketId);
        return ApiResponse.success(List.of(TicketResponse.from(result)));
    }
    //티켓자체삭제(관리자용)
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/tickets/{ticketId}")
    public ResponseEntity<Void> deleteTicket(
            @PathVariable Long ticketId) {
        ticketService.deleteTicket(ticketId);
        return ResponseEntity.noContent().build();
    }

    // 요청 DTO 검증 실패 처리
    //기존 공통 예외 처리기는 ServiceException만 다루므로 이 DTO 오류를 변환한다.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return ResponseEntity.badRequest().body(ApiResponse.error("INVALID_REQUEST", message));
    }

    //JWT 사용자 정보 검사
    private Long requireUserId(JwtUserPrincipal principal) {
        if (principal == null || principal.userId() == null || principal.userId() <= 0) {
            throw new TicketException(TicketErrorCode.AUTHENTICATION_REQUIRED);
        }
        return principal.userId();
    }
}

