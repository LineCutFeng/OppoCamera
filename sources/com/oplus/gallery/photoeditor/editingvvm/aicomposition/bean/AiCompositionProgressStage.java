package com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiCompositionProgressStage.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/bean/AiCompositionProgressStage;", "", "(Ljava/lang/String;I)V", "IDLE", "STAGE_ADJUST", "STAGE_FILTER", "STAGE_COMPOSITION", "DONE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AiCompositionProgressStage extends Enum<AiCompositionProgressStage> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCompositionProgressStage[] $VALUES;
    public static final AiCompositionProgressStage IDLE = new AiCompositionProgressStage("IDLE", 0);
    public static final AiCompositionProgressStage STAGE_ADJUST = new AiCompositionProgressStage("STAGE_ADJUST", 1);
    public static final AiCompositionProgressStage STAGE_FILTER = new AiCompositionProgressStage("STAGE_FILTER", 2);
    public static final AiCompositionProgressStage STAGE_COMPOSITION = new AiCompositionProgressStage("STAGE_COMPOSITION", 3);
    public static final AiCompositionProgressStage DONE = new AiCompositionProgressStage("DONE", 4);

    private static final /* synthetic */ AiCompositionProgressStage[] $values() {
        return new AiCompositionProgressStage[]{IDLE, STAGE_ADJUST, STAGE_FILTER, STAGE_COMPOSITION, DONE};
    }

    static {
        AiCompositionProgressStage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiCompositionProgressStage(String str, int i) {
    }

    public static EnumEntries<AiCompositionProgressStage> getEntries() {
        return $ENTRIES;
    }

    public static AiCompositionProgressStage valueOf(String str) {
        return (AiCompositionProgressStage) Enum.valueOf(AiCompositionProgressStage.class, str);
    }

    public static AiCompositionProgressStage[] values() {
        return (AiCompositionProgressStage[]) $VALUES.clone();
    }
}
