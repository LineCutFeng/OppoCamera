package com.oplus.gallery.photo_page.ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DynamicVisibility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/DynamicVisibility;", "", "(Ljava/lang/String;I)V", "SHOW", "HIDE", "SHOW_IMMEDIATELY", "HIDE_IMMEDIATELY", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class DynamicVisibility extends Enum<DynamicVisibility> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DynamicVisibility[] $VALUES;
    public static final DynamicVisibility SHOW = new DynamicVisibility("SHOW", 0);
    public static final DynamicVisibility HIDE = new DynamicVisibility("HIDE", 1);
    public static final DynamicVisibility SHOW_IMMEDIATELY = new DynamicVisibility("SHOW_IMMEDIATELY", 2);
    public static final DynamicVisibility HIDE_IMMEDIATELY = new DynamicVisibility("HIDE_IMMEDIATELY", 3);

    private static final /* synthetic */ DynamicVisibility[] $values() {
        return new DynamicVisibility[]{SHOW, HIDE, SHOW_IMMEDIATELY, HIDE_IMMEDIATELY};
    }

    static {
        DynamicVisibility[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DynamicVisibility(String str, int i) {
    }

    public static EnumEntries<DynamicVisibility> getEntries() {
        return $ENTRIES;
    }

    public static DynamicVisibility valueOf(String str) {
        return (DynamicVisibility) Enum.valueOf(DynamicVisibility.class, str);
    }

    public static DynamicVisibility[] values() {
        return (DynamicVisibility[]) $VALUES.clone();
    }
}
