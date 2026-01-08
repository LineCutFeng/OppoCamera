package com.oplus.aiunit.vision;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapPools.kt */
@SourceDebugExtension({"SMAP\nBitmapPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPools.kt\ncom/oplus/gallery/foundation/cache/memorycache/BitmapPools\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,423:1\n288#2,2:424\n1855#2,2:426\n1002#2,2:428\n1855#2,2:430\n1855#2,2:432\n*S KotlinDebug\n*F\n+ 1 BitmapPools.kt\ncom/oplus/gallery/foundation/cache/memorycache/BitmapPools\n*L\n252#1:424,2\n262#1:426,2\n271#1:428,2\n283#1:430,2\n293#1:432,2\n*E\n"})
/* loaded from: classes9.dex */
public final class w42 {

    /* renamed from: a */
    public static final CopyOnWriteArrayList<lhh> f11548a = new CopyOnWriteArrayList<>();
    public static final ArrayList b = new ArrayList();

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ComponentCallbacks2 {

        /* compiled from: BitmapPools.kt */
        /* renamed from: com.oplus.aiunit.vision.w42$a$a */
        /* loaded from: classes9.dex */
        public static final class C0525a extends Lambda implements Function0<String> {
            public static final C0525a INSTANCE = new C0525a();

            public C0525a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLowMemory";
            }
        }

        /* compiled from: BitmapPools.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onTrimMemory";
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            kg8.c("BitmapPools", 3, C0525a.INSTANCE);
            ArrayList arrayList = w42.b;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).a();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            kg8.c("BitmapPools", 3, b.INSTANCE);
            ArrayList arrayList = w42.b;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d(i);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static abstract class b {
        public static final lhh b = new lhh("default", 10485760);

        /* renamed from: a */
        public final long f11549a;

        /* compiled from: BitmapPools.kt */
        /* loaded from: classes9.dex */
        public static final class a {
            @JvmStatic
            public static BitmapFactory.Options a(byte[] bArr, int i, int i2, BitmapFactory.Options options, int i3, int i4) {
                Intrinsics.checkNotNullParameter(bArr, "data");
                if (options == null) {
                    options = new BitmapFactory.Options();
                }
                if (options.inSampleSize < 1) {
                    options.inSampleSize = 1;
                }
                if (i3 <= 0 || i4 <= 0) {
                    Bitmap.Config config = w85.f11599a;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, i, i2, options);
                    options.inJustDecodeBounds = false;
                } else {
                    options.outWidth = i3;
                    options.outHeight = i4;
                }
                return options;
            }
        }

        /* compiled from: BitmapPools.kt */
        /* renamed from: com.oplus.aiunit.vision.w42$b$b */
        /* loaded from: classes9.dex */
        public static final class C0526b extends Lambda implements Function0<String> {
            public static final C0526b INSTANCE = new C0526b();

            public C0526b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[decodeInternal] fail with a given bitmap, try decode to a new bitmap";
            }
        }

        public b(long j) {
            this.f11549a = j;
        }

        public abstract void a();

        public final Bitmap b(byte[] bArr, int i, int i2, BitmapFactory.Options options) {
            Object obj;
            Intrinsics.checkNotNullParameter(bArr, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            options.inBitmap = c(options.outWidth, options.outHeight, options.outConfig);
            Bitmap bitmap = null;
            try {
                Result.Companion companion = Result.Companion;
                Bitmap.Config config = w85.f11599a;
                options.inMutable = true;
                Bitmap l = w85.l(BitmapFactory.decodeByteArray(bArr, i, i2, options));
                Bitmap bitmap2 = options.inBitmap;
                if (bitmap2 != null && !Intrinsics.areEqual(bitmap2, l)) {
                    e(options.inBitmap);
                    options.inBitmap = null;
                }
                obj = Result.m99constructorimpl(l);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                kg8.H("BitmapPools", 3, C0526b.INSTANCE);
                e(options.inBitmap);
                options.inBitmap = null;
                Bitmap.Config config2 = w85.f11599a;
                options.inMutable = true;
                w85.l(BitmapFactory.decodeByteArray(bArr, i, i2, options));
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap = obj;
            }
            return bitmap;
        }

        public abstract Bitmap c(int i, int i2, Bitmap.Config config);

        public abstract void d(int i);

        public abstract void e(Bitmap bitmap);
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class c extends b {
        public final d2c c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, long j, long j2, long j3, float f) {
            super(j2);
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            this.c = new d2c(str, j, j3, f);
        }

        @Override // com.oplus.aiunit.vision.w42.b
        public final void a() {
            this.c.c();
        }

        @Override // com.oplus.aiunit.vision.w42.b
        public final Bitmap c(int i, int i2, Bitmap.Config config) {
            Bitmap f = this.c.f(i, i2, config);
            if (f != null) {
                f.eraseColor(0);
            }
            return f;
        }

        @Override // com.oplus.aiunit.vision.w42.b
        public final void d(int i) {
            d2c d2c = this.c;
            d2c.getClass();
            if (i > 20) {
                d2c.c();
            } else if (i == 15 || i == 20) {
                d2c.i(d2c.f / 2);
            }
        }

        @Override // com.oplus.aiunit.vision.w42.b
        public final void e(Bitmap bitmap) {
            this.c.a(bitmap);
        }
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycle] ignore, bitmap is recycled";
        }
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycle] put bitmap to pool, hashCode=" + this.$bitmap.hashCode();
        }
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycle] real recycle bitmap, hashCode=" + this.$bitmap.hashCode();
        }
    }

    /* compiled from: BitmapPools.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            CopyOnWriteArrayList<lhh> copyOnWriteArrayList = w42.f11548a;
            StringBuilder sb = new StringBuilder("globalPools init, ");
            synchronized (w42.b) {
                Iterator<lhh> it = w42.f11548a.iterator();
                while (it.hasNext()) {
                    lhh next = it.next();
                    ArrayList arrayList = w42.b;
                    Intrinsics.checkNotNull(next);
                    arrayList.add(w42.b(next));
                    if (bi8.z()) {
                        Context context = zt4.f13129a;
                        Context context2 = null;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        String A = com.oplus.gallery.standard_lib.file.utils.a.A(next.b, context);
                        Context context3 = zt4.f13129a;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context3 = null;
                        }
                        String A2 = com.oplus.gallery.standard_lib.file.utils.a.A(next.c, context3);
                        Context context4 = zt4.f13129a;
                        if (context4 != null) {
                            context2 = context4;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        sb.append('[' + next.f6773a + ": total=" + A + ", single=" + A2 + ", idle=" + com.oplus.gallery.standard_lib.file.utils.a.A(next.d, context2) + ", reuse=" + next.e + ']');
                    }
                }
                ArrayList arrayList2 = w42.b;
                if (arrayList2.size() > 1) {
                    CollectionsKt.sortWith(arrayList2, new y42());
                }
                Unit unit = Unit.INSTANCE;
            }
            if (bi8.z()) {
                kg8.c("BitmapPools", 3, new x42(sb));
            }
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.registerComponentCallbacks(new a());
    }

    @JvmStatic
    public static final Bitmap a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        Bitmap f2 = f(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        if (f2 != null) {
            if (w52.g(bitmap, f2)) {
                return f2;
            }
            g(f2);
        }
        return w52.f(bitmap, null);
    }

    @JvmStatic
    public static final c b(lhh lhh) {
        Intrinsics.checkNotNullParameter(lhh, "config");
        if (!lhh.a()) {
            lhh = b.b;
        }
        return new c(lhh.f6773a, lhh.b, lhh.c, lhh.d, lhh.e);
    }

    @JvmStatic
    public static final Bitmap c(ai2 ai2, BitmapFactory.Options options, int i, int i2) {
        Intrinsics.checkNotNullParameter(ai2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        return d(ai2.c, ai2.b, ai2.f1940a, options, i, i2);
    }

    @JvmStatic
    public static final Bitmap d(byte[] bArr, int i, int i2, BitmapFactory.Options options, int i3, int i4) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        lhh lhh = b.b;
        BitmapFactory.Options a2 = b.a.a(bArr, i, i2, options, i3, i4);
        b h = h((long) (a2.outWidth * a2.outHeight * 4));
        if (h == null) {
            return null;
        }
        return h.b(bArr, i, i2, a2);
    }

    public static /* synthetic */ Bitmap e(ai2 ai2, BitmapFactory.Options options, int i) {
        if ((i & 2) != 0) {
            options = null;
        }
        return c(ai2, options, 0, 0);
    }

    @JvmStatic
    public static final Bitmap f(int i, int i2, Bitmap.Config config) {
        b h = h((long) (i * i2 * 4));
        if (h != null) {
            return h.c(i, i2, config);
        }
        return null;
    }

    @JvmStatic
    public static final void g(Bitmap bitmap) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                kg8.m("BitmapPools", 3, new IllegalStateException("Bitmap is recycled"), d.INSTANCE);
                return;
            }
            b h = h((long) bitmap.getAllocationByteCount());
            if (h == null) {
                if (bi8.i0() || bi8.h0()) {
                    kg8.s("BitmapPools", 3, null, new f(bitmap), 4);
                }
                bitmap.recycle();
                return;
            }
            if (bi8.h() && bitmap.isMutable()) {
                bitmap.reconfigure(1, 1, a42.f(bitmap));
            }
            if (h01.c()) {
                bitmap.setGainmap(null);
            }
            h.e(bitmap);
            Unit unit = Unit.INSTANCE;
            if (bi8.i0() || bi8.h0()) {
                kg8.s("BitmapPools", 3, null, new e(bitmap), 4);
            }
        }
    }

    public static b h(long j) {
        b bVar;
        boolean z;
        ArrayList arrayList = b;
        if (arrayList.isEmpty() && (!f11548a.isEmpty())) {
            synchronized (arrayList) {
                qi8.b("initGlobalPools<BitmapPools>", g.INSTANCE);
                Unit unit = Unit.INSTANCE;
            }
        }
        Object obj = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j <= ((b) next).f11549a) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    obj = next;
                    break;
                }
            }
            bVar = (b) obj;
            if (bVar == null) {
                bVar = (b) CollectionsKt.last((List<? extends Object>) b);
            }
        }
        return bVar;
    }
}
