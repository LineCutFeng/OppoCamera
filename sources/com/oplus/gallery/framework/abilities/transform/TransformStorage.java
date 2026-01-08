package com.oplus.gallery.framework.abilities.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/transform/TransformStorage;", "", "(Ljava/lang/String;I)V", "APP_PRIV_CACHE", "PUBLIC_DIR", "HIDDEN_DIR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformStorage extends Enum<TransformStorage> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformStorage[] $VALUES;
    public static final TransformStorage APP_PRIV_CACHE = new TransformStorage("APP_PRIV_CACHE", 0);
    public static final TransformStorage PUBLIC_DIR = new TransformStorage("PUBLIC_DIR", 1);
    public static final TransformStorage HIDDEN_DIR = new TransformStorage("HIDDEN_DIR", 2);

    private static final /* synthetic */ TransformStorage[] $values() {
        return new TransformStorage[]{APP_PRIV_CACHE, PUBLIC_DIR, HIDDEN_DIR};
    }

    static {
        TransformStorage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformStorage(String str, int i) {
    }

    public static EnumEntries<TransformStorage> getEntries() {
        return $ENTRIES;
    }

    public static TransformStorage valueOf(String str) {
        return (TransformStorage) Enum.valueOf(TransformStorage.class, str);
    }

    public static TransformStorage[] values() {
        return (TransformStorage[]) $VALUES.clone();
    }
}
