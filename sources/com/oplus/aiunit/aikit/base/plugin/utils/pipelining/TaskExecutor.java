package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

/* loaded from: classes6.dex */
public interface TaskExecutor extends AutoCloseable {
    void submit(Task task);
}
