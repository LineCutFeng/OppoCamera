package com.oplus.gallery.videoeditorpage.video.business.track.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorEffectTrackConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/config/AlignmentStrategy;", "", "(Ljava/lang/String;I)V", "ALIGN_CLIP", "ALIGN_FIXED_LENGTH", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AlignmentStrategy extends Enum<AlignmentStrategy> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AlignmentStrategy[] $VALUES;
    public static final AlignmentStrategy ALIGN_CLIP = new AlignmentStrategy("ALIGN_CLIP", 0);
    public static final AlignmentStrategy ALIGN_FIXED_LENGTH = new AlignmentStrategy("ALIGN_FIXED_LENGTH", 1);

    private static final /* synthetic */ AlignmentStrategy[] $values() {
        return new AlignmentStrategy[]{ALIGN_CLIP, ALIGN_FIXED_LENGTH};
    }

    static {
        AlignmentStrategy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AlignmentStrategy(String str, int i) {
    }

    public static EnumEntries<AlignmentStrategy> getEntries() {
        return $ENTRIES;
    }

    public static AlignmentStrategy valueOf(String str) {
        return (AlignmentStrategy) Enum.valueOf(AlignmentStrategy.class, str);
    }

    public static AlignmentStrategy[] values() {
        return (AlignmentStrategy[]) $VALUES.clone();
    }
}
