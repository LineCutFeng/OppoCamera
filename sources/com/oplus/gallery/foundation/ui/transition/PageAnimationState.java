package com.oplus.gallery.foundation.ui.transition;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PageImageTransitionManager.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/ui/transition/PageAnimationState;", "", "(Ljava/lang/String;I)V", "INIT", "ENTER_RUNNING", "ENTER_END", "EXIT_RUNNING", "EXIT_END", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PageAnimationState extends Enum<PageAnimationState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageAnimationState[] $VALUES;
    public static final PageAnimationState INIT = new PageAnimationState("INIT", 0);
    public static final PageAnimationState ENTER_RUNNING = new PageAnimationState("ENTER_RUNNING", 1);
    public static final PageAnimationState ENTER_END = new PageAnimationState("ENTER_END", 2);
    public static final PageAnimationState EXIT_RUNNING = new PageAnimationState("EXIT_RUNNING", 3);
    public static final PageAnimationState EXIT_END = new PageAnimationState("EXIT_END", 4);

    private static final /* synthetic */ PageAnimationState[] $values() {
        return new PageAnimationState[]{INIT, ENTER_RUNNING, ENTER_END, EXIT_RUNNING, EXIT_END};
    }

    static {
        PageAnimationState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PageAnimationState(String str, int i) {
    }

    public static EnumEntries<PageAnimationState> getEntries() {
        return $ENTRIES;
    }

    public static PageAnimationState valueOf(String str) {
        return (PageAnimationState) Enum.valueOf(PageAnimationState.class, str);
    }

    public static PageAnimationState[] values() {
        return (PageAnimationState[]) $VALUES.clone();
    }
}
