package com.oplus.gallery.cobox.workflow;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ExportOptions.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/workflow/ExportMediaType;", "", "(Ljava/lang/String;I)V", "AUTO", "IMAGE", "LIVEPHOTO", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportMediaType extends Enum<ExportMediaType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportMediaType[] $VALUES;
    public static final ExportMediaType AUTO = new ExportMediaType("AUTO", 0);
    public static final ExportMediaType IMAGE = new ExportMediaType("IMAGE", 1);
    public static final ExportMediaType LIVEPHOTO = new ExportMediaType("LIVEPHOTO", 2);

    private static final /* synthetic */ ExportMediaType[] $values() {
        return new ExportMediaType[]{AUTO, IMAGE, LIVEPHOTO};
    }

    static {
        ExportMediaType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportMediaType(String str, int i) {
    }

    public static EnumEntries<ExportMediaType> getEntries() {
        return $ENTRIES;
    }

    public static ExportMediaType valueOf(String str) {
        return (ExportMediaType) Enum.valueOf(ExportMediaType.class, str);
    }

    public static ExportMediaType[] values() {
        return (ExportMediaType[]) $VALUES.clone();
    }
}
