package com.oplus.gallery.standard_lib.scheduler.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SessionLevel.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/standard_lib/scheduler/session/SessionLevel;", "", "(Ljava/lang/String;I)V", "CONTAINER_LEVEL", "NORMAL_LEVEL", "libtaskscheduling_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SessionLevel extends Enum<SessionLevel> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SessionLevel[] $VALUES;
    public static final SessionLevel CONTAINER_LEVEL = new SessionLevel("CONTAINER_LEVEL", 0);
    public static final SessionLevel NORMAL_LEVEL = new SessionLevel("NORMAL_LEVEL", 1);

    private static final /* synthetic */ SessionLevel[] $values() {
        return new SessionLevel[]{CONTAINER_LEVEL, NORMAL_LEVEL};
    }

    static {
        SessionLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SessionLevel(String str, int i) {
    }

    public static EnumEntries<SessionLevel> getEntries() {
        return $ENTRIES;
    }

    public static SessionLevel valueOf(String str) {
        return (SessionLevel) Enum.valueOf(SessionLevel.class, str);
    }

    public static SessionLevel[] values() {
        return (SessionLevel[]) $VALUES.clone();
    }
}
