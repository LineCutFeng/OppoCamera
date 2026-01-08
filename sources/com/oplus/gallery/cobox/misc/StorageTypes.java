package com.oplus.gallery.cobox.misc;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Storages.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/misc/StorageTypes;", "", "(Ljava/lang/String;I)V", "PHONE_STORAGE", "SDCARD_STORAGE", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class StorageTypes extends Enum<StorageTypes> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StorageTypes[] $VALUES;
    public static final StorageTypes PHONE_STORAGE = new StorageTypes("PHONE_STORAGE", 0);
    public static final StorageTypes SDCARD_STORAGE = new StorageTypes("SDCARD_STORAGE", 1);

    private static final /* synthetic */ StorageTypes[] $values() {
        return new StorageTypes[]{PHONE_STORAGE, SDCARD_STORAGE};
    }

    static {
        StorageTypes[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StorageTypes(String str, int i) {
    }

    public static EnumEntries<StorageTypes> getEntries() {
        return $ENTRIES;
    }

    public static StorageTypes valueOf(String str) {
        return (StorageTypes) Enum.valueOf(StorageTypes.class, str);
    }

    public static StorageTypes[] values() {
        return (StorageTypes[]) $VALUES.clone();
    }
}
