package com.oplus.gallery.photoeditor.editingvvm.text;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TextUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/text/TextBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT_DATA", "BOLD_STATE", "IS_ADD_BG", "COLOR_INDEX", "FOCUS_CHANGED", "BITMAP_SINK_RECEIVE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TextBeanId extends Enum<TextBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextBeanId[] $VALUES;
    public static final TextBeanId NONE = new TextBeanId("NONE", 0);
    public static final TextBeanId INIT_DATA = new TextBeanId("INIT_DATA", 1);
    public static final TextBeanId BOLD_STATE = new TextBeanId("BOLD_STATE", 2);
    public static final TextBeanId IS_ADD_BG = new TextBeanId("IS_ADD_BG", 3);
    public static final TextBeanId COLOR_INDEX = new TextBeanId("COLOR_INDEX", 4);
    public static final TextBeanId FOCUS_CHANGED = new TextBeanId("FOCUS_CHANGED", 5);
    public static final TextBeanId BITMAP_SINK_RECEIVE = new TextBeanId("BITMAP_SINK_RECEIVE", 6);

    private static final /* synthetic */ TextBeanId[] $values() {
        return new TextBeanId[]{NONE, INIT_DATA, BOLD_STATE, IS_ADD_BG, COLOR_INDEX, FOCUS_CHANGED, BITMAP_SINK_RECEIVE};
    }

    static {
        TextBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TextBeanId(String str, int i) {
    }

    public static EnumEntries<TextBeanId> getEntries() {
        return $ENTRIES;
    }

    public static TextBeanId valueOf(String str) {
        return (TextBeanId) Enum.valueOf(TextBeanId.class, str);
    }

    public static TextBeanId[] values() {
        return (TextBeanId[]) $VALUES.clone();
    }
}
