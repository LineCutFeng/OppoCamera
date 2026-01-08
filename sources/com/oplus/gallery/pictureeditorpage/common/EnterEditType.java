package com.oplus.gallery.pictureeditorpage.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EnterEditTypeKit.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/common/EnterEditType;", "", "(Ljava/lang/String;I)V", "PHOTO_DEFAULT", "PHOTO_AIIDPHOTO", "PHOTO_ENHANCE_TEXT", "PHOTO_SUPER_TEXT", "PHOTO_PORTRAIT_BLUR", "PHOTO_GIF", "PHOTO_WATER_MARK", "PHOTO_GROUP_PHOTO", "EXTERNAL_DOODLE", "EXTERNAL_AI_REPAIR", "EXTERNAL_AI_ID_PHOTO", "EXTERNAL_AI_ELIMINATION", "EXTERNAL_AI_GROUP_PHOTO", "EXTERNAL_DROP_PICTURE", "EXTERNAL_AI_BEST_TAKE", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EnterEditType extends Enum<EnterEditType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnterEditType[] $VALUES;
    public static final EnterEditType PHOTO_DEFAULT = new EnterEditType("PHOTO_DEFAULT", 0);
    public static final EnterEditType PHOTO_AIIDPHOTO = new EnterEditType("PHOTO_AIIDPHOTO", 1);
    public static final EnterEditType PHOTO_ENHANCE_TEXT = new EnterEditType("PHOTO_ENHANCE_TEXT", 2);
    public static final EnterEditType PHOTO_SUPER_TEXT = new EnterEditType("PHOTO_SUPER_TEXT", 3);
    public static final EnterEditType PHOTO_PORTRAIT_BLUR = new EnterEditType("PHOTO_PORTRAIT_BLUR", 4);
    public static final EnterEditType PHOTO_GIF = new EnterEditType("PHOTO_GIF", 5);
    public static final EnterEditType PHOTO_WATER_MARK = new EnterEditType("PHOTO_WATER_MARK", 6);
    public static final EnterEditType PHOTO_GROUP_PHOTO = new EnterEditType("PHOTO_GROUP_PHOTO", 7);
    public static final EnterEditType EXTERNAL_DOODLE = new EnterEditType("EXTERNAL_DOODLE", 8);
    public static final EnterEditType EXTERNAL_AI_REPAIR = new EnterEditType("EXTERNAL_AI_REPAIR", 9);
    public static final EnterEditType EXTERNAL_AI_ID_PHOTO = new EnterEditType("EXTERNAL_AI_ID_PHOTO", 10);
    public static final EnterEditType EXTERNAL_AI_ELIMINATION = new EnterEditType("EXTERNAL_AI_ELIMINATION", 11);
    public static final EnterEditType EXTERNAL_AI_GROUP_PHOTO = new EnterEditType("EXTERNAL_AI_GROUP_PHOTO", 12);
    public static final EnterEditType EXTERNAL_DROP_PICTURE = new EnterEditType("EXTERNAL_DROP_PICTURE", 13);
    public static final EnterEditType EXTERNAL_AI_BEST_TAKE = new EnterEditType("EXTERNAL_AI_BEST_TAKE", 14);

    private static final /* synthetic */ EnterEditType[] $values() {
        return new EnterEditType[]{PHOTO_DEFAULT, PHOTO_AIIDPHOTO, PHOTO_ENHANCE_TEXT, PHOTO_SUPER_TEXT, PHOTO_PORTRAIT_BLUR, PHOTO_GIF, PHOTO_WATER_MARK, PHOTO_GROUP_PHOTO, EXTERNAL_DOODLE, EXTERNAL_AI_REPAIR, EXTERNAL_AI_ID_PHOTO, EXTERNAL_AI_ELIMINATION, EXTERNAL_AI_GROUP_PHOTO, EXTERNAL_DROP_PICTURE, EXTERNAL_AI_BEST_TAKE};
    }

    static {
        EnterEditType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EnterEditType(String str, int i) {
    }

    public static EnumEntries<EnterEditType> getEntries() {
        return $ENTRIES;
    }

    public static EnterEditType valueOf(String str) {
        return (EnterEditType) Enum.valueOf(EnterEditType.class, str);
    }

    public static EnterEditType[] values() {
        return (EnterEditType[]) $VALUES.clone();
    }
}
