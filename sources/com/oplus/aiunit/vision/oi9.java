package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxFrameBuffer.kt */
/* loaded from: classes8.dex */
public final class oi9 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final vj9 f8067a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final a c;

    /* compiled from: GxFrameBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public HardwareBuffer f8068a;
        public final asi b;
        public final vyl c;
        public final bs7 d;

        public a(HardwareBuffer hardwareBuffer, asi.c cVar, vyl vyl, bs7 bs7) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
            Intrinsics.checkNotNullParameter(cVar, "renderTarget");
            Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            Intrinsics.checkNotNullParameter(bs7, "fbo");
            this.f8068a = hardwareBuffer;
            this.b = cVar;
            this.c = vyl;
            this.d = bs7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f8068a, aVar.f8068a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f8068a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            HardwareBuffer hardwareBuffer = this.f8068a;
            return "GxResRecord(hardwareBuffer=" + hardwareBuffer + ", renderTarget=" + this.b + ", texture=" + this.c + ", fbo=" + this.d + ")";
        }
    }

    /* compiled from: GxFrameBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ oi9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(oi9 oi9) {
            super(0);
            this.this$0 = oi9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            oi9 oi9 = this.this$0;
            return "[makeCurrent] closed " + oi9 + ", can't use again, check coding!";
        }
    }

    /* compiled from: GxFrameBuffer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ oi9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(oi9 oi9) {
            super(0);
            this.this$0 = oi9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a aVar = this.this$0.c;
            return "[makeCurrent] invalid gxResRecord=" + aVar + " but not closed, check coding!";
        }
    }

    public oi9(vj9 vj9, HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(vj9, "gxResources");
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.f8067a = vj9;
        hardwareBuffer.getWidth();
        hardwareBuffer.getHeight();
        vyl.b.C0523b.a(hardwareBuffer);
        vyl vyl = vyl.e.b;
        if (!vyl.isValid()) {
            throw new IllegalArgumentException("Failed to create " + vyl + " from " + hardwareBuffer);
        } else if (vj9.d(vyl, new vj9.d.b(hardwareBuffer, 0, false, 6))) {
            bs7 l = vj9.l(MapsKt.mapOf(TuplesKt.to(bs7.a.C0121a.b, CollectionsKt.listOf(vyl))));
            if (l.isValid()) {
                this.c = new a(hardwareBuffer, new asi.c(vj9, hardwareBuffer.getWidth(), hardwareBuffer.getHeight(), l, CollectionsKt.listOf(vyl)), vyl, l);
                return;
            }
            vj9.h(vyl);
            throw new IllegalArgumentException("Failed to create " + l + " from " + vyl);
        } else {
            vj9.h(vyl);
            throw new IllegalArgumentException("Failed to bind " + hardwareBuffer + " onto " + vyl);
        }
    }

    public final boolean a() {
        boolean z;
        if (isClosed()) {
            cj.g("GxFrameBuffer", null, new b(this));
            return false;
        }
        a aVar = this.c;
        boolean isValid = aVar.c.isValid();
        bs7 bs7 = aVar.d;
        if (!isValid || !bs7.isValid()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            cj.d("GxFrameBuffer", null, new c(this), 2);
            return false;
        }
        GLES20.glBindFramebuffer(36160, bs7.u());
        return true;
    }

    public final void c(HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        if (isClosed()) {
            cj.g("GxFrameBuffer", null, new pi9(this));
            return;
        }
        int width = hardwareBuffer.getWidth();
        a aVar = this.c;
        if (width == aVar.f8068a.getWidth() && hardwareBuffer.getHeight() == aVar.f8068a.getHeight() && hardwareBuffer.getFormat() == aVar.f8068a.getFormat()) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "<set-?>");
            aVar.f8068a = hardwareBuffer;
            this.f8067a.d(aVar.c, new vj9.d.b(hardwareBuffer, 0, false, 6));
            return;
        }
        cj.g("GxFrameBuffer", null, new qi9(hardwareBuffer, this));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b.compareAndSet(false, true)) {
            a aVar = this.c;
            bs7 bs7 = aVar.d;
            vj9 vj9 = this.f8067a;
            vj9.v(bs7);
            vj9.h(aVar.c);
        }
    }

    public final boolean isClosed() {
        return this.b.get();
    }

    @Override // java.lang.Object
    public final String toString() {
        boolean isClosed = isClosed();
        return "GxFrameBuffer(isClosed=" + isClosed + ", gxResRecord=" + this.c + ", gxResources=" + this.f8067a + ")";
    }
}
