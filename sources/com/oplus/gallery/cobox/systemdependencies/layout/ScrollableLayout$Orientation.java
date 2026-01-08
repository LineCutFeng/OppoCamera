package com.oplus.gallery.cobox.systemdependencies.layout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ScrollableLayout.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/gallery/cobox/systemdependencies/layout/ScrollableLayout$Orientation", "", "Lcom/oplus/gallery/cobox/systemdependencies/layout/ScrollableLayout$Orientation;", "<init>", "(Ljava/lang/String;I)V", "HORIZONTAL", "VERTICAL", "libcobox_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ScrollableLayout$Orientation extends Enum<ScrollableLayout$Orientation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScrollableLayout$Orientation[] $VALUES;
    public static final ScrollableLayout$Orientation HORIZONTAL = new ScrollableLayout$Orientation("HORIZONTAL", 0);
    public static final ScrollableLayout$Orientation VERTICAL = new ScrollableLayout$Orientation("VERTICAL", 1);

    private static final /* synthetic */ ScrollableLayout$Orientation[] $values() {
        return new ScrollableLayout$Orientation[]{HORIZONTAL, VERTICAL};
    }

    static {
        ScrollableLayout$Orientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ScrollableLayout$Orientation(String str, int i) {
    }

    public static EnumEntries<ScrollableLayout$Orientation> getEntries() {
        return $ENTRIES;
    }

    public static ScrollableLayout$Orientation valueOf(String str) {
        return (ScrollableLayout$Orientation) Enum.valueOf(ScrollableLayout$Orientation.class, str);
    }

    public static ScrollableLayout$Orientation[] values() {
        return (ScrollableLayout$Orientation[]) $VALUES.clone();
    }
}
