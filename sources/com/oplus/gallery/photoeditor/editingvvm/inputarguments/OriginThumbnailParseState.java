package com.oplus.gallery.photoeditor.editingvvm.inputarguments;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputArgumentsVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/inputarguments/OriginThumbnailParseState;", "", "(Ljava/lang/String;I)V", "UN_PARSE", "HAS_PARSE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OriginThumbnailParseState extends Enum<OriginThumbnailParseState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OriginThumbnailParseState[] $VALUES;
    public static final OriginThumbnailParseState UN_PARSE = new OriginThumbnailParseState("UN_PARSE", 0);
    public static final OriginThumbnailParseState HAS_PARSE = new OriginThumbnailParseState("HAS_PARSE", 1);

    private static final /* synthetic */ OriginThumbnailParseState[] $values() {
        return new OriginThumbnailParseState[]{UN_PARSE, HAS_PARSE};
    }

    static {
        OriginThumbnailParseState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OriginThumbnailParseState(String str, int i) {
    }

    public static EnumEntries<OriginThumbnailParseState> getEntries() {
        return $ENTRIES;
    }

    public static OriginThumbnailParseState valueOf(String str) {
        return (OriginThumbnailParseState) Enum.valueOf(OriginThumbnailParseState.class, str);
    }

    public static OriginThumbnailParseState[] values() {
        return (OriginThumbnailParseState[]) $VALUES.clone();
    }
}
