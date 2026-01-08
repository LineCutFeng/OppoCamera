package com.oplus.gallery.photo_page.ui.section.liftandshift;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ILnSEffect.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/liftandshift/EffectState;", "", "(Ljava/lang/String;I)V", "UNINIT", "INITIALIZING", "INIT_FINISHED", "SHOW", "HIDE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class EffectState extends Enum<EffectState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EffectState[] $VALUES;
    public static final EffectState UNINIT = new EffectState("UNINIT", 0);
    public static final EffectState INITIALIZING = new EffectState("INITIALIZING", 1);
    public static final EffectState INIT_FINISHED = new EffectState("INIT_FINISHED", 2);
    public static final EffectState SHOW = new EffectState("SHOW", 3);
    public static final EffectState HIDE = new EffectState("HIDE", 4);

    private static final /* synthetic */ EffectState[] $values() {
        return new EffectState[]{UNINIT, INITIALIZING, INIT_FINISHED, SHOW, HIDE};
    }

    static {
        EffectState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EffectState(String str, int i) {
    }

    public static EnumEntries<EffectState> getEntries() {
        return $ENTRIES;
    }

    public static EffectState valueOf(String str) {
        return (EffectState) Enum.valueOf(EffectState.class, str);
    }

    public static EffectState[] values() {
        return (EffectState[]) $VALUES.clone();
    }
}
