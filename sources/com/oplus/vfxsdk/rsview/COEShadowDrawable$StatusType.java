package com.oplus.vfxsdk.rsview;

import com.client.platform.opensdk.pay.download.resource.LanUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: COEShadowDrawable.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/oplus/vfxsdk/rsview/COEShadowDrawable$StatusType", "", "Lcom/oplus/vfxsdk/rsview/COEShadowDrawable$StatusType;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "STOP", DebugCoroutineInfoImplKt.RUNNING, LanUtils.US.PAUSE, "rsview.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class COEShadowDrawable$StatusType extends Enum<COEShadowDrawable$StatusType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ COEShadowDrawable$StatusType[] $VALUES;
    private final int value;
    public static final COEShadowDrawable$StatusType STOP = new COEShadowDrawable$StatusType("STOP", 0, 0);
    public static final COEShadowDrawable$StatusType RUNNING = new COEShadowDrawable$StatusType(DebugCoroutineInfoImplKt.RUNNING, 1, 1);
    public static final COEShadowDrawable$StatusType PAUSE = new COEShadowDrawable$StatusType(LanUtils.US.PAUSE, 2, 2);

    private static final /* synthetic */ COEShadowDrawable$StatusType[] $values() {
        return new COEShadowDrawable$StatusType[]{STOP, RUNNING, PAUSE};
    }

    static {
        COEShadowDrawable$StatusType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private COEShadowDrawable$StatusType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<COEShadowDrawable$StatusType> getEntries() {
        return $ENTRIES;
    }

    public static COEShadowDrawable$StatusType valueOf(String str) {
        return (COEShadowDrawable$StatusType) Enum.valueOf(COEShadowDrawable$StatusType.class, str);
    }

    public static COEShadowDrawable$StatusType[] values() {
        return (COEShadowDrawable$StatusType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
