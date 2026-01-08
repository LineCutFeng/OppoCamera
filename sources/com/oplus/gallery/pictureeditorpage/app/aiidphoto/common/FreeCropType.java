package com.oplus.gallery.pictureeditorpage.app.aiidphoto.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CropConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/FreeCropType;", "", "(Ljava/lang/String;I)V", "FREE_SIZE_PX", "FREE_SIZE_MM", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FreeCropType extends Enum<FreeCropType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FreeCropType[] $VALUES;
    public static final FreeCropType FREE_SIZE_PX = new FreeCropType("FREE_SIZE_PX", 0);
    public static final FreeCropType FREE_SIZE_MM = new FreeCropType("FREE_SIZE_MM", 1);

    private static final /* synthetic */ FreeCropType[] $values() {
        return new FreeCropType[]{FREE_SIZE_PX, FREE_SIZE_MM};
    }

    static {
        FreeCropType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FreeCropType(String str, int i) {
    }

    public static EnumEntries<FreeCropType> getEntries() {
        return $ENTRIES;
    }

    public static FreeCropType valueOf(String str) {
        return (FreeCropType) Enum.valueOf(FreeCropType.class, str);
    }

    public static FreeCropType[] values() {
        return (FreeCropType[]) $VALUES.clone();
    }
}
