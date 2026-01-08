package com.oplus.gallery.framework.abilities.mediadbsync.sync;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LegacyMatter.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/mediadbsync/sync/SyncOperation;", "", "(Ljava/lang/String;I)V", "INSERT", "UPDATE", "DELETE", "mediadbsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SyncOperation extends Enum<SyncOperation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SyncOperation[] $VALUES;
    public static final SyncOperation INSERT = new SyncOperation("INSERT", 0);
    public static final SyncOperation UPDATE = new SyncOperation("UPDATE", 1);
    public static final SyncOperation DELETE = new SyncOperation("DELETE", 2);

    private static final /* synthetic */ SyncOperation[] $values() {
        return new SyncOperation[]{INSERT, UPDATE, DELETE};
    }

    static {
        SyncOperation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SyncOperation(String str, int i) {
    }

    public static EnumEntries<SyncOperation> getEntries() {
        return $ENTRIES;
    }

    public static SyncOperation valueOf(String str) {
        return (SyncOperation) Enum.valueOf(SyncOperation.class, str);
    }

    public static SyncOperation[] values() {
        return (SyncOperation[]) $VALUES.clone();
    }
}
