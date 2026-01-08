package com.oplus.gallery.basebiz.transition;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoPageTransitionManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/transition/TransitionAnimStrategy;", "", "(Ljava/lang/String;I)V", "NORMAL", "RENDER", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class TransitionAnimStrategy extends Enum<TransitionAnimStrategy> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransitionAnimStrategy[] $VALUES;
    public static final TransitionAnimStrategy NORMAL = new TransitionAnimStrategy("NORMAL", 0);
    public static final TransitionAnimStrategy RENDER = new TransitionAnimStrategy("RENDER", 1);

    private static final /* synthetic */ TransitionAnimStrategy[] $values() {
        return new TransitionAnimStrategy[]{NORMAL, RENDER};
    }

    static {
        TransitionAnimStrategy[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransitionAnimStrategy(String str, int i) {
    }

    public static EnumEntries<TransitionAnimStrategy> getEntries() {
        return $ENTRIES;
    }

    public static TransitionAnimStrategy valueOf(String str) {
        return (TransitionAnimStrategy) Enum.valueOf(TransitionAnimStrategy.class, str);
    }

    public static TransitionAnimStrategy[] values() {
        return (TransitionAnimStrategy[]) $VALUES.clone();
    }
}
