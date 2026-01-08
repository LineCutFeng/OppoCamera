package com.oplus.gallery.framework.abilities.album;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AlbumSetSyncManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/album/MigrateStatus;", "", "(Ljava/lang/String;I)V", "START", "MIGRATING", "FINISHED", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class MigrateStatus extends Enum<MigrateStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MigrateStatus[] $VALUES;
    public static final MigrateStatus START = new MigrateStatus("START", 0);
    public static final MigrateStatus MIGRATING = new MigrateStatus("MIGRATING", 1);
    public static final MigrateStatus FINISHED = new MigrateStatus("FINISHED", 2);

    private static final /* synthetic */ MigrateStatus[] $values() {
        return new MigrateStatus[]{START, MIGRATING, FINISHED};
    }

    static {
        MigrateStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MigrateStatus(String str, int i) {
    }

    public static EnumEntries<MigrateStatus> getEntries() {
        return $ENTRIES;
    }

    public static MigrateStatus valueOf(String str) {
        return (MigrateStatus) Enum.valueOf(MigrateStatus.class, str);
    }

    public static MigrateStatus[] values() {
        return (MigrateStatus[]) $VALUES.clone();
    }
}
