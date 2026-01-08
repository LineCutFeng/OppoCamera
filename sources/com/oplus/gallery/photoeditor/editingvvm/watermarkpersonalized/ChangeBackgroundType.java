package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditUiBean.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/ChangeBackgroundType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "DEFAULT", "REMOTE_COLOR", "TEXTURE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ChangeBackgroundType extends Enum<ChangeBackgroundType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChangeBackgroundType[] $VALUES;
    public static final ChangeBackgroundType DEFAULT = new ChangeBackgroundType("DEFAULT", 0, 1);
    public static final ChangeBackgroundType REMOTE_COLOR = new ChangeBackgroundType("REMOTE_COLOR", 1, 2);
    public static final ChangeBackgroundType TEXTURE = new ChangeBackgroundType("TEXTURE", 2, 3);
    private final int type;

    private static final /* synthetic */ ChangeBackgroundType[] $values() {
        return new ChangeBackgroundType[]{DEFAULT, REMOTE_COLOR, TEXTURE};
    }

    static {
        ChangeBackgroundType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ChangeBackgroundType(String str, int i, int i2) {
        this.type = i2;
    }

    public static EnumEntries<ChangeBackgroundType> getEntries() {
        return $ENTRIES;
    }

    public static ChangeBackgroundType valueOf(String str) {
        return (ChangeBackgroundType) Enum.valueOf(ChangeBackgroundType.class, str);
    }

    public static ChangeBackgroundType[] values() {
        return (ChangeBackgroundType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
