package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RunningTask implements Comparable<RunningTask> {
    public static final Companion Companion = new Companion(null);
    private final Node node;
    private final int nodeIndex;
    private final int priority;
    private final Task task;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RunningTask toRunningTask(Task task) {
            Intrinsics.checkNotNullParameter(task, "<this>");
            Node node = (Node) CollectionsKt.firstOrNull((List<? extends Object>) task.getNodes());
            if (node != null) {
                return new RunningTask(task, node, 0, null);
            }
            return null;
        }
    }

    private RunningTask(Task task, Node node, int i) {
        this.task = task;
        this.node = node;
        this.nodeIndex = i;
        this.priority = node.getPriority();
    }

    public int compareTo(RunningTask runningTask) {
        Intrinsics.checkNotNullParameter(runningTask, "other");
        int compare = Intrinsics.compare(this.priority, runningTask.priority);
        return compare != 0 ? compare : Intrinsics.compare(this.task.getSequenceId(), runningTask.task.getSequenceId());
    }

    public final Node getNode() {
        return this.node;
    }

    public final Task getTask() {
        return this.task;
    }

    public final RunningTask next() {
        Node node = (Node) CollectionsKt.getOrNull(this.task.getNodes(), this.nodeIndex + 1);
        if (node != null) {
            return new RunningTask(this.task, node, this.nodeIndex + 1);
        }
        return null;
    }

    public /* synthetic */ RunningTask(Task task, Node node, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(task, node, i);
    }
}
