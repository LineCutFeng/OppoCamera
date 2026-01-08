package com.oplus.gallery.foundation.gstartup.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TaskPriority.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/gstartup/task/ExecutePriority;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "DEFAULT", "HIGH", "LOW", "libgstartup_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ExecutePriority extends Enum<ExecutePriority> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExecutePriority[] $VALUES;
    public static final ExecutePriority DEFAULT = new ExecutePriority("DEFAULT", 0, 0);
    public static final ExecutePriority HIGH = new ExecutePriority("HIGH", 1, -10);
    public static final ExecutePriority LOW = new ExecutePriority("LOW", 2, 10);
    private final int value;

    private static final /* synthetic */ ExecutePriority[] $values() {
        return new ExecutePriority[]{DEFAULT, HIGH, LOW};
    }

    static {
        ExecutePriority[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExecutePriority(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<ExecutePriority> getEntries() {
        return $ENTRIES;
    }

    public static ExecutePriority valueOf(String str) {
        return (ExecutePriority) Enum.valueOf(ExecutePriority.class, str);
    }

    public static ExecutePriority[] values() {
        return (ExecutePriority[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
