package com.oplus.gallery.basebiz.uikit.toolbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TabToolbarSwitcher.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/gallery/basebiz/uikit/toolbar/TabToolbarSwitcher$ToolbarElement", "", "Lcom/oplus/gallery/basebiz/uikit/toolbar/TabToolbarSwitcher$ToolbarElement;", "<init>", "(Ljava/lang/String;I)V", "SEARCH_BAR", "SEARCH_ICON", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TabToolbarSwitcher$ToolbarElement extends Enum<TabToolbarSwitcher$ToolbarElement> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabToolbarSwitcher$ToolbarElement[] $VALUES;
    public static final TabToolbarSwitcher$ToolbarElement SEARCH_BAR = new TabToolbarSwitcher$ToolbarElement("SEARCH_BAR", 0);
    public static final TabToolbarSwitcher$ToolbarElement SEARCH_ICON = new TabToolbarSwitcher$ToolbarElement("SEARCH_ICON", 1);

    private static final /* synthetic */ TabToolbarSwitcher$ToolbarElement[] $values() {
        return new TabToolbarSwitcher$ToolbarElement[]{SEARCH_BAR, SEARCH_ICON};
    }

    static {
        TabToolbarSwitcher$ToolbarElement[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TabToolbarSwitcher$ToolbarElement(String str, int i) {
    }

    public static EnumEntries<TabToolbarSwitcher$ToolbarElement> getEntries() {
        return $ENTRIES;
    }

    public static TabToolbarSwitcher$ToolbarElement valueOf(String str) {
        return (TabToolbarSwitcher$ToolbarElement) Enum.valueOf(TabToolbarSwitcher$ToolbarElement.class, str);
    }

    public static TabToolbarSwitcher$ToolbarElement[] values() {
        return (TabToolbarSwitcher$ToolbarElement[]) $VALUES.clone();
    }
}
