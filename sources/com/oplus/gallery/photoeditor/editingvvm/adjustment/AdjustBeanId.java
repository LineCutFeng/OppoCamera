package com.oplus.gallery.photoeditor.editingvvm.adjustment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AdjustUIBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "RECOVER", "ALGO", "RESTORE_AUTO_ADJUST_BUTTON", "UPDATE_RULE_VIEW", "UPDATE_ADJUST_STATE_FROM_USER", "POST_UPDATE_ITEM_VIEW", "UPDATE_ITEM_VIEW", "RULE_SELECT_VALUE_CHANGED", "ADSORPTION_COMPLETE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AdjustBeanId extends Enum<AdjustBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdjustBeanId[] $VALUES;
    public static final AdjustBeanId NONE = new AdjustBeanId("NONE", 0);
    public static final AdjustBeanId RECOVER = new AdjustBeanId("RECOVER", 1);
    public static final AdjustBeanId ALGO = new AdjustBeanId("ALGO", 2);
    public static final AdjustBeanId RESTORE_AUTO_ADJUST_BUTTON = new AdjustBeanId("RESTORE_AUTO_ADJUST_BUTTON", 3);
    public static final AdjustBeanId UPDATE_RULE_VIEW = new AdjustBeanId("UPDATE_RULE_VIEW", 4);
    public static final AdjustBeanId UPDATE_ADJUST_STATE_FROM_USER = new AdjustBeanId("UPDATE_ADJUST_STATE_FROM_USER", 5);
    public static final AdjustBeanId POST_UPDATE_ITEM_VIEW = new AdjustBeanId("POST_UPDATE_ITEM_VIEW", 6);
    public static final AdjustBeanId UPDATE_ITEM_VIEW = new AdjustBeanId("UPDATE_ITEM_VIEW", 7);
    public static final AdjustBeanId RULE_SELECT_VALUE_CHANGED = new AdjustBeanId("RULE_SELECT_VALUE_CHANGED", 8);
    public static final AdjustBeanId ADSORPTION_COMPLETE = new AdjustBeanId("ADSORPTION_COMPLETE", 9);

    private static final /* synthetic */ AdjustBeanId[] $values() {
        return new AdjustBeanId[]{NONE, RECOVER, ALGO, RESTORE_AUTO_ADJUST_BUTTON, UPDATE_RULE_VIEW, UPDATE_ADJUST_STATE_FROM_USER, POST_UPDATE_ITEM_VIEW, UPDATE_ITEM_VIEW, RULE_SELECT_VALUE_CHANGED, ADSORPTION_COMPLETE};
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
