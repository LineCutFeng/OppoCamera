package com.oplus.aiunit.vision;

import com.oplus.gallery.widgetpage.R$string;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WidgetAlbumExt.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes11.dex */
public final class xp4 extends Enum<xp4> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ xp4[] $VALUES;
    private final int textResIdOfRemoveFromListMenu;
    private final int toastResIdAfterAllRemoved;
    private final String trackModeName;
    public static final xp4 RECOMMENDED = new xp4("RECOMMENDED", 0, R$string.widget_recommended_moved_out, R$string.widget_all_recommended_removed, "feeded");
    public static final xp4 CUSTOM = new xp4("CUSTOM", 1, R$string.widget_custom_moved_out, R$string.widget_all_custom_removed, "customed");

    private static final /* synthetic */ xp4[] $values() {
        return new xp4[]{RECOMMENDED, CUSTOM};
    }

    static {
        xp4[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private xp4(String str, int i, int i2, int i3, String str2) {
        this.textResIdOfRemoveFromListMenu = i2;
        this.toastResIdAfterAllRemoved = i3;
        this.trackModeName = str2;
    }

    public static EnumEntries<xp4> getEntries() {
        return $ENTRIES;
    }

    public static xp4 valueOf(String str) {
        return (xp4) Enum.valueOf(xp4.class, str);
    }

    public static xp4[] values() {
        return (xp4[]) $VALUES.clone();
    }

    public final int getTextResIdOfRemoveFromListMenu() {
        return this.textResIdOfRemoveFromListMenu;
    }

    public final int getToastResIdAfterAllRemoved() {
        return this.toastResIdAfterAllRemoved;
    }

    public final String getTrackModeName() {
        return this.trackModeName;
    }
}
