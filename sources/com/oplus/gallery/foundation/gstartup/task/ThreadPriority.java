package com.oplus.gallery.foundation.gstartup.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TaskPriority.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/gstartup/task/ThreadPriority;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "DEFAULT", "HIGH", "LOW", "libgstartup_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ThreadPriority extends Enum<ThreadPriority> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThreadPriority[] $VALUES;
    public static final ThreadPriority DEFAULT = new ThreadPriority("DEFAULT", 0, 0);
    public static final ThreadPriority HIGH = new ThreadPriority("HIGH", 1, -2);
    public static final ThreadPriority LOW = new ThreadPriority("LOW", 2, 10);
    private final int value;

    private static final /* synthetic */ ThreadPriority[] $values() {
        return new ThreadPriority[]{DEFAULT, HIGH, LOW};
    }

    static {
        ThreadPriority[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ThreadPriority(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<ThreadPriority> getEntries() {
        return $ENTRIES;
    }

    public static ThreadPriority valueOf(String str) {
        return (ThreadPriority) Enum.valueOf(ThreadPriority.class, str);
    }

    public static ThreadPriority[] values() {
        return (ThreadPriority[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
