package com.oplus.gallery.cobox.hdr;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxHdrTransformFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cobox/hdr/HdrTransformType;", "", "(Ljava/lang/String;I)V", "GPU", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HdrTransformType extends Enum<HdrTransformType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HdrTransformType[] $VALUES;
    public static final HdrTransformType GPU = new HdrTransformType("GPU", 0);

    private static final /* synthetic */ HdrTransformType[] $values() {
        return new HdrTransformType[]{GPU};
    }

    static {
        HdrTransformType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HdrTransformType(String str, int i) {
    }

    public static EnumEntries<HdrTransformType> getEntries() {
        return $ENTRIES;
    }

    public static HdrTransformType valueOf(String str) {
        return (HdrTransformType) Enum.valueOf(HdrTransformType.class, str);
    }

    public static HdrTransformType[] values() {
        return (HdrTransformType[]) $VALUES.clone();
    }
}
