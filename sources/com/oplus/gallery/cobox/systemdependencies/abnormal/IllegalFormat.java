package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/IllegalFormat;", "", "(Ljava/lang/String;I)V", "ASSET_FORMAT_VIDEO_CODEC", "ASSET_FORMAT_AUDIO_CODEC", "ASSET_FORMAT_IMAGE_CODEC", "ASSET_FORMAT_CONTAINER", "ASSET_FORMAT_WATERMARK_TYPE", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class IllegalFormat extends Enum<IllegalFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IllegalFormat[] $VALUES;
    public static final IllegalFormat ASSET_FORMAT_VIDEO_CODEC = new IllegalFormat("ASSET_FORMAT_VIDEO_CODEC", 0);
    public static final IllegalFormat ASSET_FORMAT_AUDIO_CODEC = new IllegalFormat("ASSET_FORMAT_AUDIO_CODEC", 1);
    public static final IllegalFormat ASSET_FORMAT_IMAGE_CODEC = new IllegalFormat("ASSET_FORMAT_IMAGE_CODEC", 2);
    public static final IllegalFormat ASSET_FORMAT_CONTAINER = new IllegalFormat("ASSET_FORMAT_CONTAINER", 3);
    public static final IllegalFormat ASSET_FORMAT_WATERMARK_TYPE = new IllegalFormat("ASSET_FORMAT_WATERMARK_TYPE", 4);

    private static final /* synthetic */ IllegalFormat[] $values() {
        return new IllegalFormat[]{ASSET_FORMAT_VIDEO_CODEC, ASSET_FORMAT_AUDIO_CODEC, ASSET_FORMAT_IMAGE_CODEC, ASSET_FORMAT_CONTAINER, ASSET_FORMAT_WATERMARK_TYPE};
    }

    static {
        IllegalFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IllegalFormat(String str, int i) {
    }

    public static EnumEntries<IllegalFormat> getEntries() {
        return $ENTRIES;
    }

    public static IllegalFormat valueOf(String str) {
        return (IllegalFormat) Enum.valueOf(IllegalFormat.class, str);
    }

    public static IllegalFormat[] values() {
        return (IllegalFormat[]) $VALUES.clone();
    }
}
