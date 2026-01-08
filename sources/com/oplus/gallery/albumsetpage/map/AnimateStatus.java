package com.oplus.gallery.albumsetpage.map;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IAnimatorStateGetter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/map/AnimateStatus;", "", "(Ljava/lang/String;I)V", "ANIMATE", "IDLE", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AnimateStatus extends Enum<AnimateStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimateStatus[] $VALUES;
    public static final AnimateStatus ANIMATE = new AnimateStatus("ANIMATE", 0);
    public static final AnimateStatus IDLE = new AnimateStatus("IDLE", 1);

    private static final /* synthetic */ AnimateStatus[] $values() {
        return new AnimateStatus[]{ANIMATE, IDLE};
    }

    static {
        AnimateStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimateStatus(String str, int i) {
    }

    public static EnumEntries<AnimateStatus> getEntries() {
        return $ENTRIES;
    }

    public static AnimateStatus valueOf(String str) {
        return (AnimateStatus) Enum.valueOf(AnimateStatus.class, str);
    }

    public static AnimateStatus[] values() {
        return (AnimateStatus[]) $VALUES.clone();
    }
}
