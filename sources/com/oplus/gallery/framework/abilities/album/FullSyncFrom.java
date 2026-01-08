package com.oplus.gallery.framework.abilities.album;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AlbumSetSyncManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/album/FullSyncFrom;", "", "(Ljava/lang/String;I)V", "FROM_SCAN", "FROM_ALBUM", "FROM_LAUNCH_APP", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FullSyncFrom extends Enum<FullSyncFrom> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FullSyncFrom[] $VALUES;
    public static final FullSyncFrom FROM_SCAN = new FullSyncFrom("FROM_SCAN", 0);
    public static final FullSyncFrom FROM_ALBUM = new FullSyncFrom("FROM_ALBUM", 1);
    public static final FullSyncFrom FROM_LAUNCH_APP = new FullSyncFrom("FROM_LAUNCH_APP", 2);

    private static final /* synthetic */ FullSyncFrom[] $values() {
        return new FullSyncFrom[]{FROM_SCAN, FROM_ALBUM, FROM_LAUNCH_APP};
    }

    static {
        FullSyncFrom[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FullSyncFrom(String str, int i) {
    }

    public static EnumEntries<FullSyncFrom> getEntries() {
        return $ENTRIES;
    }

    public static FullSyncFrom valueOf(String str) {
        return (FullSyncFrom) Enum.valueOf(FullSyncFrom.class, str);
    }

    public static FullSyncFrom[] values() {
        return (FullSyncFrom[]) $VALUES.clone();
    }
}
