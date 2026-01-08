package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.os.Build;
import com.oplus.aiunit.vision.vi9;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxHardwareBufferWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxHardwareBufferWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxHardwareBufferWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxHardwareBufferWorkerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes8.dex */
public final class xi9 implements wi9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f12131a;

    /* compiled from: GxHardwareBufferWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements vi9 {
        public final AtomicReference<HardwareBuffer> c;

        public a(HardwareBuffer hardwareBuffer) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            this.c = new AtomicReference<>(hardwareBuffer);
        }

        @Override // com.oplus.aiunit.vision.vi9
        public final HardwareBuffer getHardwareBuffer() {
            return this.c.get();
        }

        @Override // com.oplus.aiunit.vision.uj9
        public final int u() {
            int i;
            HardwareBuffer hardwareBuffer = getHardwareBuffer();
            boolean z = false;
            if (hardwareBuffer != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    z = true;
                }
                if (z) {
                    i = (int) hardwareBuffer.getId();
                } else {
                    i = hardwareBuffer.hashCode();
                }
                return i;
            }
            vi9.a.c.getClass();
            return 0;
        }
    }

    public xi9(fh9 fh9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        this.f12131a = fh9;
    }

    @Override // com.oplus.aiunit.vision.wi9
    public final vi9 e(int i, int i2, int i3, long j) {
        vi9.a aVar;
        try {
            Result.Companion companion = Result.Companion;
            aVar = Result.m99constructorimpl(new a(this.f12131a.getHardwareBuffer().a(i, i2, i3, 1, j)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            aVar = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(aVar);
        if (r8 != null) {
            cj.c("GxHardwareBufferWorkerImpl", r8, new yi9(i, i2, i3, 1, j));
        }
        vi9.a aVar2 = vi9.a.c;
        if (Result.m105isFailureimpl(aVar)) {
            aVar = aVar2;
        }
        return (vi9) aVar;
    }

    @Override // com.oplus.aiunit.vision.wi9
    public final void s(vi9 vi9) {
        vi9.a aVar;
        a aVar2;
        Intrinsics.checkNotNullParameter(vi9, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        if (vi9 instanceof vi9.a) {
            aVar = (vi9.a) vi9;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            if (vi9 instanceof a) {
                aVar2 = (a) vi9;
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                HardwareBuffer andSet = aVar2.c.getAndSet(null);
                if (andSet != null) {
                    this.f12131a.getHardwareBuffer().b(andSet);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("GxHardwareBuffer(" + vi9 + ") not controlled by GxHardwareBufferWorker, Check coding");
        }
    }
}
