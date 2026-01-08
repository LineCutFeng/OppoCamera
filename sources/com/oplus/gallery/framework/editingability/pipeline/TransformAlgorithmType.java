package com.oplus.gallery.framework.editingability.pipeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LayerRequestHdrType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/TransformAlgorithmType;", "", "(Ljava/lang/String;I)V", "HDR_LINEAR_TRANSFORM", "HDR_2_SDR", "HDR_SINGLE_GAIN_MAP", "NONE", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformAlgorithmType extends Enum<TransformAlgorithmType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformAlgorithmType[] $VALUES;
    public static final TransformAlgorithmType HDR_LINEAR_TRANSFORM = new TransformAlgorithmType("HDR_LINEAR_TRANSFORM", 0);
    public static final TransformAlgorithmType HDR_2_SDR = new TransformAlgorithmType("HDR_2_SDR", 1);
    public static final TransformAlgorithmType HDR_SINGLE_GAIN_MAP = new TransformAlgorithmType("HDR_SINGLE_GAIN_MAP", 2);
    public static final TransformAlgorithmType NONE = new TransformAlgorithmType("NONE", 3);

    private static final /* synthetic */ TransformAlgorithmType[] $values() {
        return new TransformAlgorithmType[]{HDR_LINEAR_TRANSFORM, HDR_2_SDR, HDR_SINGLE_GAIN_MAP, NONE};
    }

    static {
        TransformAlgorithmType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformAlgorithmType(String str, int i) {
    }

    public static EnumEntries<TransformAlgorithmType> getEntries() {
        return $ENTRIES;
    }

    public static TransformAlgorithmType valueOf(String str) {
        return (TransformAlgorithmType) Enum.valueOf(TransformAlgorithmType.class, str);
    }

    public static TransformAlgorithmType[] values() {
        return (TransformAlgorithmType[]) $VALUES.clone();
    }
}
