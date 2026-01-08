package com.oplus.gallery.cobox.codec.metadata;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MetadataExtractor.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/codec/metadata/MediaType;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "IMAGE", "AUDIO", "VIDEO", "LIVE_PHOTO", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MediaType extends Enum<MediaType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaType[] $VALUES;
    public static final MediaType UNKNOWN = new MediaType("UNKNOWN", 0);
    public static final MediaType IMAGE = new MediaType("IMAGE", 1);
    public static final MediaType AUDIO = new MediaType("AUDIO", 2);
    public static final MediaType VIDEO = new MediaType("VIDEO", 3);
    public static final MediaType LIVE_PHOTO = new MediaType("LIVE_PHOTO", 4);

    private static final /* synthetic */ MediaType[] $values() {
        return new MediaType[]{UNKNOWN, IMAGE, AUDIO, VIDEO, LIVE_PHOTO};
    }

    static {
        MediaType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MediaType(String str, int i) {
    }

    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}
