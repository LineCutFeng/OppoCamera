package com.oplus.gallery.videoeditorpage.video.business.adjust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AdjustUIBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT_DATA", "RESTORE_AUTO_ADJUST_BUTTON", "UPDATE_SEEK_BAR", "UPDATE_ITEM_VIEW", "UPDATE_ALL_VIEW", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AdjustBeanId extends Enum<AdjustBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdjustBeanId[] $VALUES;
    public static final AdjustBeanId NONE = new AdjustBeanId("NONE", 0);
    public static final AdjustBeanId INIT_DATA = new AdjustBeanId("INIT_DATA", 1);
    public static final AdjustBeanId RESTORE_AUTO_ADJUST_BUTTON = new AdjustBeanId("RESTORE_AUTO_ADJUST_BUTTON", 2);
    public static final AdjustBeanId UPDATE_SEEK_BAR = new AdjustBeanId("UPDATE_SEEK_BAR", 3);
    public static final AdjustBeanId UPDATE_ITEM_VIEW = new AdjustBeanId("UPDATE_ITEM_VIEW", 4);
    public static final AdjustBeanId UPDATE_ALL_VIEW = new AdjustBeanId("UPDATE_ALL_VIEW", 5);

    private static final /* synthetic */ AdjustBeanId[] $values() {
        return new AdjustBeanId[]{NONE, INIT_DATA, RESTORE_AUTO_ADJUST_BUTTON, UPDATE_SEEK_BAR, UPDATE_ITEM_VIEW, UPDATE_ALL_VIEW};
    }

    static {
        AdjustBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AdjustBeanId(String str, int i) {
    }

    public static EnumEntries<AdjustBeanId> getEntries() {
        return $ENTRIES;
    }

    public static AdjustBeanId valueOf(String str) {
        return (AdjustBeanId) Enum.valueOf(AdjustBeanId.class, str);
    }

    public static AdjustBeanId[] values() {
        return (AdjustBeanId[]) $VALUES.clone();
    }
}
