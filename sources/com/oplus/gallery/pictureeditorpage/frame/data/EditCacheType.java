package com.oplus.gallery.pictureeditorpage.frame.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditCacheEntry.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/frame/data/EditCacheType;", "", "(Ljava/lang/String;I)V", "HDR_IMAGE", "PORTRAIT_BLUR_LHDR", "TEXTURE", "OLIVE_PHOTO", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EditCacheType extends Enum<EditCacheType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditCacheType[] $VALUES;
    public static final EditCacheType HDR_IMAGE = new EditCacheType("HDR_IMAGE", 0);
    public static final EditCacheType PORTRAIT_BLUR_LHDR = new EditCacheType("PORTRAIT_BLUR_LHDR", 1);
    public static final EditCacheType TEXTURE = new EditCacheType("TEXTURE", 2);
    public static final EditCacheType OLIVE_PHOTO = new EditCacheType("OLIVE_PHOTO", 3);

    private static final /* synthetic */ EditCacheType[] $values() {
        return new EditCacheType[]{HDR_IMAGE, PORTRAIT_BLUR_LHDR, TEXTURE, OLIVE_PHOTO};
    }

    static {
        EditCacheType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditCacheType(String str, int i) {
    }

    public static EnumEntries<EditCacheType> getEntries() {
        return $ENTRIES;
    }

    public static EditCacheType valueOf(String str) {
        return (EditCacheType) Enum.valueOf(EditCacheType.class, str);
    }

    public static EditCacheType[] values() {
        return (EditCacheType[]) $VALUES.clone();
    }
}
