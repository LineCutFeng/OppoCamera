package com.oplus.gallery.photoeditor.editingvvm.aigraffiti;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AIGraffitiUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aigraffiti/AIGraffitiBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "ANIMATE_UPDATED", "INIT", "REFRESH_PAINT_VIEW", "REFRESH_DATA", "REFRESH_PAINT_VIEW_SCALE_DATA", "CHANGE_UI_CONFIG", "UPDATE_DOODLE_CANVAS_BITMAP", "OPERATING_REDO", "OPERATING_UNDO", "GENERATE_BITMAP", "RENDER_END", "START_INIT", "ERROR", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AIGraffitiBeanId extends Enum<AIGraffitiBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIGraffitiBeanId[] $VALUES;
    public static final AIGraffitiBeanId NONE = new AIGraffitiBeanId("NONE", 0);
    public static final AIGraffitiBeanId ANIMATE_UPDATED = new AIGraffitiBeanId("ANIMATE_UPDATED", 1);
    public static final AIGraffitiBeanId INIT = new AIGraffitiBeanId("INIT", 2);
    public static final AIGraffitiBeanId REFRESH_PAINT_VIEW = new AIGraffitiBeanId("REFRESH_PAINT_VIEW", 3);
    public static final AIGraffitiBeanId REFRESH_DATA = new AIGraffitiBeanId("REFRESH_DATA", 4);
    public static final AIGraffitiBeanId REFRESH_PAINT_VIEW_SCALE_DATA = new AIGraffitiBeanId("REFRESH_PAINT_VIEW_SCALE_DATA", 5);
    public static final AIGraffitiBeanId CHANGE_UI_CONFIG = new AIGraffitiBeanId("CHANGE_UI_CONFIG", 6);
    public static final AIGraffitiBeanId UPDATE_DOODLE_CANVAS_BITMAP = new AIGraffitiBeanId("UPDATE_DOODLE_CANVAS_BITMAP", 7);
    public static final AIGraffitiBeanId OPERATING_REDO = new AIGraffitiBeanId("OPERATING_REDO", 8);
    public static final AIGraffitiBeanId OPERATING_UNDO = new AIGraffitiBeanId("OPERATING_UNDO", 9);
    public static final AIGraffitiBeanId GENERATE_BITMAP = new AIGraffitiBeanId("GENERATE_BITMAP", 10);
    public static final AIGraffitiBeanId RENDER_END = new AIGraffitiBeanId("RENDER_END", 11);
    public static final AIGraffitiBeanId START_INIT = new AIGraffitiBeanId("START_INIT", 12);
    public static final AIGraffitiBeanId ERROR = new AIGraffitiBeanId("ERROR", 13);

    private static final /* synthetic */ AIGraffitiBeanId[] $values() {
        return new AIGraffitiBeanId[]{NONE, ANIMATE_UPDATED, INIT, REFRESH_PAINT_VIEW, REFRESH_DATA, REFRESH_PAINT_VIEW_SCALE_DATA, CHANGE_UI_CONFIG, UPDATE_DOODLE_CANVAS_BITMAP, OPERATING_REDO, OPERATING_UNDO, GENERATE_BITMAP, RENDER_END, START_INIT, ERROR};
    }

    static {
        AIGraffitiBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AIGraffitiBeanId(String str, int i) {
    }

    public static EnumEntries<AIGraffitiBeanId> getEntries() {
        return $ENTRIES;
    }

    public static AIGraffitiBeanId valueOf(String str) {
        return (AIGraffitiBeanId) Enum.valueOf(AIGraffitiBeanId.class, str);
    }

    public static AIGraffitiBeanId[] values() {
        return (AIGraffitiBeanId[]) $VALUES.clone();
    }
}
