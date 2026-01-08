package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.q91;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YUVDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class x8o extends ts4<Drawable> {
    public final Context g;
    public final cy2 h = new cy2();
    public boolean i;

    /* compiled from: YUVDrawableLoader.kt */
    @SourceDebugExtension({"SMAP\nYUVDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YUVDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/YUVDrawableLoader$onCreateLoadJob$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n29#2:157\n81#3:158\n1#4:159\n*S KotlinDebug\n*F\n+ 1 YUVDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/YUVDrawableLoader$onCreateLoadJob$1\n*L\n71#1:157\n71#1:158\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ x8o f12015a;

        public a(x8o x8o) {
            this.f12015a = x8o;
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
        @androidx.annotation.RequiresApi(34)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.f5m a(com.oplus.aiunit.vision.dka r6) {
            /*
                r5 = this;
                com.oplus.aiunit.vision.x8o r5 = r5.f12015a
                com.oplus.aiunit.vision.qlc r0 = r5.f10488a
                com.oplus.aiunit.vision.qlc r0 = com.oplus.aiunit.vision.vlc.B(r0)
                com.oplus.aiunit.vision.sxi r0 = com.oplus.aiunit.vision.txi.b(r0)
                r1 = 3
                java.lang.String r2 = "YUVDrawableLoader"
                r3 = 0
                if (r0 != 0) goto L_0x001b
                com.oplus.aiunit.vision.u8o r6 = new com.oplus.aiunit.vision.u8o
                r6.<init>(r5)
                com.oplus.aiunit.vision.kg8.H(r2, r1, r6)
                goto L_0x002f
            L_0x001b:
                com.oplus.aiunit.vision.cy2 r4 = r5.h
                com.oplus.aiunit.vision.pxa r6 = r6.E5(r0, r4)
                if (r6 == 0) goto L_0x0029
                T r6 = r6.f8733a
                android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
                if (r6 != 0) goto L_0x0030
            L_0x0029:
                com.oplus.aiunit.vision.t8o r6 = com.oplus.aiunit.vision.t8o.INSTANCE
                r0 = 4
                com.oplus.aiunit.vision.kg8.s(r2, r1, r3, r6, r0)
            L_0x002f:
                r6 = r3
            L_0x0030:
                if (r6 != 0) goto L_0x0033
                return r3
            L_0x0033:
                boolean r0 = com.oplus.aiunit.vision.bi8.P()
                if (r0 == 0) goto L_0x003f
                r0 = 0
                java.lang.String r1 = "YuvBitmap#"
                com.oplus.aiunit.vision.i32.c(r6, r0, r1)
            L_0x003f:
                com.oplus.aiunit.vision.f5m r0 = new com.oplus.aiunit.vision.f5m
                com.oplus.aiunit.vision.qlc r5 = r5.f10488a
                int r5 = com.oplus.aiunit.vision.vlc.g(r5)
                r0.<init>(r6, r5)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x8o.a.a(com.oplus.aiunit.vision.dka):com.oplus.aiunit.vision.f5m");
        }

        public final v9o b(dka dka) {
            v9o v9o;
            boolean z;
            up9 up9;
            x8o x8o = this.f12015a;
            int F = x8o.f10488a.F();
            qlc qlc = x8o.f10488a;
            String w = qlc.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            qlc.p();
            qlc.x();
            Intrinsics.checkNotNullParameter(w, "filePath");
            pxa E5 = dka.E5(new u9o(F, w), x8o.h);
            up9 up92 = null;
            if (E5 == null || (v9o = (v9o) E5.f8733a) == null) {
                return null;
            }
            if (x8o.i) {
                sxi b = txi.b(qlc);
                if (b == null) {
                    kg8.c("YUVDrawableLoader", 3, v8o.INSTANCE);
                } else {
                    pxa b2 = dka.a.b(dka, b, null, up9.class, 14);
                    if (b2 != null) {
                        up9 = (up9) b2.f8733a;
                    } else {
                        up9 = null;
                    }
                    if (up9 == null) {
                        kg8.s("YUVDrawableLoader", 3, null, w8o.INSTANCE, 4);
                        Unit unit = Unit.INSTANCE;
                    }
                    up92 = up9;
                }
                if (up92 != null) {
                    v9o = new fu9(v9o.f11160a, up92.f10921a, up92.b);
                }
            }
            float K = (float) qlc.K();
            if (v9o.c == K) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                v9o.c = K;
                Function1<? super Float, Unit> function1 = v9o.b;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(K));
                }
            }
            return v9o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, android.graphics.drawable.Drawable] */
        @Override // com.oplus.aiunit.vision.ecb
        public final Drawable e(fcb fcb) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Drawable drawable;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            Context applicationContext = this.f12015a.g.getApplicationContext();
            th = 0;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            } else {
                autoCloseable = th;
            }
            dka dka = (dka) autoCloseable;
            if (dka == null) {
                return th;
            }
            try {
                if (h01.c()) {
                    drawable = a(dka);
                } else {
                    drawable = b(dka);
                }
                return drawable;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(dka, th);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x8o(Context context, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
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
        return new a(this);
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.h.a();
    }
}
