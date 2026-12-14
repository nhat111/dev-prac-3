package com.ftjava.lab02;

import java.time.LocalDate;

/** TASK 3 — Builder: telescoping constructors; title & from/to are required, from <= to must hold. */
public class Report {
    private String title;
    private LocalDate from;
    private LocalDate to;
    private String format;      // default "PDF"
    private boolean includeCharts;
    private String footer;
    private int pageSize;       // default 50

    public Report(String title, LocalDate from, LocalDate to) {
        this(title, from, to, "PDF");
    }
    public Report(String title, LocalDate from, LocalDate to, String format) {
        this(title, from, to, format, false);
    }
    public Report(String title, LocalDate from, LocalDate to, String format, boolean includeCharts) {
        this(title, from, to, format, includeCharts, null);
    }
    public Report(String title, LocalDate from, LocalDate to, String format, boolean includeCharts, String footer) {
        this(title, from, to, format, includeCharts, footer, 50);
    }
    public Report(String title, LocalDate from, LocalDate to, String format, boolean includeCharts, String footer, int pageSize) {
        this.title = title; this.from = from; this.to = to; this.format = format;
        this.includeCharts = includeCharts; this.footer = footer; this.pageSize = pageSize;
    }

    public void setTitle(String title) { this.title = title; }   // mutable — why is this a problem?

    @Override
    public String toString() {
        return title + " " + from + ".." + to + " " + format + " charts=" + includeCharts + " footer=" + footer + " pageSize=" + pageSize;
    }
}
