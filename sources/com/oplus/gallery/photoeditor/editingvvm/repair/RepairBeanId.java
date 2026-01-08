package com.oplus.gallery.photoeditor.editingvvm.repair;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RepairUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/repair/RepairBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT", "UPDATE_IMAGE_RECTF", "REFRESH_DRAWABLE", "REQUEST_CACHE", "REQUEST_NETWORK", "UPDATE_ANIMATION", "RESET", "SHOW_DIALOG", "REPAIR_STATUS", "START_REPAIR", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RepairBeanId extends Enum<RepairBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RepairBeanId[] $VALUES;
    public static final RepairBeanId NONE = new RepairBeanId("NONE", 0);
    public static final RepairBeanId INIT = new RepairBeanId("INIT", 1);
    public static final RepairBeanId UPDATE_IMAGE_RECTF = new RepairBeanId("UPDATE_IMAGE_RECTF", 2);
    public static final RepairBeanId REFRESH_DRAWABLE = new RepairBeanId("REFRESH_DRAWABLE", 3);
    public static final RepairBeanId REQUEST_CACHE = new RepairBeanId("REQUEST_CACHE", 4);
    public static final RepairBeanId REQUEST_NETWORK = new RepairBeanId("REQUEST_NETWORK", 5);
    public static final RepairBeanId UPDATE_ANIMATION = new RepairBeanId("UPDATE_ANIMATION", 6);
    public static final RepairBeanId RESET = new RepairBeanId("RESET", 7);
    public static final RepairBeanId SHOW_DIALOG = new RepairBeanId("SHOW_DIALOG", 8);
    public static final RepairBeanId REPAIR_STATUS = new RepairBeanId("REPAIR_STATUS", 9);
    public static final RepairBeanId START_REPAIR = new RepairBeanId("START_REPAIR", 10);

    private static final /* synthetic */ RepairBeanId[] $values() {
        return new RepairBeanId[]{NONE, INIT, UPDATE_IMAGE_RECTF, REFRESH_DRAWABLE, REQUEST_CACHE, REQUEST_NETWORK, UPDATE_ANIMATION, RESET, SHOW_DIALOG, REPAIR_STATUS, START_REPAIR};
    }

    static {
        RepairBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RepairBeanId(String str, int i) {
    }

    public static EnumEntries<RepairBeanId> getEntries() {
        return $ENTRIES;
    }

    public static RepairBeanId valueOf(String str) {
        return (RepairBeanId) Enum.valueOf(RepairBeanId.class, str);
    }

    public static RepairBeanId[] values() {
        return (RepairBeanId[]) $VALUES.clone();
    }
}
