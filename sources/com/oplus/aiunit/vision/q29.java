package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.yce;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifPlayerLoader.kt */
/* loaded from: classes8.dex */
public final class q29 extends ts4<Drawable> {
    public final Context g;
    public final cy2 h = new cy2();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q29(Context context, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = context;
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final ecb<Drawable> c() {
        boolean z;
        InputStream g0;
        qlc qlc = this.f10488a;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (xlc.c(qlc.x(), qlc.H())) {
            return new ecb() { // from class: com.oplus.aiunit.vision.l29
                @Override // com.oplus.aiunit.vision.ecb
                public final Object e(fcb fcb) {
                    q29 q29 = q29.this;
                    Intrinsics.checkNotNullParameter(q29, "this$0");
                    Intrinsics.checkNotNullParameter(fcb, "it");
                    qlc qlc2 = q29.f10488a;
                    Bitmap bitmap = (Bitmap) qi8.c(new o29(qlc2), new p29(qlc2, q29));
                    if (bitmap == null) {
                        return null;
                    }
                    bitmap.prepareToDraw();
                    return new f5m(bitmap, vlc.g(qlc2));
                }
            };
        }
        if (qlc instanceof uvb) {
            z = true;
        } else {
            z = qlc instanceof co7;
        }
        if (z) {
            String w = qlc.w();
            if (w != null) {
                return new ecb(w) { // from class: com.oplus.aiunit.vision.m29
                    public final /* synthetic */ String b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.ecb
                    public final Object e(fcb fcb) {
                        q29 q29 = q29.this;
                        Intrinsics.checkNotNullParameter(q29, "this$0");
                        String str = this.b;
                        Intrinsics.checkNotNullParameter(str, "$this_run");
                        Intrinsics.checkNotNullParameter(fcb, "it");
                        q29.getClass();
                        yce.a aVar = new yce.a();
                        aVar.f12497a = new tt7(str);
                        aVar.c = Boolean.TRUE;
                        yce yce = new yce(aVar);
                        Intrinsics.checkNotNullExpressionValue(yce, "builder(...)");
                        ut7 j = ut7.j();
                        Context context = q29.g;
                        InputStream a2 = j.a(context, yce);
                        th = null;
                        if (a2 == null) {
                            return th;
                        }
                        try {
                            d2c d2c = t69.f10226a;
                            return t69.a(context, a2, q29.f10488a.K());
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                CloseableKt.closeFinally(a2, th);
                            }
                        }
                    }
                };
            }
            return null;
        } else if (!(qlc instanceof i7n) || (g0 = ((i7n) qlc).g0()) == null) {
            return null;
        } else {
            return new ecb(g0) { // from class: com.oplus.aiunit.vision.n29
                public final /* synthetic */ InputStream b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.ecb
                public final Object e(fcb fcb) {
                    q29 q29 = q29.this;
                    Intrinsics.checkNotNullParameter(q29, "this$0");
                    InputStream inputStream = this.b;
                    Intrinsics.checkNotNullParameter(inputStream, "$this_run");
                    Intrinsics.checkNotNullParameter(fcb, "it");
                    d2c d2c = t69.f10226a;
                    return t69.a(q29.g, inputStream, ((i7n) q29.f10488a).q);
                }
            };
        }
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.h.a();
    }
}
