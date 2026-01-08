package com.oplus.gallery.photoeditor.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BestTakeChoosePopView.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/PopViewVerticalPosition;", "", "(Ljava/lang/String;I)V", "TOP", "TOP_BASED_PREVIEW_BOUND", "BOTTOM", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PopViewVerticalPosition extends Enum<PopViewVerticalPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PopViewVerticalPosition[] $VALUES;
    public static final PopViewVerticalPosition TOP = new PopViewVerticalPosition("TOP", 0);
    public static final PopViewVerticalPosition TOP_BASED_PREVIEW_BOUND = new PopViewVerticalPosition("TOP_BASED_PREVIEW_BOUND", 1);
    public static final PopViewVerticalPosition BOTTOM = new PopViewVerticalPosition("BOTTOM", 2);

    private static final /* synthetic */ PopViewVerticalPosition[] $values() {
        return new PopViewVerticalPosition[]{TOP, TOP_BASED_PREVIEW_BOUND, BOTTOM};
    }

    static {
        PopViewVerticalPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PopViewVerticalPosition(String str, int i) {
    }

    public static EnumEntries<PopViewVerticalPosition> getEntries() {
        return $ENTRIES;
    }

    public static PopViewVerticalPosition valueOf(String str) {
        return (PopViewVerticalPosition) Enum.valueOf(PopViewVerticalPosition.class, str);
    }

    public static PopViewVerticalPosition[] values() {
        return (PopViewVerticalPosition[]) $VALUES.clone();
    }
}
