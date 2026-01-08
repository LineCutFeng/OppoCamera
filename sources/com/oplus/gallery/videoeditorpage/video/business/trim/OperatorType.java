package com.oplus.gallery.videoeditorpage.video.business.trim;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EffectClipResponder.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/trim/OperatorType;", "", "(Ljava/lang/String;I)V", "SPEED", "SPLIT", "REPLACE", "ADJUST", "DELETE", "SORT", "ADD", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OperatorType extends Enum<OperatorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperatorType[] $VALUES;
    public static final OperatorType SPEED = new OperatorType("SPEED", 0);
    public static final OperatorType SPLIT = new OperatorType("SPLIT", 1);
    public static final OperatorType REPLACE = new OperatorType("REPLACE", 2);
    public static final OperatorType ADJUST = new OperatorType("ADJUST", 3);
    public static final OperatorType DELETE = new OperatorType("DELETE", 4);
    public static final OperatorType SORT = new OperatorType("SORT", 5);
    public static final OperatorType ADD = new OperatorType("ADD", 6);

    private static final /* synthetic */ OperatorType[] $values() {
        return new OperatorType[]{SPEED, SPLIT, REPLACE, ADJUST, DELETE, SORT, ADD};
    }

    static {
        OperatorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperatorType(String str, int i) {
    }

    public static EnumEntries<OperatorType> getEntries() {
        return $ENTRIES;
    }

    public static OperatorType valueOf(String str) {
        return (OperatorType) Enum.valueOf(OperatorType.class, str);
    }

    public static OperatorType[] values() {
        return (OperatorType[]) $VALUES.clone();
    }
}
