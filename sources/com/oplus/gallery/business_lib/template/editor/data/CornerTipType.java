package com.oplus.gallery.business_lib.template.editor.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorMenuItemViewData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/data/CornerTipType;", "", "(Ljava/lang/String;I)V", "NONE", "BATE", "RESTRICT_WATERMARK", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CornerTipType extends Enum<CornerTipType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CornerTipType[] $VALUES;
    public static final CornerTipType NONE = new CornerTipType("NONE", 0);
    public static final CornerTipType BATE = new CornerTipType("BATE", 1);
    public static final CornerTipType RESTRICT_WATERMARK = new CornerTipType("RESTRICT_WATERMARK", 2);

    private static final /* synthetic */ CornerTipType[] $values() {
        return new CornerTipType[]{NONE, BATE, RESTRICT_WATERMARK};
    }

    static {
        CornerTipType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CornerTipType(String str, int i) {
    }

    public static EnumEntries<CornerTipType> getEntries() {
        return $ENTRIES;
    }

    public static CornerTipType valueOf(String str) {
        return (CornerTipType) Enum.valueOf(CornerTipType.class, str);
    }

    public static CornerTipType[] values() {
        return (CornerTipType[]) $VALUES.clone();
    }
}
