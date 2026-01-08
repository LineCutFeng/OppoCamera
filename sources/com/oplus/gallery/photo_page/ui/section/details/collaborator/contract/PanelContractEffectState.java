package com.oplus.gallery.photo_page.ui.section.details.collaborator.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DecorationViewsContract.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/PanelContractEffectState;", "", "(Ljava/lang/String;I)V", "EXPAND_EFFECT_STARTED", "EXPAND_EFFECT_STOPPED", "COLLAPSE_EFFECT_STARTED", "COLLAPSE_EFFECT_STOPPED", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PanelContractEffectState extends Enum<PanelContractEffectState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PanelContractEffectState[] $VALUES;
    public static final PanelContractEffectState EXPAND_EFFECT_STARTED = new PanelContractEffectState("EXPAND_EFFECT_STARTED", 0);
    public static final PanelContractEffectState EXPAND_EFFECT_STOPPED = new PanelContractEffectState("EXPAND_EFFECT_STOPPED", 1);
    public static final PanelContractEffectState COLLAPSE_EFFECT_STARTED = new PanelContractEffectState("COLLAPSE_EFFECT_STARTED", 2);
    public static final PanelContractEffectState COLLAPSE_EFFECT_STOPPED = new PanelContractEffectState("COLLAPSE_EFFECT_STOPPED", 3);

    private static final /* synthetic */ PanelContractEffectState[] $values() {
        return new PanelContractEffectState[]{EXPAND_EFFECT_STARTED, EXPAND_EFFECT_STOPPED, COLLAPSE_EFFECT_STARTED, COLLAPSE_EFFECT_STOPPED};
    }

    static {
        PanelContractEffectState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PanelContractEffectState(String str, int i) {
    }

    public static EnumEntries<PanelContractEffectState> getEntries() {
        return $ENTRIES;
    }

    public static PanelContractEffectState valueOf(String str) {
        return (PanelContractEffectState) Enum.valueOf(PanelContractEffectState.class, str);
    }

    public static PanelContractEffectState[] values() {
        return (PanelContractEffectState[]) $VALUES.clone();
    }
}
