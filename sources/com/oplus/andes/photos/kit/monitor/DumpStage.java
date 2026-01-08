package com.oplus.andes.photos.kit.monitor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AutoTestDump.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/andes/photos/kit/monitor/DumpStage;", "", "(Ljava/lang/String;I)V", "RETRIEVE", "SOFT_FILTER", "FILTER", "COMPOSITE", "libsearch_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DumpStage extends Enum<DumpStage> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DumpStage[] $VALUES;
    public static final DumpStage RETRIEVE = new DumpStage("RETRIEVE", 0);
    public static final DumpStage SOFT_FILTER = new DumpStage("SOFT_FILTER", 1);
    public static final DumpStage FILTER = new DumpStage("FILTER", 2);
    public static final DumpStage COMPOSITE = new DumpStage("COMPOSITE", 3);

    private static final /* synthetic */ DumpStage[] $values() {
        return new DumpStage[]{RETRIEVE, SOFT_FILTER, FILTER, COMPOSITE};
    }

    static {
        DumpStage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DumpStage(String str, int i) {
    }

    public static EnumEntries<DumpStage> getEntries() {
        return $ENTRIES;
    }

    public static DumpStage valueOf(String str) {
        return (DumpStage) Enum.valueOf(DumpStage.class, str);
    }

    public static DumpStage[] values() {
        return (DumpStage[]) $VALUES.clone();
    }
}
