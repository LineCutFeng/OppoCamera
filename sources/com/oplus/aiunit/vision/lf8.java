package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Handler;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer$mSurfaceCallbacks$1;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lf8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6744a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lf8(int i, Object obj, Object obj2, Object obj3) {
        this.f6744a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6744a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                GLFrontBufferedRenderer$mSurfaceCallbacks$1.requestDraw$lambda$2((Runnable) obj3, (GLFrontBufferedRenderer) obj2, (GLFrontBufferedRenderer$mSurfaceCallbacks$1$requestDraw$eglCallback$1) obj);
                return;
            case 1:
                Bitmap bitmap = (Bitmap) obj3;
                qeh qeh = (qeh) obj2;
                ie7 ie7 = (ie7) obj;
                Intrinsics.checkNotNullParameter(qeh, "this$0");
                Intrinsics.checkNotNullParameter(ie7, "$callback");
                if (bitmap == null || bitmap.isRecycled()) {
                    ie7.a(false, true);
                    return;
                }
                r52 r52 = new r52(bitmap, false);
                r52.load();
                Job unused = BuildersKt__Builders_commonKt.launch$default(qeh, Dispatchers.getMain(), null, new weh(qeh, r52, ie7, null), 2, null);
                return;
            default:
                SuperTextStatic superTextStatic = (SuperTextStatic) obj3;
                e32 e32 = (e32) obj2;
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj;
                Intrinsics.checkNotNullParameter(superTextStatic, "this$0");
                Intrinsics.checkNotNullParameter(e32, "$bitmapCompressor");
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                boolean z = superTextStatic.k;
                Handler handler = superTextStatic.h;
                if (z) {
                    handler.post(new fmk(aVar, 7));
                    return;
                } else {
                    handler.post(new p01(2, (xud) ((ysd) superTextStatic.c.getValue()).d(e32), aVar));
                    return;
                }
        }
    }
}
