package com.oplus.gallery.business_lib.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PdfCreator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/util/SavePdfResult;", "", "(Ljava/lang/String;I)V", "DEFAULT", "LOADING", "WRITE", "ERROR", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SavePdfResult extends Enum<SavePdfResult> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SavePdfResult[] $VALUES;
    public static final SavePdfResult DEFAULT = new SavePdfResult("DEFAULT", 0);
    public static final SavePdfResult LOADING = new SavePdfResult("LOADING", 1);
    public static final SavePdfResult WRITE = new SavePdfResult("WRITE", 2);
    public static final SavePdfResult ERROR = new SavePdfResult("ERROR", 3);

    private static final /* synthetic */ SavePdfResult[] $values() {
        return new SavePdfResult[]{DEFAULT, LOADING, WRITE, ERROR};
    }

    static {
        SavePdfResult[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SavePdfResult(String str, int i) {
    }

    public static EnumEntries<SavePdfResult> getEntries() {
        return $ENTRIES;
    }

    public static SavePdfResult valueOf(String str) {
        return (SavePdfResult) Enum.valueOf(SavePdfResult.class, str);
    }

    public static SavePdfResult[] values() {
        return (SavePdfResult[]) $VALUES.clone();
    }
}
