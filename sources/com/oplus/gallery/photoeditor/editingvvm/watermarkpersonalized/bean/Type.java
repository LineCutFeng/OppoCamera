package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditPictureItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/bean/Type;", "", "(Ljava/lang/String;I)V", "PICTURE_NONE", "PICTURE_BUILT_IN", "PICTURE_REMOTE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Type extends Enum<Type> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Type[] $VALUES;
    public static final Type PICTURE_NONE = new Type("PICTURE_NONE", 0);
    public static final Type PICTURE_BUILT_IN = new Type("PICTURE_BUILT_IN", 1);
    public static final Type PICTURE_REMOTE = new Type("PICTURE_REMOTE", 2);

    private static final /* synthetic */ Type[] $values() {
        return new Type[]{PICTURE_NONE, PICTURE_BUILT_IN, PICTURE_REMOTE};
    }

    static {
        Type[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Type(String str, int i) {
    }

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }
}
