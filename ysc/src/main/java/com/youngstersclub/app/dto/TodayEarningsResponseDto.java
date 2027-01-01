package com.youngstersclub.app.dto;

import java.math.BigDecimal;
import java.util.List;

public class TodayEarningsResponseDto {
    private final BigDecimal totalEarnings;
    private final BigDecimal totalDue;
    private final BigDecimal totalDiscount;
    private final List<TodayEarningsDuePlayerDto> duePlayers;
    private final List<SettledPaymentDto> settledPayments;

    public TodayEarningsResponseDto(
            BigDecimal totalEarnings,
            BigDecimal totalDue,
            BigDecimal totalDiscount,
            List<TodayEarningsDuePlayerDto> duePlayers,
            List<SettledPaymentDto> settledPayments) {
        this.totalEarnings = totalEarnings;
        this.totalDue = totalDue;
        this.totalDiscount = totalDiscount;
        this.duePlayers = duePlayers;
        this.settledPayments = settledPayments;
    }

    public BigDecimal getTotalEarnings() {
        return totalEarnings;
    }

    public BigDecimal getTotalDue() {
        return totalDue;
    }

    public BigDecimal getTotalDiscount() {
        return totalDiscount;
    }

    public List<TodayEarningsDuePlayerDto> getDuePlayers() {
        return duePlayers;
    }

    public List<SettledPaymentDto> getSettledPayments() {
        return settledPayments;
    }
}
