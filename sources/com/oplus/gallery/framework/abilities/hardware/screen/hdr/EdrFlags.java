package com.oplus.gallery.framework.abilities.hardware.screen.hdr;

import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: IBrightenSession.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/screen/hdr/EdrFlags;", "", Downloads.Impl.COLUMN_FLAGS, "", "(Ljava/lang/String;II)V", "getFlags", "()I", "ENABLE_HDR_IMAGE", "ENABLE_HDR_IMAGE_ANIMATED", "DISABLE_HDR_IMAGE", "DISABLE_HDR_IMAGE_ANIMATED", "ENABLE_DOLBY_EDR", "ENABLE_DOLBY_EDR_ANIMATED", "DISABLE_DOLBY_EDR", "DISABLE_DOLBY_EDR_ANIMATED", "ENABLE_HDR_VISION_EDR", "ENABLE_HDR_VISION_EDR_ANIMATED", "DISABLE_HDR_VISION_EDR", "DISABLE_HDR_VISION_EDR_ANIMATED", "ENABLE_HDR_EDR", "ENABLE_HDR_EDR_ANIMATED", "DISABLE_HDR_EDR", "DISABLE_HDR_EDR_ANIMATED", "FORCE_RENDERING_BY_GPU", "DEFAULT_RENDERING_TYPE", "DEFAULT_EDR_VALUE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class EdrFlags extends Enum<EdrFlags> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EdrFlags[] $VALUES;
    private final int flags;
    public static final EdrFlags ENABLE_HDR_IMAGE = new EdrFlags("ENABLE_HDR_IMAGE", 0, 65792);
    public static final EdrFlags ENABLE_HDR_IMAGE_ANIMATED = new EdrFlags("ENABLE_HDR_IMAGE_ANIMATED", 1, 65793);
    public static final EdrFlags DISABLE_HDR_IMAGE = new EdrFlags("DISABLE_HDR_IMAGE", 2, 65536);
    public static final EdrFlags DISABLE_HDR_IMAGE_ANIMATED = new EdrFlags("DISABLE_HDR_IMAGE_ANIMATED", 3, 65537);
    public static final EdrFlags ENABLE_DOLBY_EDR = new EdrFlags("ENABLE_DOLBY_EDR", 4, 131328);
    public static final EdrFlags ENABLE_DOLBY_EDR_ANIMATED = new EdrFlags("ENABLE_DOLBY_EDR_ANIMATED", 5, 131329);
    public static final EdrFlags DISABLE_DOLBY_EDR = new EdrFlags("DISABLE_DOLBY_EDR", 6, 131072);
    public static final EdrFlags DISABLE_DOLBY_EDR_ANIMATED = new EdrFlags("DISABLE_DOLBY_EDR_ANIMATED", 7, 131073);
    public static final EdrFlags ENABLE_HDR_VISION_EDR = new EdrFlags("ENABLE_HDR_VISION_EDR", 8, 327936);
    public static final EdrFlags ENABLE_HDR_VISION_EDR_ANIMATED = new EdrFlags("ENABLE_HDR_VISION_EDR_ANIMATED", 9, 327937);
    public static final EdrFlags DISABLE_HDR_VISION_EDR = new EdrFlags("DISABLE_HDR_VISION_EDR", 10, 327680);
    public static final EdrFlags DISABLE_HDR_VISION_EDR_ANIMATED = new EdrFlags("DISABLE_HDR_VISION_EDR_ANIMATED", 11, 327681);
    public static final EdrFlags ENABLE_HDR_EDR = new EdrFlags("ENABLE_HDR_EDR", 12, 524544);
    public static final EdrFlags ENABLE_HDR_EDR_ANIMATED = new EdrFlags("ENABLE_HDR_EDR_ANIMATED", 13, 524545);
    public static final EdrFlags DISABLE_HDR_EDR = new EdrFlags("DISABLE_HDR_EDR", 14, 524288);
    public static final EdrFlags DISABLE_HDR_EDR_ANIMATED = new EdrFlags("DISABLE_HDR_EDR_ANIMATED", 15, 524289);
    public static final EdrFlags FORCE_RENDERING_BY_GPU = new EdrFlags("FORCE_RENDERING_BY_GPU", 16, 268435456);
    public static final EdrFlags DEFAULT_RENDERING_TYPE = new EdrFlags("DEFAULT_RENDERING_TYPE", 17, 16777216);
    public static final EdrFlags DEFAULT_EDR_VALUE = new EdrFlags("DEFAULT_EDR_VALUE", 18, 0);

    private static final /* synthetic */ EdrFlags[] $values() {
        return new EdrFlags[]{ENABLE_HDR_IMAGE, ENABLE_HDR_IMAGE_ANIMATED, DISABLE_HDR_IMAGE, DISABLE_HDR_IMAGE_ANIMATED, ENABLE_DOLBY_EDR, ENABLE_DOLBY_EDR_ANIMATED, DISABLE_DOLBY_EDR, DISABLE_DOLBY_EDR_ANIMATED, ENABLE_HDR_VISION_EDR, ENABLE_HDR_VISION_EDR_ANIMATED, DISABLE_HDR_VISION_EDR, DISABLE_HDR_VISION_EDR_ANIMATED, ENABLE_HDR_EDR, ENABLE_HDR_EDR_ANIMATED, DISABLE_HDR_EDR, DISABLE_HDR_EDR_ANIMATED, FORCE_RENDERING_BY_GPU, DEFAULT_RENDERING_TYPE, DEFAULT_EDR_VALUE};
    }

    static {
        EdrFlags[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EdrFlags(String str, int i, int i2) {
        this.flags = i2;
    }

    public static EnumEntries<EdrFlags> getEntries() {
        return $ENTRIES;
    }

    public static EdrFlags valueOf(String str) {
        return (EdrFlags) Enum.valueOf(EdrFlags.class, str);
    }

    public static EdrFlags[] values() {
        return (EdrFlags[]) $VALUES.clone();
    }

    public final int getFlags() {
        return this.flags;
    }

    public /* synthetic */ EdrFlags(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i3 & 1) != 0 ? 0 : i2);
    }
}
