package com.oplus.gallery.framework.editingability.pipeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LayerRequestHdrType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/LayerRequestHdrType;", "", "(Ljava/lang/String;I)V", "SDR", "LOCAL_HDR", "INDEPENDENT_ULTRA_HDR", "COMBINE_ULTRA_HDR", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LayerRequestHdrType extends Enum<LayerRequestHdrType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayerRequestHdrType[] $VALUES;
    public static final LayerRequestHdrType SDR = new LayerRequestHdrType("SDR", 0);
    public static final LayerRequestHdrType LOCAL_HDR = new LayerRequestHdrType("LOCAL_HDR", 1);
    public static final LayerRequestHdrType INDEPENDENT_ULTRA_HDR = new LayerRequestHdrType("INDEPENDENT_ULTRA_HDR", 2);
    public static final LayerRequestHdrType COMBINE_ULTRA_HDR = new LayerRequestHdrType("COMBINE_ULTRA_HDR", 3);

    private static final /* synthetic */ LayerRequestHdrType[] $values() {
        return new LayerRequestHdrType[]{SDR, LOCAL_HDR, INDEPENDENT_ULTRA_HDR, COMBINE_ULTRA_HDR};
    }

    static {
        LayerRequestHdrType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LayerRequestHdrType(String str, int i) {
    }

    public static EnumEntries<LayerRequestHdrType> getEntries() {
        return $ENTRIES;
    }

    public static LayerRequestHdrType valueOf(String str) {
        return (LayerRequestHdrType) Enum.valueOf(LayerRequestHdrType.class, str);
    }

    public static LayerRequestHdrType[] values() {
        return (LayerRequestHdrType[]) $VALUES.clone();
    }
}
