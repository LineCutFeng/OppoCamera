package com.oplus.gallery.framework.abilities.caching;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StorageQuality.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/caching/StorageQuality;", "", "(Ljava/lang/String;I)V", "LOSSLESS", "HIGH_QUALITY", "MIDDLE_QUALITY", "LOW_QUALITY", "NOT_CARE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class StorageQuality extends Enum<StorageQuality> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StorageQuality[] $VALUES;
    public static final StorageQuality LOSSLESS = new StorageQuality("LOSSLESS", 0);
    public static final StorageQuality HIGH_QUALITY = new StorageQuality("HIGH_QUALITY", 1);
    public static final StorageQuality MIDDLE_QUALITY = new StorageQuality("MIDDLE_QUALITY", 2);
    public static final StorageQuality LOW_QUALITY = new StorageQuality("LOW_QUALITY", 3);
    public static final StorageQuality NOT_CARE = new StorageQuality("NOT_CARE", 4);

    private static final /* synthetic */ StorageQuality[] $values() {
        return new StorageQuality[]{LOSSLESS, HIGH_QUALITY, MIDDLE_QUALITY, LOW_QUALITY, NOT_CARE};
    }

    static {
        StorageQuality[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StorageQuality(String str, int i) {
    }

    public static EnumEntries<StorageQuality> getEntries() {
        return $ENTRIES;
    }

    public static StorageQuality valueOf(String str) {
        return (StorageQuality) Enum.valueOf(StorageQuality.class, str);
    }

    public static StorageQuality[] values() {
        return (StorageQuality[]) $VALUES.clone();
    }
}
