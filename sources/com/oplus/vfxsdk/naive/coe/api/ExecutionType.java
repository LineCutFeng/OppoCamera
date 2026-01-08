package com.oplus.vfxsdk.naive.coe.api;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ITask.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/api/ExecutionType;", "", "(Ljava/lang/String;I)V", "Deferred", "Immediate", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExecutionType extends Enum<ExecutionType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExecutionType[] $VALUES;
    public static final ExecutionType Deferred = new ExecutionType("Deferred", 0);
    public static final ExecutionType Immediate = new ExecutionType("Immediate", 1);

    private static final /* synthetic */ ExecutionType[] $values() {
        return new ExecutionType[]{Deferred, Immediate};
    }

    static {
        ExecutionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExecutionType(String str, int i) {
    }

    public static EnumEntries<ExecutionType> getEntries() {
        return $ENTRIES;
    }

    public static ExecutionType valueOf(String str) {
        return (ExecutionType) Enum.valueOf(ExecutionType.class, str);
    }

    public static ExecutionType[] values() {
        return (ExecutionType[]) $VALUES.clone();
    }
}
