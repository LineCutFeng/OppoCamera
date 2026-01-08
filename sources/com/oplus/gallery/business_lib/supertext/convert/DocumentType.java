package com.oplus.gallery.business_lib.supertext.convert;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DocumentType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/supertext/convert/DocumentType;", "", "(Ljava/lang/String;I)V", "EXCEL", "PPT", "WORD", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DocumentType extends Enum<DocumentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DocumentType[] $VALUES;
    public static final DocumentType EXCEL = new DocumentType("EXCEL", 0);
    public static final DocumentType PPT = new DocumentType("PPT", 1);
    public static final DocumentType WORD = new DocumentType("WORD", 2);

    private static final /* synthetic */ DocumentType[] $values() {
        return new DocumentType[]{EXCEL, PPT, WORD};
    }

    static {
        DocumentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DocumentType(String str, int i) {
    }

    public static EnumEntries<DocumentType> getEntries() {
        return $ENTRIES;
    }

    public static DocumentType valueOf(String str) {
        return (DocumentType) Enum.valueOf(DocumentType.class, str);
    }

    public static DocumentType[] values() {
        return (DocumentType[]) $VALUES.clone();
    }
}
