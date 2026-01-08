package com.oplus.gallery.business_lib.model.data.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* compiled from: PhotoPresentType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/config/PhotoPresentType;", "", "", "value", "presentTypeValue", "I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NIL", "IMMERSE", "DATE", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoPresentType extends Enum<PhotoPresentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPresentType[] $VALUES;
    private final int presentTypeValue;
    public static final PhotoPresentType NIL = new PhotoPresentType("NIL", 0, -1);
    public static final PhotoPresentType IMMERSE = new PhotoPresentType("IMMERSE", 1, 0);
    public static final PhotoPresentType DATE = new PhotoPresentType("DATE", 2, 1);
    public static final a Companion = new a();

    /* compiled from: PhotoPresentType.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ PhotoPresentType[] $values() {
        return new PhotoPresentType[]{NIL, IMMERSE, DATE};
    }

    static {
        PhotoPresentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoPresentType(String str, int i, int i2) {
        this.presentTypeValue = i2;
    }

    public static EnumEntries<PhotoPresentType> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPresentType valueOf(String str) {
        return (PhotoPresentType) Enum.valueOf(PhotoPresentType.class, str);
    }

    @JvmStatic
    public static final PhotoPresentType valueToType(int i) {
        Companion.getClass();
        PhotoPresentType photoPresentType = IMMERSE;
        if (i == photoPresentType.value()) {
            return photoPresentType;
        }
        PhotoPresentType photoPresentType2 = DATE;
        if (i == photoPresentType2.value()) {
            return photoPresentType2;
        }
        return NIL;
    }

    public static PhotoPresentType[] values() {
        return (PhotoPresentType[]) $VALUES.clone();
    }

    public final int value() {
        return this.presentTypeValue;
    }
}
