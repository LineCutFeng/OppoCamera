package com.oplus.gallery.cobox.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Exportable.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/components/ExportType;", "", "(Ljava/lang/String;I)V", "IMAGE", "LIVEPHOTO", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportType extends Enum<ExportType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportType[] $VALUES;
    public static final ExportType IMAGE = new ExportType("IMAGE", 0);
    public static final ExportType LIVEPHOTO = new ExportType("LIVEPHOTO", 1);

    private static final /* synthetic */ ExportType[] $values() {
        return new ExportType[]{IMAGE, LIVEPHOTO};
    }

    static {
        ExportType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportType(String str, int i) {
    }

    public static EnumEntries<ExportType> getEntries() {
        return $ENTRIES;
    }

    public static ExportType valueOf(String str) {
        return (ExportType) Enum.valueOf(ExportType.class, str);
    }

    public static ExportType[] values() {
        return (ExportType[]) $VALUES.clone();
    }
}
