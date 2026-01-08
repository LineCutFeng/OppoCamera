package com.oplus.gallery.business_lib.menuoperation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MenuAction.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/oplus/gallery/business_lib/menuoperation/MoveAlbumAction$OperationType", "", "Lcom/oplus/gallery/business_lib/menuoperation/MoveAlbumAction$OperationType;", "<init>", "(Ljava/lang/String;I)V", "MOVE_TO_SIDEPANE", "MOVE_OUT_SHORTCUT_ALBUMSET", "MOVE_IN_SHORTCUT_ALBUM_SET", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MoveAlbumAction$OperationType extends Enum<MoveAlbumAction$OperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MoveAlbumAction$OperationType[] $VALUES;
    public static final MoveAlbumAction$OperationType MOVE_TO_SIDEPANE = new MoveAlbumAction$OperationType("MOVE_TO_SIDEPANE", 0);
    public static final MoveAlbumAction$OperationType MOVE_OUT_SHORTCUT_ALBUMSET = new MoveAlbumAction$OperationType("MOVE_OUT_SHORTCUT_ALBUMSET", 1);
    public static final MoveAlbumAction$OperationType MOVE_IN_SHORTCUT_ALBUM_SET = new MoveAlbumAction$OperationType("MOVE_IN_SHORTCUT_ALBUM_SET", 2);

    private static final /* synthetic */ MoveAlbumAction$OperationType[] $values() {
        return new MoveAlbumAction$OperationType[]{MOVE_TO_SIDEPANE, MOVE_OUT_SHORTCUT_ALBUMSET, MOVE_IN_SHORTCUT_ALBUM_SET};
    }

    static {
        MoveAlbumAction$OperationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MoveAlbumAction$OperationType(String str, int i) {
    }

    public static EnumEntries<MoveAlbumAction$OperationType> getEntries() {
        return $ENTRIES;
    }

    public static MoveAlbumAction$OperationType valueOf(String str) {
        return (MoveAlbumAction$OperationType) Enum.valueOf(MoveAlbumAction$OperationType.class, str);
    }

    public static MoveAlbumAction$OperationType[] values() {
        return (MoveAlbumAction$OperationType[]) $VALUES.clone();
    }
}
