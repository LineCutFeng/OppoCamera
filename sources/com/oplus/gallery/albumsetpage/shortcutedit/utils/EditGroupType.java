package com.oplus.gallery.albumsetpage.shortcutedit.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditShortcutConstants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/utils/EditGroupType;", "", "(Ljava/lang/String;I)V", "Shortcut", "My", "MediaType", "More", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class EditGroupType extends Enum<EditGroupType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditGroupType[] $VALUES;
    public static final EditGroupType Shortcut = new EditGroupType("Shortcut", 0);
    public static final EditGroupType My = new EditGroupType("My", 1);
    public static final EditGroupType MediaType = new EditGroupType("MediaType", 2);
    public static final EditGroupType More = new EditGroupType("More", 3);

    private static final /* synthetic */ EditGroupType[] $values() {
        return new EditGroupType[]{Shortcut, My, MediaType, More};
    }

    static {
        EditGroupType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditGroupType(String str, int i) {
    }

    public static EnumEntries<EditGroupType> getEntries() {
        return $ENTRIES;
    }

    public static EditGroupType valueOf(String str) {
        return (EditGroupType) Enum.valueOf(EditGroupType.class, str);
    }

    public static EditGroupType[] values() {
        return (EditGroupType[]) $VALUES.clone();
    }
}
