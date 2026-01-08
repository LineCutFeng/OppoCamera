package com.oplus.gallery.business.contentloading;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ContentRendererFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business/contentloading/PresentType;", "", "(Ljava/lang/String;I)V", "Unspecified", "Tone", "OpenGL", "Vulkan", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PresentType extends Enum<PresentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PresentType[] $VALUES;
    public static final PresentType Unspecified = new PresentType("Unspecified", 0);
    public static final PresentType Tone = new PresentType("Tone", 1);
    public static final PresentType OpenGL = new PresentType("OpenGL", 2);
    public static final PresentType Vulkan = new PresentType("Vulkan", 3);

    private static final /* synthetic */ PresentType[] $values() {
        return new PresentType[]{Unspecified, Tone, OpenGL, Vulkan};
    }

    static {
        PresentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PresentType(String str, int i) {
    }

    public static EnumEntries<PresentType> getEntries() {
        return $ENTRIES;
    }

    public static PresentType valueOf(String str) {
        return (PresentType) Enum.valueOf(PresentType.class, str);
    }

    public static PresentType[] values() {
        return (PresentType[]) $VALUES.clone();
    }
}
