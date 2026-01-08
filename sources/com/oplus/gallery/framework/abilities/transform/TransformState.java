package com.oplus.gallery.framework.abilities.transform;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/transform/TransformState;", "", "(Ljava/lang/String;I)V", "IDLE", "START", LanUtils.US.CANCEL, "FINISHED", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TransformState extends Enum<TransformState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransformState[] $VALUES;
    public static final TransformState IDLE = new TransformState("IDLE", 0);
    public static final TransformState START = new TransformState("START", 1);
    public static final TransformState CANCEL = new TransformState(LanUtils.US.CANCEL, 2);
    public static final TransformState FINISHED = new TransformState("FINISHED", 3);

    private static final /* synthetic */ TransformState[] $values() {
        return new TransformState[]{IDLE, START, CANCEL, FINISHED};
    }

    static {
        TransformState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransformState(String str, int i) {
    }

    public static EnumEntries<TransformState> getEntries() {
        return $ENTRIES;
    }

    public static TransformState valueOf(String str) {
        return (TransformState) Enum.valueOf(TransformState.class, str);
    }

    public static TransformState[] values() {
        return (TransformState[]) $VALUES.clone();
    }
}
