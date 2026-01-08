package com.oplus.gallery.photoeditor.editingvvm.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/PreviewContentClipMode;", "", "(Ljava/lang/String;I)V", "ONCE_ANIMATION", "NONE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreviewContentClipMode extends Enum<PreviewContentClipMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreviewContentClipMode[] $VALUES;
    public static final PreviewContentClipMode ONCE_ANIMATION = new PreviewContentClipMode("ONCE_ANIMATION", 0);
    public static final PreviewContentClipMode NONE = new PreviewContentClipMode("NONE", 1);

    private static final /* synthetic */ PreviewContentClipMode[] $values() {
        return new PreviewContentClipMode[]{ONCE_ANIMATION, NONE};
    }

    static {
        PreviewContentClipMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PreviewContentClipMode(String str, int i) {
    }

    public static EnumEntries<PreviewContentClipMode> getEntries() {
        return $ENTRIES;
    }

    public static PreviewContentClipMode valueOf(String str) {
        return (PreviewContentClipMode) Enum.valueOf(PreviewContentClipMode.class, str);
    }

    public static PreviewContentClipMode[] values() {
        return (PreviewContentClipMode[]) $VALUES.clone();
    }
}
