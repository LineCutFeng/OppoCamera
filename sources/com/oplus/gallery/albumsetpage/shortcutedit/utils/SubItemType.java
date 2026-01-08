package com.oplus.gallery.albumsetpage.shortcutedit.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditShortcutConstants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/utils/SubItemType;", "", "(Ljava/lang/String;I)V", "Null", "StateView", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SubItemType extends Enum<SubItemType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubItemType[] $VALUES;
    public static final SubItemType Null = new SubItemType("Null", 0);
    public static final SubItemType StateView = new SubItemType("StateView", 1);

    private static final /* synthetic */ SubItemType[] $values() {
        return new SubItemType[]{Null, StateView};
    }

    static {
        SubItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SubItemType(String str, int i) {
    }

    public static EnumEntries<SubItemType> getEntries() {
        return $ENTRIES;
    }

    public static SubItemType valueOf(String str) {
        return (SubItemType) Enum.valueOf(SubItemType.class, str);
    }

    public static SubItemType[] values() {
        return (SubItemType[]) $VALUES.clone();
    }
}
