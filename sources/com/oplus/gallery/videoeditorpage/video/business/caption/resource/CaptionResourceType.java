package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ResourceManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/CaptionResourceType;", "", "captionType", "", "resourceType", "(Ljava/lang/String;III)V", "getCaptionType", "()I", "getResourceType", "NORMAL_CAPTION", "MODULAR_CONTEXT_CAPTION", "MODULAR_RENDERER_CAPTION", "MODULAR_ANIMATION_CAPTION", "MODULAR_IN_ANIMATION_CAPTION", "MODULAR_OUT_ANIMATION_CAPTION", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionResourceType extends Enum<CaptionResourceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CaptionResourceType[] $VALUES;
    private final int captionType;
    private final int resourceType;
    public static final CaptionResourceType NORMAL_CAPTION = new CaptionResourceType("NORMAL_CAPTION", 0, 0, 2);
    public static final CaptionResourceType MODULAR_CONTEXT_CAPTION = new CaptionResourceType("MODULAR_CONTEXT_CAPTION", 1, 1, 8);
    public static final CaptionResourceType MODULAR_RENDERER_CAPTION = new CaptionResourceType("MODULAR_RENDERER_CAPTION", 2, 2, 9);
    public static final CaptionResourceType MODULAR_ANIMATION_CAPTION = new CaptionResourceType("MODULAR_ANIMATION_CAPTION", 3, 3, 10);
    public static final CaptionResourceType MODULAR_IN_ANIMATION_CAPTION = new CaptionResourceType("MODULAR_IN_ANIMATION_CAPTION", 4, 4, 11);
    public static final CaptionResourceType MODULAR_OUT_ANIMATION_CAPTION = new CaptionResourceType("MODULAR_OUT_ANIMATION_CAPTION", 5, 5, 12);

    private static final /* synthetic */ CaptionResourceType[] $values() {
        return new CaptionResourceType[]{NORMAL_CAPTION, MODULAR_CONTEXT_CAPTION, MODULAR_RENDERER_CAPTION, MODULAR_ANIMATION_CAPTION, MODULAR_IN_ANIMATION_CAPTION, MODULAR_OUT_ANIMATION_CAPTION};
    }

    static {
        CaptionResourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CaptionResourceType(String str, int i, int i2, int i3) {
        this.captionType = i2;
        this.resourceType = i3;
    }

    public static EnumEntries<CaptionResourceType> getEntries() {
        return $ENTRIES;
    }

    public static CaptionResourceType valueOf(String str) {
        return (CaptionResourceType) Enum.valueOf(CaptionResourceType.class, str);
    }

    public static CaptionResourceType[] values() {
        return (CaptionResourceType[]) $VALUES.clone();
    }

    public final int getCaptionType() {
        return this.captionType;
    }

    public final int getResourceType() {
        return this.resourceType;
    }
}
