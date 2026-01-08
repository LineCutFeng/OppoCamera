package com.oplus.gallery.pictureeditorpage.app.aiidphoto.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CropConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/CropType;", "", "(Ljava/lang/String;I)V", "FIXED_SIZE", "FREE_SIZE", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CropType extends Enum<CropType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CropType[] $VALUES;
    public static final CropType FIXED_SIZE = new CropType("FIXED_SIZE", 0);
    public static final CropType FREE_SIZE = new CropType("FREE_SIZE", 1);

    private static final /* synthetic */ CropType[] $values() {
        return new CropType[]{FIXED_SIZE, FREE_SIZE};
    }

    static {
        CropType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CropType(String str, int i) {
    }

    public static EnumEntries<CropType> getEntries() {
        return $ENTRIES;
    }

    public static CropType valueOf(String str) {
        return (CropType) Enum.valueOf(CropType.class, str);
    }

    public static CropType[] values() {
        return (CropType[]) $VALUES.clone();
    }
}
