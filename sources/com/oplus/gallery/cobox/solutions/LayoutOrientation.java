package com.oplus.gallery.cobox.solutions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LayoutOrientation.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/solutions/LayoutOrientation;", "", "(Ljava/lang/String;I)V", "Unspecified", "Vertical", "Horizontal", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class LayoutOrientation extends Enum<LayoutOrientation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayoutOrientation[] $VALUES;
    public static final LayoutOrientation Unspecified = new LayoutOrientation("Unspecified", 0);
    public static final LayoutOrientation Vertical = new LayoutOrientation("Vertical", 1);
    public static final LayoutOrientation Horizontal = new LayoutOrientation("Horizontal", 2);

    private static final /* synthetic */ LayoutOrientation[] $values() {
        return new LayoutOrientation[]{Unspecified, Vertical, Horizontal};
    }

    static {
        LayoutOrientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LayoutOrientation(String str, int i) {
    }

    public static EnumEntries<LayoutOrientation> getEntries() {
        return $ENTRIES;
    }

    public static LayoutOrientation valueOf(String str) {
        return (LayoutOrientation) Enum.valueOf(LayoutOrientation.class, str);
    }

    public static LayoutOrientation[] values() {
        return (LayoutOrientation[]) $VALUES.clone();
    }
}
