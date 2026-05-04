package com.autocare.service.util;

import com.autocare.entity.Vehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class MaintenanceReminderCalculator {

    private static final int MILEAGE_INTERVAL_5K = 5000;
    private static final int MILEAGE_INTERVAL_10K = 10000;
    private static final int MONTHS_INTERVAL = 6;
    private static final int REMINDER_THRESHOLD_DAYS = 14;
    private static final int REMINDER_THRESHOLD_MILEAGE = 500;

    public static class ReminderInfo {
        private final String type;
        private final String message;
        private final LocalDate dueDate;
        private final int triggerValue;
        private final boolean isUrgent;

        public ReminderInfo(String type, String message, LocalDate dueDate, int triggerValue, boolean isUrgent) {
            this.type = type;
            this.message = message;
            this.dueDate = dueDate;
            this.triggerValue = triggerValue;
            this.isUrgent = isUrgent;
        }

        public String getType() { return type; }
        public String getMessage() { return message; }
        public LocalDate getDueDate() { return dueDate; }
        public int getTriggerValue() { return triggerValue; }
        public boolean isUrgent() { return isUrgent; }
    }

    public List<ReminderInfo> calculateReminders(Vehicle vehicle) {
        List<ReminderInfo> reminders = new ArrayList<>();

        if (vehicle == null) {
            return reminders;
        }

        ReminderInfo mileageReminder = calculateMileageReminder(vehicle);
        if (mileageReminder != null) {
            reminders.add(mileageReminder);
        }

        ReminderInfo timeReminder = calculateTimeReminder(vehicle);
        if (timeReminder != null) {
            reminders.add(timeReminder);
        }

        return reminders;
    }

    private ReminderInfo calculateMileageReminder(Vehicle vehicle) {
        if (vehicle.getLastServiceMileage() == null) {
            return null;
        }

        int lastMileage = vehicle.getLastServiceMileage();
        int currentMileage = vehicle.getMileage() != null ? vehicle.getMileage() : 0;

        int interval = getMaintenanceInterval(vehicle);
        int nextServiceMileage = lastMileage + interval;
        int remainingMileage = nextServiceMileage - currentMileage;

        if (remainingMileage <= REMINDER_THRESHOLD_MILEAGE) {
            boolean isUrgent = remainingMileage <= 0;
            String message = isUrgent
                    ? String.format("您的车辆已超过保养里程 %d 公里，请尽快安排保养", Math.abs(remainingMileage))
                    : String.format("您的车辆距离下次保养还剩 %d 公里，请提前预约", remainingMileage);

            return new ReminderInfo("MILEAGE", message, null, nextServiceMileage, isUrgent);
        }

        return null;
    }

    private ReminderInfo calculateTimeReminder(Vehicle vehicle) {
        if (vehicle.getLastServiceDate() == null) {
            return null;
        }

        LocalDate lastServiceDate = vehicle.getLastServiceDate();
        LocalDate nextServiceDate = lastServiceDate.plusMonths(MONTHS_INTERVAL);
        LocalDate today = LocalDate.now();

        Period period = Period.between(today, nextServiceDate);
        int daysUntilDue = period.getDays() + period.getMonths() * 30 + period.getYears() * 365;

        if (daysUntilDue <= REMINDER_THRESHOLD_DAYS) {
            boolean isUrgent = daysUntilDue <= 0;
            String message;

            if (isUrgent) {
                int daysOverdue = Math.abs(daysUntilDue);
                message = String.format("您的车辆已超过保养时间 %d 天，请尽快安排保养", daysOverdue);
            } else if (daysUntilDue == 0) {
                message = "您的车辆保养时间已到，请今天安排保养";
            } else {
                message = String.format("您的车辆将在 %d 天后需要保养，请提前预约", daysUntilDue);
            }

            return new ReminderInfo("TIME_BASED", message, nextServiceDate, daysUntilDue, isUrgent);
        }

        return null;
    }

    private int getMaintenanceInterval(Vehicle vehicle) {
        if (vehicle.getLastServiceMileage() == null) {
            return MILEAGE_INTERVAL_5K;
        }

        int serviceCount = vehicle.getLastServiceMileage() / MILEAGE_INTERVAL_5K;
        return (serviceCount % 2 == 0) ? MILEAGE_INTERVAL_5K : MILEAGE_INTERVAL_10K;
    }

    public boolean needsMaintenance(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }

        if (vehicle.getLastServiceMileage() != null) {
            int lastMileage = vehicle.getLastServiceMileage();
            int currentMileage = vehicle.getMileage() != null ? vehicle.getMileage() : 0;
            int interval = getMaintenanceInterval(vehicle);

            if (currentMileage - lastMileage >= interval) {
                return true;
            }
        }

        if (vehicle.getLastServiceDate() != null) {
            LocalDate lastServiceDate = vehicle.getLastServiceDate();
            LocalDate nextServiceDate = lastServiceDate.plusMonths(MONTHS_INTERVAL);
            if (LocalDate.now().isAfter(nextServiceDate)) {
                return true;
            }
        }

        return false;
    }
}
