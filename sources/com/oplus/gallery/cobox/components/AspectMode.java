package com.oplus.gallery.cobox.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ContentTransform.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/components/AspectMode;", "", "(Ljava/lang/String;I)V", "Center", "Fill", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AspectMode extends Enum<AspectMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AspectMode[] $VALUES;
    public static final AspectMode Center = new AspectMode("Center", 0);
    public static final AspectMode Fill = new AspectMode("Fill", 1);

    private static final /* synthetic */ AspectMode[] $values() {
        return new AspectMode[]{Center, Fill};
    }

    static {
        AspectMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AspectMode(String str, int i) {
    }

    public static EnumEntries<AspectMode> getEntries() {
        return $ENTRIES;
    }

    public static AspectMode valueOf(String str) {
        return (AspectMode) Enum.valueOf(AspectMode.class, str);
    }

    public static AspectMode[] values() {
        return (AspectMode[]) $VALUES.clone();
    }
}
