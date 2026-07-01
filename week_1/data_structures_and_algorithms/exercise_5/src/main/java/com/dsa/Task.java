package com.dsa;
public class Task {
    int taskId;
    String taskName;
    String status;
    Task next;
    public Task(int taskId, String taskName, String status) {
        this.taskId=taskId; this.taskName=taskName; this.status=status;
    }
    @Override public String toString() {
        return "Task{id=" + taskId + ", name='" + taskName + "', status='" + status + "'}";
    }
}
