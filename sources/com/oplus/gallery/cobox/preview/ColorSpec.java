package com.oplus.gallery.cobox.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewSink.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/cobox/preview/ColorSpec;", "", "bufferFormat", "", "(Ljava/lang/String;II)V", "getBufferFormat$libcobox_release", "()I", "RGBA_1010102", "RGBA_8888", "RGBA_F16", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ColorSpec extends Enum<ColorSpec> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ColorSpec[] $VALUES;
    public static final ColorSpec RGBA_1010102 = new ColorSpec("RGBA_1010102", 0, 43);
    public static final ColorSpec RGBA_8888 = new ColorSpec("RGBA_8888", 1, 1);
    public static final ColorSpec RGBA_F16 = new ColorSpec("RGBA_F16", 2, 22);
    private final int bufferFormat;

    private static final /* synthetic */ ColorSpec[] $values() {
        return new ColorSpec[]{RGBA_1010102, RGBA_8888, RGBA_F16};
    }

    static {
        ColorSpec[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ColorSpec(String str, int i, int i2) {
        this.bufferFormat = i2;
    }

    public static EnumEntries<ColorSpec> getEntries() {
        return $ENTRIES;
    }

    public static ColorSpec valueOf(String str) {
        return (ColorSpec) Enum.valueOf(ColorSpec.class, str);
    }

    public static ColorSpec[] values() {
        return (ColorSpec[]) $VALUES.clone();
    }

    public final int getBufferFormat$libcobox_release() {
        return this.bufferFormat;
    }
}
