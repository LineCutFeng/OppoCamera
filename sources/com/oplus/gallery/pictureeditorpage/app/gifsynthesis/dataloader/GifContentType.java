package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: GifContentFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/dataloader/GifContentType;", "", "(Ljava/lang/String;I)V", "MicroThumbnail", "PreviewThumbnail", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GifContentType extends Enum<GifContentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GifContentType[] $VALUES;
    public static final GifContentType MicroThumbnail = new GifContentType("MicroThumbnail", 0);
    public static final GifContentType PreviewThumbnail = new GifContentType("PreviewThumbnail", 1);

    private static final /* synthetic */ GifContentType[] $values() {
        return new GifContentType[]{MicroThumbnail, PreviewThumbnail};
    }

    static {
        GifContentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GifContentType(String str, int i) {
    }

    public static EnumEntries<GifContentType> getEntries() {
        return $ENTRIES;
    }

    public static GifContentType valueOf(String str) {
        return (GifContentType) Enum.valueOf(GifContentType.class, str);
    }

    public static GifContentType[] values() {
        return (GifContentType[]) $VALUES.clone();
    }
}
