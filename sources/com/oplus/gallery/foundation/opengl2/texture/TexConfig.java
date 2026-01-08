package com.oplus.gallery.foundation.opengl2.texture;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Texture.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/foundation/opengl2/texture/TexConfig;", "", "byteSize", "", "(Ljava/lang/String;II)V", "getByteSize", "()I", "ALPHA_8", "RGB_565", "ARGB_8888", "RGBA_F16", "RGB_32F", "RGBA_1010102", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TexConfig extends Enum<TexConfig> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TexConfig[] $VALUES;
    private final int byteSize;
    public static final TexConfig ALPHA_8 = new TexConfig("ALPHA_8", 0, 1);
    public static final TexConfig RGB_565 = new TexConfig("RGB_565", 1, 2);
    public static final TexConfig ARGB_8888 = new TexConfig("ARGB_8888", 2, 4);
    public static final TexConfig RGBA_F16 = new TexConfig("RGBA_F16", 3, 8);
    public static final TexConfig RGB_32F = new TexConfig("RGB_32F", 4, 12);
    public static final TexConfig RGBA_1010102 = new TexConfig("RGBA_1010102", 5, 4);

    private static final /* synthetic */ TexConfig[] $values() {
        return new TexConfig[]{ALPHA_8, RGB_565, ARGB_8888, RGBA_F16, RGB_32F, RGBA_1010102};
    }

    static {
        TexConfig[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TexConfig(String str, int i, int i2) {
        this.byteSize = i2;
    }

    public static EnumEntries<TexConfig> getEntries() {
        return $ENTRIES;
    }

    public static TexConfig valueOf(String str) {
        return (TexConfig) Enum.valueOf(TexConfig.class, str);
    }

    public static TexConfig[] values() {
        return (TexConfig[]) $VALUES.clone();
    }

    public final int getByteSize() {
        return this.byteSize;
    }
}
