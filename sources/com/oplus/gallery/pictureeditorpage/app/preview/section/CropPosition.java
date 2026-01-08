package com.oplus.gallery.pictureeditorpage.app.preview.section;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewHdrImageSection.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/CropPosition;", "", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "BOTTOM", "TOP", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CropPosition extends Enum<CropPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CropPosition[] $VALUES;
    public static final CropPosition LEFT = new CropPosition("LEFT", 0);
    public static final CropPosition RIGHT = new CropPosition("RIGHT", 1);
    public static final CropPosition BOTTOM = new CropPosition("BOTTOM", 2);
    public static final CropPosition TOP = new CropPosition("TOP", 3);

    private static final /* synthetic */ CropPosition[] $values() {
        return new CropPosition[]{LEFT, RIGHT, BOTTOM, TOP};
    }

    static {
        CropPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CropPosition(String str, int i) {
    }

    public static EnumEntries<CropPosition> getEntries() {
        return $ENTRIES;
    }

    public static CropPosition valueOf(String str) {
        return (CropPosition) Enum.valueOf(CropPosition.class, str);
    }

    public static CropPosition[] values() {
        return (CropPosition[]) $VALUES.clone();
    }
}
