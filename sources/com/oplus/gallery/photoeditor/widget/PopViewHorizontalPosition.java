package com.oplus.gallery.photoeditor.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BestTakeChoosePopView.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/PopViewHorizontalPosition;", "", "(Ljava/lang/String;I)V", "LEFT", "CENTER_BASED_FOCUS", "CENTER_BASED_PREVIEW", "RIGHT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PopViewHorizontalPosition extends Enum<PopViewHorizontalPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PopViewHorizontalPosition[] $VALUES;
    public static final PopViewHorizontalPosition LEFT = new PopViewHorizontalPosition("LEFT", 0);
    public static final PopViewHorizontalPosition CENTER_BASED_FOCUS = new PopViewHorizontalPosition("CENTER_BASED_FOCUS", 1);
    public static final PopViewHorizontalPosition CENTER_BASED_PREVIEW = new PopViewHorizontalPosition("CENTER_BASED_PREVIEW", 2);
    public static final PopViewHorizontalPosition RIGHT = new PopViewHorizontalPosition("RIGHT", 3);

    private static final /* synthetic */ PopViewHorizontalPosition[] $values() {
        return new PopViewHorizontalPosition[]{LEFT, CENTER_BASED_FOCUS, CENTER_BASED_PREVIEW, RIGHT};
    }

    static {
        PopViewHorizontalPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PopViewHorizontalPosition(String str, int i) {
    }

    public static EnumEntries<PopViewHorizontalPosition> getEntries() {
        return $ENTRIES;
    }

    public static PopViewHorizontalPosition valueOf(String str) {
        return (PopViewHorizontalPosition) Enum.valueOf(PopViewHorizontalPosition.class, str);
    }

    public static PopViewHorizontalPosition[] values() {
        return (PopViewHorizontalPosition[]) $VALUES.clone();
    }
}
