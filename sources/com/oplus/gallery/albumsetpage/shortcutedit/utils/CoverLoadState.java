package com.oplus.gallery.albumsetpage.shortcutedit.utils;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditShortcutConstants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/utils/CoverLoadState;", "", "(Ljava/lang/String;I)V", "Init", "Loading", "Failed", IndexProtocol.ERROR_MSG_SUCCESS, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CoverLoadState extends Enum<CoverLoadState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CoverLoadState[] $VALUES;
    public static final CoverLoadState Init = new CoverLoadState("Init", 0);
    public static final CoverLoadState Loading = new CoverLoadState("Loading", 1);
    public static final CoverLoadState Failed = new CoverLoadState("Failed", 2);
    public static final CoverLoadState Success = new CoverLoadState(IndexProtocol.ERROR_MSG_SUCCESS, 3);

    private static final /* synthetic */ CoverLoadState[] $values() {
        return new CoverLoadState[]{Init, Loading, Failed, Success};
    }

    static {
        CoverLoadState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CoverLoadState(String str, int i) {
    }

    public static EnumEntries<CoverLoadState> getEntries() {
        return $ENTRIES;
    }

    public static CoverLoadState valueOf(String str) {
        return (CoverLoadState) Enum.valueOf(CoverLoadState.class, str);
    }

    public static CoverLoadState[] values() {
        return (CoverLoadState[]) $VALUES.clone();
    }
}
