package com.oplus.gallery.videoeditorpage.video.business.track.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorEffectTrackConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/config/AddClipStrategy;", "", "(Ljava/lang/String;I)V", "ADD_CLIP_AT_END_ONLY", "ADD_CLIP_AT_END_THEN_START", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AddClipStrategy extends Enum<AddClipStrategy> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AddClipStrategy[] $VALUES;
    public static final AddClipStrategy ADD_CLIP_AT_END_ONLY = new AddClipStrategy("ADD_CLIP_AT_END_ONLY", 0);
    public static final AddClipStrategy ADD_CLIP_AT_END_THEN_START = new AddClipStrategy("ADD_CLIP_AT_END_THEN_START", 1);

    private static final /* synthetic */ AddClipStrategy[] $values() {
        return new AddClipStrategy[]{ADD_CLIP_AT_END_ONLY, ADD_CLIP_AT_END_THEN_START};
    }

    static {
        AddClipStrategy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AddClipStrategy(String str, int i) {
    }

    public static EnumEntries<AddClipStrategy> getEntries() {
        return $ENTRIES;
    }

    public static AddClipStrategy valueOf(String str) {
        return (AddClipStrategy) Enum.valueOf(AddClipStrategy.class, str);
    }

    public static AddClipStrategy[] values() {
        return (AddClipStrategy[]) $VALUES.clone();
    }
}
