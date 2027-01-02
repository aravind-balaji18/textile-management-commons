package com.aarudh.export_management.dto;

import com.aarudh.export_management.model.enums.OrderType;
import com.aarudh.export_management.model.enums.PoDocumentType;
import com.aarudh.export_management.model.enums.ProductionStage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class Workflow {
    private Workflow() {}

    public enum Trigger { PO_CREATED, DELIVERY_DATE, PROCESS_STARTED, PROCESS_COMPLETED, PROCESS_MAX,
        DOCUMENT_UPLOADED, DOCUMENT_APPROVED }
    public enum Unit { MINUTES, HOURS, DAYS, WORKING_DAYS }
    public enum Importance { LOW, MEDIUM, HIGH, CRITICAL }
    public enum Level { NORMAL, YELLOW, RED, OVERDUE }
    public enum Status { NOT_REQUESTED, REQUESTED, RECEIVED, AWAITING_APPROVAL, APPROVED, NOT_REQUIRED }
    public enum Operation { START, COMPLETE, REQUEST, APPROVE, WAIVE, REINSTATE }
    public enum Scope { NEW_ONLY, SELECTED, ALL_ACTIVE }
    public enum Format { PDF, XLSX, PNG, JPG }

    public record Step(String name, String description, String department, ProductionStage stage,
                       List<String> dependencies, boolean anyDependency, int expectedHours,
                       boolean mandatory, boolean automatic, boolean active) {}

    public record Deadline(Trigger trigger, String source, Integer offset, Unit unit,
                           LocalTime cutoff, Integer safetyDays) {}

    public record Escalation(Importance priority, int yellowMinutes, int redMinutes,
                             String recipient, Integer escalateAfterMinutes, boolean sound, boolean flash) {}

    public record Rule(String key, String name, String department, String approver,
                       boolean required, boolean approval, Set<Format> formats,
                       String blocksProcess, boolean blocksClosure, Deadline deadline, Escalation escalation) {}

    public record Notifications(LocalTime morning, LocalTime additional, Integer repeatMinutes,
                                boolean sound, boolean flash, boolean popup, boolean weekends,
                                LocalTime from, LocalTime until, String zone, Set<LocalDate> holidays) {}

    public record Config(OrderType type, String name, int revision, List<Step> steps,
                         List<Rule> rules, Notifications notifications) {}
    public record TemplateName(OrderType type, String name) {}
    public record Save(Config config, Scope scope, Set<UUID> selected) {}
    public record ActiveOrder(UUID id, String poNumber, String template) {}
    public record Preview(Config config, LocalDateTime created) {}
    public record Action(Operation operation, String key, String reason, long sequence) {}
    public record FileVersion(String name, LocalDateTime uploaded) {}
    public record Task(Rule rule, Status status, String reason, LocalDateTime triggered,
                       LocalDateTime due, Level level, boolean satisfied, List<FileVersion> versions) {}
    public record ProcessView(Step step, LocalDateTime started, LocalDateTime completed, LocalDateTime due,
                              Level level, String blockedBy) {}
    public record Board(String template, int revision, long sequence, boolean closed,
                        LocalDateTime now, List<ProcessView> processes, List<Task> tasks,
                        Level level, Notifications notifications, List<String> closureBlockers,
                        boolean projected) {}

    public static Level level(Rule rule, boolean satisfied, boolean closed, LocalDateTime now, LocalDateTime due) {
        if (closed || satisfied || !rule.required() || due == null) return Level.NORMAL;
        if (!now.isBefore(due)) return Level.OVERDUE;
        if (!now.isBefore(due.minusMinutes(rule.escalation().redMinutes()))) return Level.RED;
        if (!now.isBefore(due.minusMinutes(rule.escalation().yellowMinutes()))) return Level.YELLOW;
        return Level.NORMAL;
    }

    public static List<PoDocumentType> dispatch(OrderType type) {
        return type == OrderType.EXPORT
                ? List.of(PoDocumentType.EXPORT_INVOICE, PoDocumentType.PACKING_LIST,
                        PoDocumentType.SHIPPING_BILL, PoDocumentType.SEA_WAY_BILL, PoDocumentType.BILL_OF_LADING)
                : List.of(PoDocumentType.DOMESTIC_INVOICE, PoDocumentType.PACKING_LIST, PoDocumentType.E_WAY_BILL);
    }
}
