package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: IpuBeautyFaceDetector.kt */
/* loaded from: classes9.dex */
public final class n9b implements eaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7497a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: IpuBeautyFaceDetector.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<com.oplus.ocs.camera.ipuapi.process.face.a> {
        final /* synthetic */ n9b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(n9b n9b) {
            super(0);
            this.this$0 = n9b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.ocs.camera.ipuapi.process.face.a invoke() {
            return (com.oplus.ocs.camera.ipuapi.process.face.a) IPUClient.a(this.this$0.f7497a, com.oplus.ocs.camera.ipuapi.process.face.a.class);
        }
    }

    public n9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7497a = context;
    }

    @Override // com.oplus.aiunit.vision.eaa
    public final on7 a(Bitmap bitmap, m9b m9b) {
        Object obj;
        Object obj2;
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(m9b, "inputData");
        if (!(m9b instanceof m9b)) {
            m9b = null;
        }
        boolean z2 = false;
        if (m9b == null) {
            m9b = new m9b(0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap a2 = w52.a(bitmap);
        try {
            Result.Companion companion = Result.Companion;
            Intrinsics.checkNotNull(a2);
            b(a2, m9b);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.o("IpuBeautyFaceDetector", "detectFace. call initFaceProcess.  throwable : " + r10 + ' ', null);
        }
        lo7 lo7 = new lo7();
        lo7.d = 0;
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.b = ProcessConfig.Format.BITMAP;
        processConfig.c = ProcessConfig.RenderMode.PREVIEW;
        processConfig.f15984a = 1.0f;
        try {
            Object value = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            obj2 = Result.m99constructorimpl(((com.oplus.ocs.camera.ipuapi.process.face.a) value).a(lo7, processConfig));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r102 = Result.m102exceptionOrNullimpl(obj2);
        if (r102 != null) {
            kg8.o("IpuBeautyFaceDetector", "detectFace. call processImage.  throwable : " + r102 + ' ', null);
        }
        if (Result.m105isFailureimpl(obj2)) {
            obj2 = null;
        }
        mo7 mo7 = (mo7) obj2;
        if (mo7 == null || mo7.getResultCode() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && mo7.f7260a > 0) {
            z2 = true;
        }
        on7 on7 = new on7(z2);
        kg8.e("IpuBeautyFaceDetector", "detectFace. bitmap size: " + a2.getWidth() + Soundex.SILENT_MARKER + a2.getHeight() + ", result:" + on7 + ", cost time = " + (System.currentTimeMillis() - currentTimeMillis), null);
        return on7;
    }

    public final void b(Bitmap bitmap, m9b m9b) {
        bo7 bo7 = new bo7();
        bo7.f2452a = 0;
        bo7.m = m9b.e;
        bo7.d = m9b.d;
        bo7.g = m9b.f;
        bo7.h = m9b.g;
        bo7.n = m9b.h;
        bo7.i = m9b.i;
        bo7.j = m9b.j;
        bo7.k = m9b.l;
        bo7.e = m9b.m;
        bo7.f = m9b.n;
        bo7.l = m9b.o;
        bo7.o = m9b.p;
        bo7.p = m9b.q;
        kg8.e("IpuBeautyFaceDetector", "initFaceProcess. call init.  bitmap: " + bitmap.getWidth() + Soundex.SILENT_MARKER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER, null);
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((com.oplus.ocs.camera.ipuapi.process.face.a) value).b(bo7, bitmap);
    }

    @Override // com.oplus.aiunit.vision.eaa
    public final void release() {
        kg8.e("IpuBeautyFaceDetector", "release. call unInit. ", null);
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((com.oplus.ocs.camera.ipuapi.process.face.a) value).f();
    }

    @Override // com.oplus.aiunit.vision.eaa
    public final void initialize() {
    }
}
