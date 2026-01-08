package com.oplus.gallery.business_lib.cloudsync;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EntryPoint.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/EntryPoint;", "", "(Ljava/lang/String;I)V", "BANNER", "SETTINGS", "EMPTY_PAGE", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class EntryPoint extends Enum<EntryPoint> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EntryPoint[] $VALUES;
    public static final EntryPoint BANNER = new EntryPoint("BANNER", 0);
    public static final EntryPoint SETTINGS = new EntryPoint("SETTINGS", 1);
    public static final EntryPoint EMPTY_PAGE = new EntryPoint("EMPTY_PAGE", 2);

    private static final /* synthetic */ EntryPoint[] $values() {
        return new EntryPoint[]{BANNER, SETTINGS, EMPTY_PAGE};
    }

    static {
        EntryPoint[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EntryPoint(String str, int i) {
    }

    public static EnumEntries<EntryPoint> getEntries() {
        return $ENTRIES;
    }

    public static EntryPoint valueOf(String str) {
        return (EntryPoint) Enum.valueOf(EntryPoint.class, str);
    }

    public static EntryPoint[] values() {
        return (EntryPoint[]) $VALUES.clone();
    }
}
