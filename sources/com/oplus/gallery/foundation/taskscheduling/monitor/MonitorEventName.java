package com.oplus.gallery.foundation.taskscheduling.monitor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MonitorEvent.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/taskscheduling/monitor/MonitorEventName;", "", "(Ljava/lang/String;I)V", "MEMORY", "libtaskscheduling_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class MonitorEventName extends Enum<MonitorEventName> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MonitorEventName[] $VALUES;
    public static final MonitorEventName MEMORY = new MonitorEventName("MEMORY", 0);

    private static final /* synthetic */ MonitorEventName[] $values() {
        return new MonitorEventName[]{MEMORY};
    }

    static {
        MonitorEventName[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MonitorEventName(String str, int i) {
    }

    public static EnumEntries<MonitorEventName> getEntries() {
        return $ENTRIES;
    }

    public static MonitorEventName valueOf(String str) {
        return (MonitorEventName) Enum.valueOf(MonitorEventName.class, str);
    }

    public static MonitorEventName[] values() {
        return (MonitorEventName[]) $VALUES.clone();
    }
}
