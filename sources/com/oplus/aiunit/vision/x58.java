package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameBitmapPool.kt */
/* loaded from: classes9.dex */
public final class x58 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11979a;
    public final d2c b;
    public final a c;

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ComponentCallbacks2 {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<d2c> f11980a;

        public a(WeakReference<d2c> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "pool");
            this.f11980a = weakReference;
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            d2c d2c = this.f11980a.get();
            if (d2c != null) {
                d2c.c();
            }
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            d2c d2c = this.f11980a.get();
            if (d2c == null) {
                return;
            }
            if (i > 20) {
                d2c.c();
            } else if (i == 15 || i == 20) {
                d2c.i(d2c.f / 2);
            }
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[copy] native cost time="));
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[copy] cost time="));
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $newBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap) {
            super(0);
            this.$newBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[copy] newBitmap: " + this.$newBitmap;
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $reusedBmp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bitmap bitmap) {
            super(0);
            this.$reusedBmp = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[copy] reusedBmp:" + this.$reusedBmp + " isRecycled:" + this.$reusedBmp.isRecycled();
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $reusedBmp;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bitmap bitmap) {
            super(0);
            this.$reusedBmp = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmap] reusedBmp: " + this.$reusedBmp + " isRecycled:" + this.$reusedBmp.isRecycled() + '}';
        }
    }

    /* compiled from: FrameBitmapPool.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $newBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Bitmap bitmap) {
            super(0);
            this.$newBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmap] newBitmap: " + this.$newBitmap;
        }
    }

    static {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
    }

    public x58(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f11979a = application;
        d2c d2c = new d2c("EditorPipe", (long) (((float) 104857600) * fsc.f4264a), 0, 1.0f);
        this.b = d2c;
        a aVar = new a(new WeakReference(d2c));
        this.c = aVar;
        application.registerComponentCallbacks(aVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0048, code lost:
        if (r8.isRecycled() != false) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap a(android.graphics.Bitmap r9) {
        /*
            r8 = this;
            java.lang.String r0 = "srcBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            long r1 = java.lang.System.currentTimeMillis()
            android.graphics.Bitmap$Config r3 = com.oplus.aiunit.vision.a42.f(r9)
            r4 = 1
            android.graphics.Bitmap r3 = r9.copy(r3, r4)
            r4 = 3
            java.lang.String r5 = "Editor#FrameBitmapPool"
            if (r3 == 0) goto L_0x0021
            com.oplus.aiunit.vision.x58$b r8 = new com.oplus.aiunit.vision.x58$b
            r8.<init>(r1)
            com.oplus.aiunit.vision.kg8.c(r5, r4, r8)
            return r3
        L_0x0021:
            int r3 = r9.getWidth()
            int r6 = r9.getHeight()
            android.graphics.Bitmap$Config r7 = r9.getConfig()
            com.oplus.aiunit.vision.d2c r8 = r8.b
            android.graphics.Bitmap r8 = r8.f(r3, r6, r7)
            if (r8 == 0) goto L_0x0039
            r3 = 0
            r8.eraseColor(r3)
        L_0x0039:
            r3 = 0
            if (r8 == 0) goto L_0x004a
            com.oplus.aiunit.vision.x58$e r6 = new com.oplus.aiunit.vision.x58$e
            r6.<init>(r8)
            com.oplus.aiunit.vision.kg8.H(r5, r4, r6)
            boolean r6 = r8.isRecycled()
            if (r6 == 0) goto L_0x004b
        L_0x004a:
            r8 = r3
        L_0x004b:
            if (r8 != 0) goto L_0x006a
            int r8 = r9.getWidth()
            int r6 = r9.getHeight()
            android.graphics.Bitmap$Config r7 = com.oplus.aiunit.vision.a42.f(r9)
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r8, r6, r7)
            com.oplus.aiunit.vision.x58$d r6 = new com.oplus.aiunit.vision.x58$d
            r6.<init>(r8)
            com.oplus.aiunit.vision.kg8.c(r5, r4, r6)
            java.lang.String r6 = "also(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r6)
        L_0x006a:
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r8)
            r6 = 0
            r0.drawBitmap(r9, r6, r6, r3)
            com.oplus.aiunit.vision.x58$c r9 = new com.oplus.aiunit.vision.x58$c
            r9.<init>(r1)
            com.oplus.aiunit.vision.kg8.c(r5, r4, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x58.a(android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Bitmap f2 = this.b.f(i, i2, config);
        if (f2 != null) {
            f2.eraseColor(0);
        }
        if (f2 != null) {
            kg8.c("Editor#FrameBitmapPool", 3, new f(f2));
            if (f2.isRecycled()) {
                f2 = null;
            }
            if (f2 != null) {
                return f2;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        kg8.c("Editor#FrameBitmapPool", 3, new g(createBitmap));
        Intrinsics.checkNotNullExpressionValue(createBitmap, "also(...)");
        return createBitmap;
    }
}
