package com.oplus.gallery.foundation.util.ext;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ViewExt.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/util/ext/ViewSlideDirection;", "", "(Ljava/lang/String;I)V", "START", "TOP", "END", "BOTTOM", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ViewSlideDirection extends Enum<ViewSlideDirection> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewSlideDirection[] $VALUES;
    public static final ViewSlideDirection START = new ViewSlideDirection("START", 0);
    public static final ViewSlideDirection TOP = new ViewSlideDirection("TOP", 1);
    public static final ViewSlideDirection END = new ViewSlideDirection("END", 2);
    public static final ViewSlideDirection BOTTOM = new ViewSlideDirection("BOTTOM", 3);

    private static final /* synthetic */ ViewSlideDirection[] $values() {
        return new ViewSlideDirection[]{START, TOP, END, BOTTOM};
    }

    static {
        ViewSlideDirection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ViewSlideDirection(String str, int i) {
    }

    public static EnumEntries<ViewSlideDirection> getEntries() {
        return $ENTRIES;
    }

    public static ViewSlideDirection valueOf(String str) {
        return (ViewSlideDirection) Enum.valueOf(ViewSlideDirection.class, str);
    }

    public static ViewSlideDirection[] values() {
        return (ViewSlideDirection[]) $VALUES.clone();
    }
}
