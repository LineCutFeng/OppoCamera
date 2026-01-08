package com.oplus.gallery.framework.abilities.caching;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StorageType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/StorageType;", "", "(Ljava/lang/String;I)V", "MEMORY_ONLY", "DISK_ONLY", "MEMORY_AND_DISK", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class StorageType extends Enum<StorageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StorageType[] $VALUES;
    public static final StorageType MEMORY_ONLY = new StorageType("MEMORY_ONLY", 0);
    public static final StorageType DISK_ONLY = new StorageType("DISK_ONLY", 1);
    public static final StorageType MEMORY_AND_DISK = new StorageType("MEMORY_AND_DISK", 2);

    private static final /* synthetic */ StorageType[] $values() {
        return new StorageType[]{MEMORY_ONLY, DISK_ONLY, MEMORY_AND_DISK};
    }

    static {
        StorageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StorageType(String str, int i) {
    }

    public static EnumEntries<StorageType> getEntries() {
        return $ENTRIES;
    }

    public static StorageType valueOf(String str) {
        return (StorageType) Enum.valueOf(StorageType.class, str);
    }

    public static StorageType[] values() {
        return (StorageType[]) $VALUES.clone();
    }
}
