package com.oplus.gallery.videoeditorpage.video.business.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: EditorTransformVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformVMState;", "", "(Ljava/lang/String;I)V", "STARTING", DebugCoroutineInfoImplKt.RUNNING, "STOPPING", "STOPPED", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class EditorTransformVMState extends Enum<EditorTransformVMState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditorTransformVMState[] $VALUES;
    public static final EditorTransformVMState STARTING = new EditorTransformVMState("STARTING", 0);
    public static final EditorTransformVMState RUNNING = new EditorTransformVMState(DebugCoroutineInfoImplKt.RUNNING, 1);
    public static final EditorTransformVMState STOPPING = new EditorTransformVMState("STOPPING", 2);
    public static final EditorTransformVMState STOPPED = new EditorTransformVMState("STOPPED", 3);

    private static final /* synthetic */ EditorTransformVMState[] $values() {
        return new EditorTransformVMState[]{STARTING, RUNNING, STOPPING, STOPPED};
    }

    static {
        EditorTransformVMState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditorTransformVMState(String str, int i) {
    }

    public static EnumEntries<EditorTransformVMState> getEntries() {
        return $ENTRIES;
    }

    public static EditorTransformVMState valueOf(String str) {
        return (EditorTransformVMState) Enum.valueOf(EditorTransformVMState.class, str);
    }

    public static EditorTransformVMState[] values() {
        return (EditorTransformVMState[]) $VALUES.clone();
    }
}
