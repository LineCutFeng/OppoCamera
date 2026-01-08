package com.oplus.supertext.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ToolbarItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/supertext/interfaces/ToolbarItem;", "", "(Ljava/lang/String;I)V", "COPY", "SHARE", "SELECT_ALL", "SEARCH", "OPEN_URL", "DIAL", "SEND_EMAIL", "SAVE_CONTACT", "SEND_MESSAGE", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ToolbarItem extends Enum<ToolbarItem> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ToolbarItem[] $VALUES;
    public static final ToolbarItem COPY = new ToolbarItem("COPY", 0);
    public static final ToolbarItem SHARE = new ToolbarItem("SHARE", 1);
    public static final ToolbarItem SELECT_ALL = new ToolbarItem("SELECT_ALL", 2);
    public static final ToolbarItem SEARCH = new ToolbarItem("SEARCH", 3);
    public static final ToolbarItem OPEN_URL = new ToolbarItem("OPEN_URL", 4);
    public static final ToolbarItem DIAL = new ToolbarItem("DIAL", 5);
    public static final ToolbarItem SEND_EMAIL = new ToolbarItem("SEND_EMAIL", 6);
    public static final ToolbarItem SAVE_CONTACT = new ToolbarItem("SAVE_CONTACT", 7);
    public static final ToolbarItem SEND_MESSAGE = new ToolbarItem("SEND_MESSAGE", 8);

    private static final /* synthetic */ ToolbarItem[] $values() {
        return new ToolbarItem[]{COPY, SHARE, SELECT_ALL, SEARCH, OPEN_URL, DIAL, SEND_EMAIL, SAVE_CONTACT, SEND_MESSAGE};
    }

    static {
        ToolbarItem[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ToolbarItem(String str, int i) {
    }

    public static EnumEntries<ToolbarItem> getEntries() {
        return $ENTRIES;
    }

    public static ToolbarItem valueOf(String str) {
        return (ToolbarItem) Enum.valueOf(ToolbarItem.class, str);
    }

    public static ToolbarItem[] values() {
        return (ToolbarItem[]) $VALUES.clone();
    }
}
