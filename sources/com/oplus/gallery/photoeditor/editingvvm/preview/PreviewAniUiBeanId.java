package com.oplus.gallery.photoeditor.editingvvm.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewAnimationUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/PreviewAniUiBeanId;", "", "(Ljava/lang/String;I)V", "NONE", "ALPHA_ANIMATION", "UPDATE_TEXTURE_AND_SIZE_NOT_INVALID", "SET_TEXTURE_NOT_INVALIDATE", "REMOVE_ANIMATION_LISTENER", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreviewAniUiBeanId extends Enum<PreviewAniUiBeanId> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewAniUiBeanId[] $VALUES;
    public static final PreviewAniUiBeanId NONE = new PreviewAniUiBeanId("NONE", 0);
    public static final PreviewAniUiBeanId ALPHA_ANIMATION = new PreviewAniUiBeanId("ALPHA_ANIMATION", 1);
    public static final PreviewAniUiBeanId UPDATE_TEXTURE_AND_SIZE_NOT_INVALID = new PreviewAniUiBeanId("UPDATE_TEXTURE_AND_SIZE_NOT_INVALID", 2);
    public static final PreviewAniUiBeanId SET_TEXTURE_NOT_INVALIDATE = new PreviewAniUiBeanId("SET_TEXTURE_NOT_INVALIDATE", 3);
    public static final PreviewAniUiBeanId REMOVE_ANIMATION_LISTENER = new PreviewAniUiBeanId("REMOVE_ANIMATION_LISTENER", 4);

    private static final /* synthetic */ PreviewAniUiBeanId[] $values() {
        return new PreviewAniUiBeanId[]{NONE, ALPHA_ANIMATION, UPDATE_TEXTURE_AND_SIZE_NOT_INVALID, SET_TEXTURE_NOT_INVALIDATE, REMOVE_ANIMATION_LISTENER};
    }

    static {
        PreviewAniUiBeanId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PreviewAniUiBeanId(String str, int i) {
    }

    public static EnumEntries<PreviewAniUiBeanId> getEntries() {
        return $ENTRIES;
    }

    public static PreviewAniUiBeanId valueOf(String str) {
        return (PreviewAniUiBeanId) Enum.valueOf(PreviewAniUiBeanId.class, str);
    }

    public static PreviewAniUiBeanId[] values() {
        return (PreviewAniUiBeanId[]) $VALUES.clone();
    }
}
