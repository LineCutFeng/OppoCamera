package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ILnSSelectedSubsProcess.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/liftandshift/LnSSaveResultCode;", "", "(Ljava/lang/String;I)V", "SAVE_SUCCESS", "SAVE_FAIL", "NO_SPACE", "PARAMS_ERROR", "ASYNC_SAVE_RETURN", "QUANTITY_LIMIT", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class LnSSaveResultCode extends Enum<LnSSaveResultCode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LnSSaveResultCode[] $VALUES;
    public static final LnSSaveResultCode SAVE_SUCCESS = new LnSSaveResultCode("SAVE_SUCCESS", 0);
    public static final LnSSaveResultCode SAVE_FAIL = new LnSSaveResultCode("SAVE_FAIL", 1);
    public static final LnSSaveResultCode NO_SPACE = new LnSSaveResultCode("NO_SPACE", 2);
    public static final LnSSaveResultCode PARAMS_ERROR = new LnSSaveResultCode("PARAMS_ERROR", 3);
    public static final LnSSaveResultCode ASYNC_SAVE_RETURN = new LnSSaveResultCode("ASYNC_SAVE_RETURN", 4);
    public static final LnSSaveResultCode QUANTITY_LIMIT = new LnSSaveResultCode("QUANTITY_LIMIT", 5);

    private static final /* synthetic */ LnSSaveResultCode[] $values() {
        return new LnSSaveResultCode[]{SAVE_SUCCESS, SAVE_FAIL, NO_SPACE, PARAMS_ERROR, ASYNC_SAVE_RETURN, QUANTITY_LIMIT};
    }

    static {
        LnSSaveResultCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LnSSaveResultCode(String str, int i) {
    }

    public static EnumEntries<LnSSaveResultCode> getEntries() {
        return $ENTRIES;
    }

    public static LnSSaveResultCode valueOf(String str) {
        return (LnSSaveResultCode) Enum.valueOf(LnSSaveResultCode.class, str);
    }

    public static LnSSaveResultCode[] values() {
        return (LnSSaveResultCode[]) $VALUES.clone();
    }
}
