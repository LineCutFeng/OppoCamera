package com.oplus.gallery.photoeditor.editingvvm.border;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BorderUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/border/BorderUiBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "INIT_DATA", "SWITCH_CAPTION", "CONFIRM", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BorderUiBeanId extends Enum<BorderUiBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BorderUiBeanId[] $VALUES;
    public static final BorderUiBeanId NONE = new BorderUiBeanId("NONE", 0);
    public static final BorderUiBeanId INIT_DATA = new BorderUiBeanId("INIT_DATA", 1);
    public static final BorderUiBeanId SWITCH_CAPTION = new BorderUiBeanId("SWITCH_CAPTION", 2);
    public static final BorderUiBeanId CONFIRM = new BorderUiBeanId("CONFIRM", 3);

    private static final /* synthetic */ BorderUiBeanId[] $values() {
        return new BorderUiBeanId[]{NONE, INIT_DATA, SWITCH_CAPTION, CONFIRM};
    }

    static {
        BorderUiBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BorderUiBeanId(String str, int i) {
    }

    public static EnumEntries<BorderUiBeanId> getEntries() {
        return $ENTRIES;
    }

    public static BorderUiBeanId valueOf(String str) {
        return (BorderUiBeanId) Enum.valueOf(BorderUiBeanId.class, str);
    }

    public static BorderUiBeanId[] values() {
        return (BorderUiBeanId[]) $VALUES.clone();
    }
}
