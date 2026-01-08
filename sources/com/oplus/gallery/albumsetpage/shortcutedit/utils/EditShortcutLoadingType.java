package com.oplus.gallery.albumsetpage.shortcutedit.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditShortcutConstants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/utils/EditShortcutLoadingType;", "", "(Ljava/lang/String;I)V", "None", "ContentLoading", "ContentSaving", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class EditShortcutLoadingType extends Enum<EditShortcutLoadingType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditShortcutLoadingType[] $VALUES;
    public static final EditShortcutLoadingType None = new EditShortcutLoadingType("None", 0);
    public static final EditShortcutLoadingType ContentLoading = new EditShortcutLoadingType("ContentLoading", 1);
    public static final EditShortcutLoadingType ContentSaving = new EditShortcutLoadingType("ContentSaving", 2);

    private static final /* synthetic */ EditShortcutLoadingType[] $values() {
        return new EditShortcutLoadingType[]{None, ContentLoading, ContentSaving};
    }

    static {
        EditShortcutLoadingType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditShortcutLoadingType(String str, int i) {
    }

    public static EnumEntries<EditShortcutLoadingType> getEntries() {
        return $ENTRIES;
    }

    public static EditShortcutLoadingType valueOf(String str) {
        return (EditShortcutLoadingType) Enum.valueOf(EditShortcutLoadingType.class, str);
    }

    public static EditShortcutLoadingType[] values() {
        return (EditShortcutLoadingType[]) $VALUES.clone();
    }
}
