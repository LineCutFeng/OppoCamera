package com.oplus.gallery.basebiz.transition;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPageTransition.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/AnimateStyle;", "", "(Ljava/lang/String;I)V", "FADE", "NONE", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AnimateStyle extends Enum<AnimateStyle> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimateStyle[] $VALUES;
    public static final AnimateStyle FADE = new AnimateStyle("FADE", 0);
    public static final AnimateStyle NONE = new AnimateStyle("NONE", 1);

    private static final /* synthetic */ AnimateStyle[] $values() {
        return new AnimateStyle[]{FADE, NONE};
    }

    static {
        AnimateStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimateStyle(String str, int i) {
    }

    public static EnumEntries<AnimateStyle> getEntries() {
        return $ENTRIES;
    }

    public static AnimateStyle valueOf(String str) {
        return (AnimateStyle) Enum.valueOf(AnimateStyle.class, str);
    }

    public static AnimateStyle[] values() {
        return (AnimateStyle[]) $VALUES.clone();
    }
}
