package com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IEdit.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/base/SizeChangeFrom;", "", "(Ljava/lang/String;I)V", "TRANSFORM", "FOV", "REMOVE_WATERMARK", "ADD_WATERMARK", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SizeChangeFrom extends Enum<SizeChangeFrom> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SizeChangeFrom[] $VALUES;
    public static final SizeChangeFrom TRANSFORM = new SizeChangeFrom("TRANSFORM", 0);
    public static final SizeChangeFrom FOV = new SizeChangeFrom("FOV", 1);
    public static final SizeChangeFrom REMOVE_WATERMARK = new SizeChangeFrom("REMOVE_WATERMARK", 2);
    public static final SizeChangeFrom ADD_WATERMARK = new SizeChangeFrom("ADD_WATERMARK", 3);

    private static final /* synthetic */ SizeChangeFrom[] $values() {
        return new SizeChangeFrom[]{TRANSFORM, FOV, REMOVE_WATERMARK, ADD_WATERMARK};
    }

    static {
        SizeChangeFrom[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SizeChangeFrom(String str, int i) {
    }

    public static EnumEntries<SizeChangeFrom> getEntries() {
        return $ENTRIES;
    }

    public static SizeChangeFrom valueOf(String str) {
        return (SizeChangeFrom) Enum.valueOf(SizeChangeFrom.class, str);
    }

    public static SizeChangeFrom[] values() {
        return (SizeChangeFrom[]) $VALUES.clone();
    }
}
