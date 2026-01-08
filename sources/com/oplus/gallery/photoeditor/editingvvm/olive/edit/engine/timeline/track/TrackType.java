package com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TrackType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/timeline/track/TrackType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "WATERMARK", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TrackType extends Enum<TrackType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrackType[] $VALUES;
    public static final TrackType VIDEO = new TrackType("VIDEO", 0);
    public static final TrackType AUDIO = new TrackType("AUDIO", 1);
    public static final TrackType WATERMARK = new TrackType("WATERMARK", 2);

    private static final /* synthetic */ TrackType[] $values() {
        return new TrackType[]{VIDEO, AUDIO, WATERMARK};
    }

    static {
        TrackType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TrackType(String str, int i) {
    }

    public static EnumEntries<TrackType> getEntries() {
        return $ENTRIES;
    }

    public static TrackType valueOf(String str) {
        return (TrackType) Enum.valueOf(TrackType.class, str);
    }

    public static TrackType[] values() {
        return (TrackType[]) $VALUES.clone();
    }
}
