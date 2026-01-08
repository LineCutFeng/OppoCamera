package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/EditAction;", "", "(Ljava/lang/String;I)V", "CHANGE_LOGO", "CHANGE_LOGO_REMOTE", "CHANGE_BACKGROUND", "CHANGE_TEXT_SOURCE", "CHANGE_LOGO_VISIBILITY", "CHANGE_COMPOSITE_POSITION", "CHANGE_COMPOSITE_TEXT_SIZE", "CHANGE_COLOR_CRAD", "CHANGE_BITMAP_COLORS", "CHANGE_TEXT_COLORS", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EditAction extends Enum<EditAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditAction[] $VALUES;
    public static final EditAction CHANGE_LOGO = new EditAction("CHANGE_LOGO", 0);
    public static final EditAction CHANGE_LOGO_REMOTE = new EditAction("CHANGE_LOGO_REMOTE", 1);
    public static final EditAction CHANGE_BACKGROUND = new EditAction("CHANGE_BACKGROUND", 2);
    public static final EditAction CHANGE_TEXT_SOURCE = new EditAction("CHANGE_TEXT_SOURCE", 3);
    public static final EditAction CHANGE_LOGO_VISIBILITY = new EditAction("CHANGE_LOGO_VISIBILITY", 4);
    public static final EditAction CHANGE_COMPOSITE_POSITION = new EditAction("CHANGE_COMPOSITE_POSITION", 5);
    public static final EditAction CHANGE_COMPOSITE_TEXT_SIZE = new EditAction("CHANGE_COMPOSITE_TEXT_SIZE", 6);
    public static final EditAction CHANGE_COLOR_CRAD = new EditAction("CHANGE_COLOR_CRAD", 7);
    public static final EditAction CHANGE_BITMAP_COLORS = new EditAction("CHANGE_BITMAP_COLORS", 8);
    public static final EditAction CHANGE_TEXT_COLORS = new EditAction("CHANGE_TEXT_COLORS", 9);

    private static final /* synthetic */ EditAction[] $values() {
        return new EditAction[]{CHANGE_LOGO, CHANGE_LOGO_REMOTE, CHANGE_BACKGROUND, CHANGE_TEXT_SOURCE, CHANGE_LOGO_VISIBILITY, CHANGE_COMPOSITE_POSITION, CHANGE_COMPOSITE_TEXT_SIZE, CHANGE_COLOR_CRAD, CHANGE_BITMAP_COLORS, CHANGE_TEXT_COLORS};
    }

    static {
        EditAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditAction(String str, int i) {
    }

    public static EnumEntries<EditAction> getEntries() {
        return $ENTRIES;
    }

    public static EditAction valueOf(String str) {
        return (EditAction) Enum.valueOf(EditAction.class, str);
    }

    public static EditAction[] values() {
        return (EditAction[]) $VALUES.clone();
    }
}
