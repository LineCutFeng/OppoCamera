package com.oplus.aiunit.vision;

import android.hardware.DataSpace;
import android.hardware.HardwareBuffer;
import androidx.annotation.WorkerThread;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.w58;
import com.oplus.aiunit.vision.xa8;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: VideoTextureFrameProviderImpl.kt */
@SourceDebugExtension({"SMAP\nVideoTextureFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTextureFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoTextureFrameProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n*L\n1#1,215:1\n1#2:216\n41#3,5:217\n*S KotlinDebug\n*F\n+ 1 VideoTextureFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/VideoTextureFrameProviderImpl\n*L\n118#1:217,5\n*E\n"})
/* loaded from: classes8.dex */
public final class lin implements xa8 {

    /* renamed from: a  reason: collision with root package name */
    public final i f6791a;
    public final xj9 b;
    public final Executor c;
    public final lk9 d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final ogn f = new ogn();

    /* compiled from: VideoTextureFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public final class a implements ezl {

        /* renamed from: a  reason: collision with root package name */
        public final w58<?> f6792a;
        public final vyl b;
        public final ehm c;
        public final ehm d;
        public final qyc e;
        public final /* synthetic */ lin f;

        public a(lin lin, i.c cVar, vyl vyl, ehm ehm, ehm ehm2, qyc qyc) {
            Intrinsics.checkNotNullParameter(cVar, "delegatedFrame");
            Intrinsics.checkNotNullParameter(ehm, "presentationTime");
            Intrinsics.checkNotNullParameter(ehm2, "duration");
            Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
            this.f = lin;
            this.f6792a = cVar;
            this.b = vyl;
            this.c = ehm;
            this.d = ehm2;
            this.e = qyc;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
            this.f.d.k(this, syncFenceCompat);
            w58.a.a(this.f6792a);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ezl, com.oplus.aiunit.vision.w58
        /* renamed from: getContent  reason: collision with other method in class */
        public final vyl mo83getContent() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final qyc getMetadata() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.ezl, com.oplus.aiunit.vision.w58
        /* renamed from: getContent */
        public final vyl mo83getContent() {
            return this.b;
        }
    }

    /* compiled from: VideoTextureFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[stop] success";
        }
    }

    public lin(i iVar, xj9 xj9, Executor executor) {
        Intrinsics.checkNotNullParameter(iVar, "frameProviderDelegate");
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(executor, "gxExecutor");
        this.f6791a = iVar;
        this.b = xj9;
        this.c = executor;
        this.d = new lk9(xj9, ContentType.VIDEO);
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final w58 a(ehm ehm) {
        a aVar;
        a aVar2;
        boolean z;
        int i;
        Integer num;
        int i2;
        Integer num2;
        int i3;
        Integer num3;
        int i4;
        Integer num4;
        int i5;
        Integer num5;
        int i6;
        Integer num6;
        int i7;
        Integer num7;
        int i8;
        Integer num8;
        lk9 lk9 = this.d;
        xj9 xj9 = this.b;
        ogn ogn = this.f;
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        gj.a("getVideoFrame");
        try {
            if (this.e.get()) {
                cj.d("VideoTextureFrameProviderImpl", null, nin.INSTANCE, 2);
            } else if (xj9.J4().f() || xj9.J4().b()) {
                i.c k = this.f6791a.a(ehm);
                if (k == null) {
                    cj.d("VideoTextureFrameProviderImpl", null, qin.INSTANCE, 2);
                } else {
                    HardwareBuffer hardwareBuffer = k.f13773a;
                    if (hardwareBuffer == null) {
                        cj.d("VideoTextureFrameProviderImpl", null, rin.INSTANCE, 2);
                    } else {
                        vyl.b a2 = vyl.b.C0523b.a(hardwareBuffer);
                        if (!(!Intrinsics.areEqual(a2, vyl.b.x.d))) {
                            a2 = null;
                        }
                        if (a2 == null) {
                            a2 = vyl.b.v.b;
                        }
                        ezl c = lk9.c(hardwareBuffer.getWidth(), hardwareBuffer.getHeight(), a2);
                        if (c == null) {
                            cj.d("VideoTextureFrameProviderImpl", null, tin.INSTANCE, 2);
                        } else {
                            vyl content = c.mo83getContent();
                            if (content == null) {
                                cj.d("VideoTextureFrameProviderImpl", null, sin.INSTANCE, 2);
                            } else {
                                if (!Intrinsics.areEqual(k.b, c.a())) {
                                    qyc qyc = k.d;
                                    ogn.getClass();
                                    Intrinsics.checkNotNullParameter(qyc, "<set-?>");
                                    ogn.f8046a = qyc;
                                    int a3 = ogn.a();
                                    Integer valueOf = Integer.valueOf(a3);
                                    f65 f65 = f65.f4006a;
                                    int standard = DataSpace.getStandard(valueOf.intValue());
                                    if (standard == 393216 || standard == 458752 || standard == 589824 || standard == 655360 || standard == 720896) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        valueOf = null;
                                    }
                                    if (valueOf != null) {
                                        i = valueOf.intValue();
                                    } else {
                                        i = androidx.hardware.DataSpace.DATASPACE_SRGB;
                                    }
                                    if (a3 != i) {
                                        cj.f("VideoTextureFrameProviderImpl", new min(a3, i));
                                    }
                                    if (!xj9.getResources().d(content, new vj9.d.b(hardwareBuffer, i, false, 4))) {
                                        aVar2 = null;
                                        cj.d("VideoTextureFrameProviderImpl", null, pin.INSTANCE, 2);
                                        lk9.k(c, null);
                                        aVar = aVar2;
                                        return aVar;
                                    }
                                    LinkedList linkedList = tii.d;
                                    tii.b.e(content.o());
                                    Object a4 = ogn.f8046a.a("crop-left");
                                    if (a4 instanceof Integer) {
                                        num = (Integer) a4;
                                    } else {
                                        num = null;
                                    }
                                    int i9 = -1;
                                    if (num != null) {
                                        i2 = num.intValue();
                                    } else {
                                        i2 = -1;
                                    }
                                    Object a5 = ogn.f8046a.a("width");
                                    if (a5 instanceof Integer) {
                                        num2 = (Integer) a5;
                                    } else {
                                        num2 = null;
                                    }
                                    if (num2 != null) {
                                        i3 = num2.intValue();
                                    } else {
                                        i3 = -1;
                                    }
                                    float coerceIn = (float) RangesKt.coerceIn(i2, 0, i3);
                                    Object a6 = ogn.f8046a.a("crop-top");
                                    if (a6 instanceof Integer) {
                                        num3 = (Integer) a6;
                                    } else {
                                        num3 = null;
                                    }
                                    if (num3 != null) {
                                        i4 = num3.intValue();
                                    } else {
                                        i4 = -1;
                                    }
                                    Object a7 = ogn.f8046a.a("height");
                                    if (a7 instanceof Integer) {
                                        num4 = (Integer) a7;
                                    } else {
                                        num4 = null;
                                    }
                                    if (num4 != null) {
                                        i5 = num4.intValue();
                                    } else {
                                        i5 = -1;
                                    }
                                    float coerceIn2 = (float) RangesKt.coerceIn(i4, 0, i5);
                                    Object a8 = ogn.f8046a.a("crop-right");
                                    if (a8 instanceof Integer) {
                                        num5 = (Integer) a8;
                                    } else {
                                        num5 = null;
                                    }
                                    if (num5 != null) {
                                        i6 = num5.intValue();
                                    } else {
                                        i6 = -1;
                                    }
                                    Object a9 = ogn.f8046a.a("width");
                                    if (a9 instanceof Integer) {
                                        num6 = (Integer) a9;
                                    } else {
                                        num6 = null;
                                    }
                                    if (num6 != null) {
                                        i7 = num6.intValue();
                                    } else {
                                        i7 = -1;
                                    }
                                    float coerceIn3 = (float) RangesKt.coerceIn(i6, 0, i7);
                                    Object a10 = ogn.f8046a.a("crop-bottom");
                                    if (a10 instanceof Integer) {
                                        num7 = (Integer) a10;
                                    } else {
                                        num7 = null;
                                    }
                                    if (num7 != null) {
                                        i8 = num7.intValue();
                                    } else {
                                        i8 = -1;
                                    }
                                    Object a11 = ogn.f8046a.a("height");
                                    if (a11 instanceof Integer) {
                                        num8 = (Integer) a11;
                                    } else {
                                        num8 = null;
                                    }
                                    if (num8 != null) {
                                        i9 = num8.intValue();
                                    }
                                    content.y(tii.b.c(coerceIn, coerceIn2, coerceIn3, (float) RangesKt.coerceIn(i8, 0, i9)));
                                }
                                aVar = new a(this, k, content, k.b, k.c, k.d);
                                return aVar;
                            }
                        }
                    }
                }
            } else {
                cj.d("VideoTextureFrameProviderImpl", null, oin.INSTANCE, 2);
            }
            aVar2 = null;
            aVar = aVar2;
            return aVar;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final xa8.a b() {
        return this.f6791a.f13762a;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        Object c;
        synchronized (this) {
            c = this.f6791a.c();
        }
        return c;
    }

    @Override // com.oplus.aiunit.vision.xa8
    @WorkerThread
    public final Object d() {
        return this.f6791a.d();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void e(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
        this.f6791a.e(ehm);
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return this.f6791a.o();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        return this.f6791a.isReady();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
        synchronized (this) {
            if (this.e.compareAndSet(false, true)) {
                this.c.execute(new x4i(this, 5));
                this.f6791a.release();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        boolean stop;
        synchronized (this) {
            this.c.execute(new d41(this, 3));
            cj.a("VideoTextureFrameProviderImpl", b.INSTANCE);
            stop = this.f6791a.stop();
        }
        return stop;
    }
}
