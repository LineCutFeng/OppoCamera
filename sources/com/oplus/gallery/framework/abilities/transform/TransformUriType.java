package com.oplus.gallery.framework.abilities.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/transform/TransformUriType;", "", "(Ljava/lang/String;I)V", "MEDIA_URI", "OPEN_URI", "FILE_URI", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformUriType extends Enum<TransformUriType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformUriType[] $VALUES;
    public static final TransformUriType MEDIA_URI = new TransformUriType("MEDIA_URI", 0);
    public static final TransformUriType OPEN_URI = new TransformUriType("OPEN_URI", 1);
    public static final TransformUriType FILE_URI = new TransformUriType("FILE_URI", 2);

    private static final /* synthetic */ TransformUriType[] $values() {
        return new TransformUriType[]{MEDIA_URI, OPEN_URI, FILE_URI};
    }

    static {
        TransformUriType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformUriType(String str, int i) {
    }

    public static EnumEntries<TransformUriType> getEntries() {
        return $ENTRIES;
    }

    public static TransformUriType valueOf(String str) {
        return (TransformUriType) Enum.valueOf(TransformUriType.class, str);
    }

    public static TransformUriType[] values() {
        return (TransformUriType[]) $VALUES.clone();
    }
}
