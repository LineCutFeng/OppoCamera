package com.oplus.gallery.cobox.workflow;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ExportOptions.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/cobox/workflow/ExportPixelFormat;", "", "byteSize", "", "(Ljava/lang/String;II)V", "getByteSize", "()I", "ALPHA_8", "RGB_565", "ARGB_4444", "ARGB_8888", "RGBA_F16", "RGBA_1010102", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ExportPixelFormat extends Enum<ExportPixelFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExportPixelFormat[] $VALUES;
    private final int byteSize;
    public static final ExportPixelFormat ALPHA_8 = new ExportPixelFormat("ALPHA_8", 0, 1);
    public static final ExportPixelFormat RGB_565 = new ExportPixelFormat("RGB_565", 1, 2);
    public static final ExportPixelFormat ARGB_4444 = new ExportPixelFormat("ARGB_4444", 2, 2);
    public static final ExportPixelFormat ARGB_8888 = new ExportPixelFormat("ARGB_8888", 3, 4);
    public static final ExportPixelFormat RGBA_F16 = new ExportPixelFormat("RGBA_F16", 4, 8);
    public static final ExportPixelFormat RGBA_1010102 = new ExportPixelFormat("RGBA_1010102", 5, 4);

    private static final /* synthetic */ ExportPixelFormat[] $values() {
        return new ExportPixelFormat[]{ALPHA_8, RGB_565, ARGB_4444, ARGB_8888, RGBA_F16, RGBA_1010102};
    }

    static {
        ExportPixelFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ExportPixelFormat(String str, int i, int i2) {
        this.byteSize = i2;
    }

    public static EnumEntries<ExportPixelFormat> getEntries() {
        return $ENTRIES;
    }

    public static ExportPixelFormat valueOf(String str) {
        return (ExportPixelFormat) Enum.valueOf(ExportPixelFormat.class, str);
    }

    public static ExportPixelFormat[] values() {
        return (ExportPixelFormat[]) $VALUES.clone();
    }

    public final int getByteSize() {
        return this.byteSize;
    }
}
