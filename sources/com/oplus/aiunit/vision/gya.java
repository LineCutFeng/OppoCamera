package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.xa8;
import com.oplus.gallery.cobox.codec.frameprovider.impl.h;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ImageTextureFrameProviderImpl.kt */
@SourceDebugExtension({"SMAP\nImageTextureFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTextureFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/ImageTextureFrameProviderImpl\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n41#2,5:211\n1#3:216\n*S KotlinDebug\n*F\n+ 1 ImageTextureFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/ImageTextureFrameProviderImpl\n*L\n91#1:211,5\n*E\n"})
/* loaded from: classes8.dex */
public final class gya implements xa8 {

    /* renamed from: a  reason: collision with root package name */
    public final h f4843a;
    public final xj9 b;
    public final Executor c;
    public final AtomicReference<vyl> d = new AtomicReference<>();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final oua f = new oua();
    public int g = -1;

    /* compiled from: ImageTextureFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public final class a implements ezl {

        /* renamed from: a  reason: collision with root package name */
        public final w58<?> f4844a;
        public final vyl b;
        public final ehm c;
        public final ehm d;
        public final qyc e;

        public a(h.a aVar, vyl vyl, ehm ehm, ehm ehm2, qyc qyc) {
            Intrinsics.checkNotNullParameter(aVar, "delegatedFrame");
            Intrinsics.checkNotNullParameter(ehm, "presentationTime");
            Intrinsics.checkNotNullParameter(ehm2, "duration");
            Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
            this.f4844a = aVar;
            this.b = vyl;
            this.c = ehm;
            this.d = ehm2;
            this.e = qyc;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            return this.c;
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

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
        }
    }

    /* compiled from: ImageTextureFrameProviderImpl.kt */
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

    public gya(h hVar, xj9 xj9, Executor executor) {
        Intrinsics.checkNotNullParameter(hVar, "frameProviderDelegate");
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(executor, "gxExecutor");
        this.f4843a = hVar;
        this.b = xj9;
        this.c = executor;
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final w58 a(ehm ehm) {
        ColorSpace colorSpace;
        Integer num;
        int i;
        Integer num2;
        int i2;
        Integer num3;
        int i3;
        xj9 xj9 = this.b;
        oua oua = this.f;
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        gj.a("getImageFrame");
        try {
            Integer num4 = null;
            if (this.e.get()) {
                cj.d("ImageTextureFrameProviderImpl", null, hya.INSTANCE, 2);
            } else if (xj9.J4().f() || xj9.J4().b()) {
                w58<Bitmap> a2 = this.f4843a.a(ehm);
                if (a2 == null) {
                    cj.d("ImageTextureFrameProviderImpl", null, jya.INSTANCE, 2);
                    g();
                } else {
                    h.a aVar = (h.a) a2;
                    Bitmap bitmap = aVar.b;
                    if (bitmap == null) {
                        bitmap = aVar.f13769a;
                    }
                    if (bitmap == null) {
                        cj.d("ImageTextureFrameProviderImpl", null, kya.INSTANCE, 2);
                        g();
                    } else {
                        AtomicReference<vyl> atomicReference = this.d;
                        vyl vyl = atomicReference.get();
                        if (vyl != null) {
                            if (bitmap.getGenerationId() != this.g) {
                            }
                            return new a((h.a) a2, vyl, ((h.a) a2).c, ((h.a) a2).d, ((h.a) a2).e);
                        }
                        qyc qyc = ((h.a) a2).e;
                        oua.getClass();
                        Intrinsics.checkNotNullParameter(qyc, "<set-?>");
                        oua.f8228a = qyc;
                        Object a3 = qyc.a(ExifInterface.TAG_COLOR_SPACE);
                        if (a3 instanceof ColorSpace) {
                            colorSpace = (ColorSpace) a3;
                        } else {
                            colorSpace = null;
                        }
                        if (colorSpace == null) {
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                            Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
                        }
                        vj9.d.a aVar2 = new vj9.d.a(bitmap, colorSpace.getDataSpace());
                        vyl.b b2 = vyl.b.C0523b.b(bitmap);
                        if (!(!Intrinsics.areEqual(b2, vyl.b.x.d))) {
                            b2 = null;
                        }
                        if (b2 == null) {
                            b2 = vyl.b.v.b;
                        }
                        vyl = f(bitmap.getWidth(), bitmap.getHeight(), b2);
                        if (!xj9.getResources().d(vyl, aVar2)) {
                            cj.d("ImageTextureFrameProviderImpl", null, lya.INSTANCE, 2);
                        } else {
                            cj.a("ImageTextureFrameProviderImpl", mya.INSTANCE);
                            this.g = bitmap.getGenerationId();
                            atomicReference.set(vyl);
                            LinkedList linkedList = tii.d;
                            tii.b.e(vyl.o());
                            Object a4 = oua.f8228a.a("crop-left");
                            if (a4 instanceof Integer) {
                                num = (Integer) a4;
                            } else {
                                num = null;
                            }
                            int i4 = -1;
                            if (num != null) {
                                i = num.intValue();
                            } else {
                                i = -1;
                            }
                            float coerceIn = (float) RangesKt.coerceIn(i, 0, oua.e());
                            Object a5 = oua.f8228a.a("crop-top");
                            if (a5 instanceof Integer) {
                                num2 = (Integer) a5;
                            } else {
                                num2 = null;
                            }
                            if (num2 != null) {
                                i2 = num2.intValue();
                            } else {
                                i2 = -1;
                            }
                            float coerceIn2 = (float) RangesKt.coerceIn(i2, 0, oua.c());
                            Object a6 = oua.f8228a.a("crop-right");
                            if (a6 instanceof Integer) {
                                num3 = (Integer) a6;
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                i3 = num3.intValue();
                            } else {
                                i3 = -1;
                            }
                            float coerceIn3 = (float) RangesKt.coerceIn(i3, 0, oua.e());
                            Object a7 = oua.f8228a.a("crop-bottom");
                            if (a7 instanceof Integer) {
                                num4 = (Integer) a7;
                            }
                            if (num4 != null) {
                                i4 = num4.intValue();
                            }
                            vyl.y(tii.b.c(coerceIn, coerceIn2, coerceIn3, (float) RangesKt.coerceIn(i4, 0, oua.c())));
                            return new a((h.a) a2, vyl, ((h.a) a2).c, ((h.a) a2).d, ((h.a) a2).e);
                        }
                    }
                }
            } else {
                cj.d("ImageTextureFrameProviderImpl", null, iya.INSTANCE, 2);
            }
            return null;
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final xa8.a b() {
        return this.f4843a.f13762a;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        Object c;
        synchronized (this) {
            c = this.f4843a.c();
        }
        return c;
    }

    @Override // com.oplus.aiunit.vision.xa8
    @WorkerThread
    public final Object d() {
        return this.f4843a.d();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void e(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
        this.f4843a.getClass();
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
    }

    public final vyl f(int i, int i2, vyl.b bVar) {
        boolean z;
        Boolean bool = null;
        vyl andSet = this.d.getAndSet(null);
        if (andSet != null) {
            if (!andSet.isValid() || andSet.getWidth() != i || andSet.getHeight() != i2 || !Intrinsics.areEqual(andSet.getFormat(), bVar)) {
                z = false;
            } else {
                z = true;
            }
            bool = Boolean.valueOf(z);
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Intrinsics.checkNotNull(andSet);
            return andSet;
        }
        g();
        return vj9.a.c(this.b.getResources(), i, i2, bVar);
    }

    public final void g() {
        vyl andSet = this.d.getAndSet(null);
        if (andSet != null) {
            this.b.getResources().h(andSet);
        }
        this.g = -1;
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return this.f4843a.j;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        return this.f4843a.isReady();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
        synchronized (this) {
            if (this.e.compareAndSet(false, true)) {
                this.f4843a.release();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        synchronized (this) {
            vyl andSet = this.d.getAndSet(null);
            if (andSet != null) {
                Intrinsics.checkNotNull(andSet);
                this.c.execute(new xw2(1, this, andSet));
            }
            this.g = -1;
            cj.a("ImageTextureFrameProviderImpl", b.INSTANCE);
            this.f4843a.stop();
        }
        return true;
    }
}
