package com.example.servicemanager.dto;

public class DashboardResponse {

    private long totalVehicles;
    private long dueThisWeek;
    private long overdue;
    private long recentlyServiced;
    private double totalServiceCost;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalVehicles, long dueThisWeek, long overdue, long recentlyServiced, double totalServiceCost) {
        this.totalVehicles = totalVehicles;
        this.dueThisWeek = dueThisWeek;
        this.overdue = overdue;
        this.recentlyServiced = recentlyServiced;
        this.totalServiceCost = totalServiceCost;
    }

    public long getTotalVehicles() {
        return totalVehicles;
    }

    public void setTotalVehicles(long totalVehicles) {
        this.totalVehicles = totalVehicles;
    }

    public long getDueThisWeek() {
        return dueThisWeek;
    }

    public void setDueThisWeek(long dueThisWeek) {
        this.dueThisWeek = dueThisWeek;
    }

    public long getOverdue() {
        return overdue;
    }

    public void setOverdue(long overdue) {
        this.overdue = overdue;
    }

    public long getRecentlyServiced() {
        return recentlyServiced;
    }

    public void setRecentlyServiced(long recentlyServiced) {
        this.recentlyServiced = recentlyServiced;
    }

    public double getTotalServiceCost() {
        return totalServiceCost;
    }

    public void setTotalServiceCost(double totalServiceCost) {
        this.totalServiceCost = totalServiceCost;
    }
}
