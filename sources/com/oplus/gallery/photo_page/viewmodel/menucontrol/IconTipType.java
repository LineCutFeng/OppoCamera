package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoMenuDefinition.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/menucontrol/IconTipType;", "", "(Ljava/lang/String;I)V", "RESTRICT_WATERMARK", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class IconTipType extends Enum<IconTipType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IconTipType[] $VALUES;
    public static final IconTipType RESTRICT_WATERMARK = new IconTipType("RESTRICT_WATERMARK", 0);

    private static final /* synthetic */ IconTipType[] $values() {
        return new IconTipType[]{RESTRICT_WATERMARK};
    }

    static {
        IconTipType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IconTipType(String str, int i) {
    }

    public static EnumEntries<IconTipType> getEntries() {
        return $ENTRIES;
    }

    public static IconTipType valueOf(String str) {
        return (IconTipType) Enum.valueOf(IconTipType.class, str);
    }

    public static IconTipType[] values() {
        return (IconTipType[]) $VALUES.clone();
    }
}
