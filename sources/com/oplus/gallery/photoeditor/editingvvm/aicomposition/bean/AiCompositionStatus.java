package com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiCompositionStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/bean/AiCompositionStatus;", "", "(Ljava/lang/String;I)V", "IDLE", "INIT_ING", "INIT_DONE", "ALGO_START", "ALGO_DONE", "ANIM_START", "ANIM_DONE", "DONE_FOR_USE_OPT", "EXITING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AiCompositionStatus extends Enum<AiCompositionStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCompositionStatus[] $VALUES;
    public static final AiCompositionStatus IDLE = new AiCompositionStatus("IDLE", 0);
    public static final AiCompositionStatus INIT_ING = new AiCompositionStatus("INIT_ING", 1);
    public static final AiCompositionStatus INIT_DONE = new AiCompositionStatus("INIT_DONE", 2);
    public static final AiCompositionStatus ALGO_START = new AiCompositionStatus("ALGO_START", 3);
    public static final AiCompositionStatus ALGO_DONE = new AiCompositionStatus("ALGO_DONE", 4);
    public static final AiCompositionStatus ANIM_START = new AiCompositionStatus("ANIM_START", 5);
    public static final AiCompositionStatus ANIM_DONE = new AiCompositionStatus("ANIM_DONE", 6);
    public static final AiCompositionStatus DONE_FOR_USE_OPT = new AiCompositionStatus("DONE_FOR_USE_OPT", 7);
    public static final AiCompositionStatus EXITING = new AiCompositionStatus("EXITING", 8);

    private static final /* synthetic */ AiCompositionStatus[] $values() {
        return new AiCompositionStatus[]{IDLE, INIT_ING, INIT_DONE, ALGO_START, ALGO_DONE, ANIM_START, ANIM_DONE, DONE_FOR_USE_OPT, EXITING};
    }

    static {
        AiCompositionStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiCompositionStatus(String str, int i) {
    }

    public static EnumEntries<AiCompositionStatus> getEntries() {
        return $ENTRIES;
    }

    public static AiCompositionStatus valueOf(String str) {
        return (AiCompositionStatus) Enum.valueOf(AiCompositionStatus.class, str);
    }

    public static AiCompositionStatus[] values() {
        return (AiCompositionStatus[]) $VALUES.clone();
    }
}
