package com.oplus.gallery.photoeditor.editingvvm.doodle;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DoodleUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "ANIMATE_UPDATED", "INIT", "REFRESH_PAINT_VIEW", "REFRESH_DATA", "REFRESH_PAINT_VIEW_SCALE_DATA", "CHANGE_UI_CONFIG", "UPDATE_DOODLE_CANVAS_BITMAP", "OPERATING_REDO", "OPERATING_UNDO", "GENERATE_BITMAP", "RENDER_END", "START_INIT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DoodleBeanId extends Enum<DoodleBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DoodleBeanId[] $VALUES;
    public static final DoodleBeanId NONE = new DoodleBeanId("NONE", 0);
    public static final DoodleBeanId ANIMATE_UPDATED = new DoodleBeanId("ANIMATE_UPDATED", 1);
    public static final DoodleBeanId INIT = new DoodleBeanId("INIT", 2);
    public static final DoodleBeanId REFRESH_PAINT_VIEW = new DoodleBeanId("REFRESH_PAINT_VIEW", 3);
    public static final DoodleBeanId REFRESH_DATA = new DoodleBeanId("REFRESH_DATA", 4);
    public static final DoodleBeanId REFRESH_PAINT_VIEW_SCALE_DATA = new DoodleBeanId("REFRESH_PAINT_VIEW_SCALE_DATA", 5);
    public static final DoodleBeanId CHANGE_UI_CONFIG = new DoodleBeanId("CHANGE_UI_CONFIG", 6);
    public static final DoodleBeanId UPDATE_DOODLE_CANVAS_BITMAP = new DoodleBeanId("UPDATE_DOODLE_CANVAS_BITMAP", 7);
    public static final DoodleBeanId OPERATING_REDO = new DoodleBeanId("OPERATING_REDO", 8);
    public static final DoodleBeanId OPERATING_UNDO = new DoodleBeanId("OPERATING_UNDO", 9);
    public static final DoodleBeanId GENERATE_BITMAP = new DoodleBeanId("GENERATE_BITMAP", 10);
    public static final DoodleBeanId RENDER_END = new DoodleBeanId("RENDER_END", 11);
    public static final DoodleBeanId START_INIT = new DoodleBeanId("START_INIT", 12);

    private static final /* synthetic */ DoodleBeanId[] $values() {
        return new DoodleBeanId[]{NONE, ANIMATE_UPDATED, INIT, REFRESH_PAINT_VIEW, REFRESH_DATA, REFRESH_PAINT_VIEW_SCALE_DATA, CHANGE_UI_CONFIG, UPDATE_DOODLE_CANVAS_BITMAP, OPERATING_REDO, OPERATING_UNDO, GENERATE_BITMAP, RENDER_END, START_INIT};
    }

    static {
        DoodleBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DoodleBeanId(String str, int i) {
    }

    public static EnumEntries<DoodleBeanId> getEntries() {
        return $ENTRIES;
    }

    public static DoodleBeanId valueOf(String str) {
        return (DoodleBeanId) Enum.valueOf(DoodleBeanId.class, str);
    }

    public static DoodleBeanId[] values() {
        return (DoodleBeanId[]) $VALUES.clone();
    }
}
