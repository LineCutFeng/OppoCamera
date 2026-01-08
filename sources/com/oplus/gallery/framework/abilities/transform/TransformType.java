package com.oplus.gallery.framework.abilities.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/transform/TransformType;", "", "(Ljava/lang/String;I)V", "HEIF", "HDR_VIDEO", "OLIVE", "VIDEO", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformType extends Enum<TransformType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformType[] $VALUES;
    public static final TransformType HEIF = new TransformType("HEIF", 0);
    public static final TransformType HDR_VIDEO = new TransformType("HDR_VIDEO", 1);
    public static final TransformType OLIVE = new TransformType("OLIVE", 2);
    public static final TransformType VIDEO = new TransformType("VIDEO", 3);

    private static final /* synthetic */ TransformType[] $values() {
        return new TransformType[]{HEIF, HDR_VIDEO, OLIVE, VIDEO};
    }

    static {
        TransformType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformType(String str, int i) {
    }

    public static EnumEntries<TransformType> getEntries() {
        return $ENTRIES;
    }

    public static TransformType valueOf(String str) {
        return (TransformType) Enum.valueOf(TransformType.class, str);
    }

    public static TransformType[] values() {
        return (TransformType[]) $VALUES.clone();
    }
}
