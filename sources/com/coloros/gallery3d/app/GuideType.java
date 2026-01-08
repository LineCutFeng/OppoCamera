package com.coloros.gallery3d.app;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MainActivity.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/coloros/gallery3d/app/GuideType;", "", "(Ljava/lang/String;I)V", "GOOGLE_PHOTO", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GuideType extends Enum<GuideType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideType[] $VALUES;
    public static final GuideType GOOGLE_PHOTO = new GuideType("GOOGLE_PHOTO", 0);

    private static final /* synthetic */ GuideType[] $values() {
        return new GuideType[]{GOOGLE_PHOTO};
    }

    static {
        GuideType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GuideType(String str, int i) {
    }

    public static EnumEntries<GuideType> getEntries() {
        return $ENTRIES;
    }

    public static GuideType valueOf(String str) {
        return (GuideType) Enum.valueOf(GuideType.class, str);
    }

    public static GuideType[] values() {
        return (GuideType[]) $VALUES.clone();
    }
}
