package com.oplus.gallery.framework.abilities.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/transform/TransformMode;", "", "storage", "Lcom/oplus/gallery/framework/abilities/transform/TransformStorage;", "uriType", "Lcom/oplus/gallery/framework/abilities/transform/TransformUriType;", "(Ljava/lang/String;ILcom/oplus/gallery/framework/abilities/transform/TransformStorage;Lcom/oplus/gallery/framework/abilities/transform/TransformUriType;)V", "getStorage", "()Lcom/oplus/gallery/framework/abilities/transform/TransformStorage;", "getUriType", "()Lcom/oplus/gallery/framework/abilities/transform/TransformUriType;", "APP_CACHE", "HIDDEN_DIR_MEDIA", "HIDDEN_DIR_OPEN", "PUBLIC_DIR_MEDIA", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformMode extends Enum<TransformMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformMode[] $VALUES;
    public static final TransformMode APP_CACHE = new TransformMode("APP_CACHE", 0, TransformStorage.APP_PRIV_CACHE, TransformUriType.FILE_URI);
    public static final TransformMode HIDDEN_DIR_MEDIA;
    public static final TransformMode HIDDEN_DIR_OPEN;
    public static final TransformMode PUBLIC_DIR_MEDIA;
    private final TransformStorage storage;
    private final TransformUriType uriType;

    private static final /* synthetic */ TransformMode[] $values() {
        return new TransformMode[]{APP_CACHE, HIDDEN_DIR_MEDIA, HIDDEN_DIR_OPEN, PUBLIC_DIR_MEDIA};
    }

    static {
        TransformStorage transformStorage = TransformStorage.HIDDEN_DIR;
        TransformUriType transformUriType = TransformUriType.MEDIA_URI;
        HIDDEN_DIR_MEDIA = new TransformMode("HIDDEN_DIR_MEDIA", 1, transformStorage, transformUriType);
        HIDDEN_DIR_OPEN = new TransformMode("HIDDEN_DIR_OPEN", 2, transformStorage, TransformUriType.OPEN_URI);
        PUBLIC_DIR_MEDIA = new TransformMode("PUBLIC_DIR_MEDIA", 3, TransformStorage.PUBLIC_DIR, transformUriType);
        TransformMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformMode(String str, int i, TransformStorage transformStorage, TransformUriType transformUriType) {
        this.storage = transformStorage;
        this.uriType = transformUriType;
    }

    public static EnumEntries<TransformMode> getEntries() {
        return $ENTRIES;
    }

    public static TransformMode valueOf(String str) {
        return (TransformMode) Enum.valueOf(TransformMode.class, str);
    }

    public static TransformMode[] values() {
        return (TransformMode[]) $VALUES.clone();
    }

    public final TransformStorage getStorage() {
        return this.storage;
    }

    public final TransformUriType getUriType() {
        return this.uriType;
    }
}
