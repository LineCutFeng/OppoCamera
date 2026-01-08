package com.oplus.gallery.foundation;

import android.hardware.HardwareBuffer;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.neb;
import com.oplus.aiunit.vision.r1a;
import com.oplus.aiunit.vision.s1a;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HwbPool.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u001d\b\u0002\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0007R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rj\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/foundation/HwbPool;", "", "Lcom/oplus/aiunit/vision/r1a;", "key", "Landroid/hardware/HardwareBuffer;", "obtain", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "", "reuse", "clean", "Lcom/oplus/aiunit/vision/neb;", "Lcom/oplus/aiunit/vision/s1a;", "pool", "Lcom/oplus/aiunit/vision/neb;", "<init>", "(Ljava/lang/String;ILcom/oplus/aiunit/vision/neb;)V", "Companion", "b", "DEFAULT", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class HwbPool extends Enum<HwbPool> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HwbPool[] $VALUES;
    private static final String TAG = "HwbPool";
    private final neb<r1a, s1a> pool;
    public static final HwbPool DEFAULT = new HwbPool("DEFAULT", 0, new neb(2, a.INSTANCE));
    public static final b Companion = new b();

    /* compiled from: HwbPool.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<r1a, s1a> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final s1a invoke(r1a r1a) {
            Intrinsics.checkNotNullParameter(r1a, "it");
            HardwareBuffer create = HardwareBuffer.create(r1a.f9237a, r1a.b, r1a.c, r1a.d, r1a.e);
            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
            return new s1a(create);
        }
    }

    /* compiled from: HwbPool.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    /* compiled from: HwbPool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ r1a $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(r1a r1a, Throwable th) {
            super(0);
            this.$key = r1a;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "the key is supported but the buffer cannot be obtained, hwbKey = " + this.$key + ", throwable " + this.$it;
        }
    }

    private static final /* synthetic */ HwbPool[] $values() {
        return new HwbPool[]{DEFAULT};
    }

    static {
        HwbPool[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HwbPool(String str, int i, neb neb) {
        this.pool = neb;
    }

    public static EnumEntries<HwbPool> getEntries() {
        return $ENTRIES;
    }

    public static HwbPool valueOf(String str) {
        return (HwbPool) Enum.valueOf(HwbPool.class, str);
    }

    public static HwbPool[] values() {
        return (HwbPool[]) $VALUES.clone();
    }

    public final void clean() {
        this.pool.a();
    }

    public final HardwareBuffer obtain(r1a r1a) {
        Object obj;
        HardwareBuffer hardwareBuffer;
        Intrinsics.checkNotNullParameter(r1a, "key");
        HardwareBuffer hardwareBuffer2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (!h01.b() || !HardwareBuffer.isSupported(r1a.f9237a, r1a.b, r1a.c, r1a.d, r1a.e)) {
                hardwareBuffer = null;
            } else {
                hardwareBuffer = this.pool.b(r1a).f9718a;
            }
            obj = Result.m99constructorimpl(hardwareBuffer);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.H(TAG, 3, new c(r1a, r1));
        }
        if (!Result.m105isFailureimpl(obj)) {
            hardwareBuffer2 = obj;
        }
        return hardwareBuffer2;
    }

    public final void reuse(HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.pool.c(new r1a(hardwareBuffer.getWidth(), hardwareBuffer.getHeight(), hardwareBuffer.getFormat(), hardwareBuffer.getLayers(), hardwareBuffer.getUsage()), new s1a(hardwareBuffer));
    }
}
