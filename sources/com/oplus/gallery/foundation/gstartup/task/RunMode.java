package com.oplus.gallery.foundation.gstartup.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RunMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/gstartup/task/RunMode;", "", "(Ljava/lang/String;I)V", "IMMEDIATELY", "MAIN", "EXECUTOR", "libgstartup_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RunMode extends Enum<RunMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RunMode[] $VALUES;
    public static final RunMode IMMEDIATELY = new RunMode("IMMEDIATELY", 0);
    public static final RunMode MAIN = new RunMode("MAIN", 1);
    public static final RunMode EXECUTOR = new RunMode("EXECUTOR", 2);

    private static final /* synthetic */ RunMode[] $values() {
        return new RunMode[]{IMMEDIATELY, MAIN, EXECUTOR};
    }

    static {
        RunMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RunMode(String str, int i) {
    }

    public static EnumEntries<RunMode> getEntries() {
        return $ENTRIES;
    }

    public static RunMode valueOf(String str) {
        return (RunMode) Enum.valueOf(RunMode.class, str);
    }

    public static RunMode[] values() {
        return (RunMode[]) $VALUES.clone();
    }
}
