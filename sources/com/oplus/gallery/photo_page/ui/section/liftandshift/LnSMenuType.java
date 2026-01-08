package com.oplus.gallery.photo_page.ui.section.liftandshift;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LnSActionMenu.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/liftandshift/LnSMenuType;", "", "(Ljava/lang/String;I)V", "DEFAULT_TYPE", "CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LnSMenuType extends Enum<LnSMenuType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LnSMenuType[] $VALUES;
    public static final LnSMenuType DEFAULT_TYPE = new LnSMenuType("DEFAULT_TYPE", 0);
    public static final LnSMenuType CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE = new LnSMenuType("CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE", 1);

    private static final /* synthetic */ LnSMenuType[] $values() {
        return new LnSMenuType[]{DEFAULT_TYPE, CUSTOM_STICKER_MULTI_LNS_RESULT_TYPE};
    }

    static {
        LnSMenuType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LnSMenuType(String str, int i) {
    }

    public static EnumEntries<LnSMenuType> getEntries() {
        return $ENTRIES;
    }

    public static LnSMenuType valueOf(String str) {
        return (LnSMenuType) Enum.valueOf(LnSMenuType.class, str);
    }

    public static LnSMenuType[] values() {
        return (LnSMenuType[]) $VALUES.clone();
    }
}
