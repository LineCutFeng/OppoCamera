package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.business_lib.cache.CacheType;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageCacheRequest.kt */
@SourceDebugExtension({"SMAP\nImageCacheRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageCacheRequest.kt\ncom/oplus/gallery/business_lib/cache/imagerequest/ImageCacheRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,525:1\n1#2:526\n*E\n"})
/* loaded from: classes8.dex */
public abstract class pra implements ecb<dsa> {
    public static final boolean l = fo7.h("debug.imageRequest.closeCache", false);
    public static final int m = fo7.j("debug.imageRequest.id", -1);
    public static final Lazy<a.C0393a> n = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f8626a;
    public final t5o b;
    public final rxi c;
    public final qwb d;
    public final long e;
    public int f;
    public final int g;
    public final int h;
    public final int i;
    public final c j;
    public final Lazy k;

    /* compiled from: ImageCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<C0393a> {
        public static final a INSTANCE = new a();

        /* compiled from: ImageCacheRequest.kt */
        /* renamed from: com.oplus.aiunit.vision.pra$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0393a implements f32 {
            @Override // com.oplus.aiunit.vision.f32
            public final Bitmap a(int i, int i2, Bitmap.Config config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return w42.f(i, i2, config);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0393a invoke() {
            return new C0393a();
        }
    }

    /* compiled from: ImageCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class b {
    }

    /* compiled from: ImageCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Context f8627a;
        public final qwb b;
        public final LinkedHashMap c;

        public c(Context context, qwb qwb) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(qwb, "localItem");
            this.f8627a = context;
            this.b = qwb;
            this.c = yy4.a.a(qwb.b0);
        }

        public final CropRatio a(int i, rxi rxi) {
            int i2;
            int i3;
            Intrinsics.checkNotNullParameter(rxi, "options");
            if (m6m.j(i) || m6m.l(i) || (i2 = rxi.b) <= 0 || (i3 = rxi.c) <= 0) {
                return CropRatio.RATIO_1_1;
            }
            CropRatio c = vlc.c(i2, this.b, i3);
            if (this.c.get(c) != null || bi8.R()) {
                return c;
            }
            return CropRatio.RATIO_1_1;
        }
    }

    /* compiled from: ImageCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ pra this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(pra pra) {
            super(0);
            this.this$0 = pra;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.this$0.d.b);
            int i = this.this$0.g;
            if (i == 1) {
                str = ",THUMBNAIL";
            } else if (m6m.i(i)) {
                str = ",FULL_THUMBNAIL";
            } else if (m6m.j(this.this$0.g)) {
                str = ",MICRO_THUMBNAIL";
            } else if (m6m.h(this.this$0.g)) {
                str = ",MINOR_THUMBNAIL";
            } else {
                str = this.this$0.g == 5 ? ",LARGE_THUMBNAIL" : ",?";
            }
            sb.append(str);
            return sb.toString();
        }
    }

    static {
        new b();
    }

    public pra(Context context, t5o t5o, rxi rxi, qwb qwb, long j, int i) {
        j = (i & 16) != 0 ? 0 : j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "session");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(qwb, "localItem");
        this.f8626a = context;
        this.b = t5o;
        this.c = rxi;
        this.d = qwb;
        this.e = j;
        this.f = 0;
        int i2 = rxi.f9686a;
        this.g = i2;
        this.h = m6m.e(i2);
        String w = qwb.w();
        this.i = d65.c(w == null ? "" : w);
        this.j = new c(context, qwb);
        this.k = LazyKt.lazy(new e(this));
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r9v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v13, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v19, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public dsa e(fcb fcb) {
        T t;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        qwb qwb = this.d;
        int i = m;
        if (i > 0 && qwb.F() != i) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("key_require_specified_attrs", 1);
        Bundle N = qwb.N(bundle);
        boolean z = N.getBoolean("result_key_is_fast_capture_temporary");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z2 = false;
        if (z) {
            Intrinsics.checkNotNull(N);
            boolean z3 = N.getBoolean("result_key_is_fast_capture_temporary_tmp");
            boolean z4 = N.getBoolean("result_key_is_fast_capture_temporary_quick");
            int i2 = this.h;
            if (z3) {
                String J = qwb.J();
                Intrinsics.checkNotNullExpressionValue(J, "getName(...)");
                Bitmap f = bl5.f(null, J);
                this.j.getClass();
                int i3 = this.g;
                if (m6m.j(i3) || m6m.h(i3) || m6m.l(i3)) {
                    z2 = true;
                }
                if (z2) {
                    f = w52.t(f, i2, true);
                } else if (!m6m.i(i3)) {
                    f = w52.w(f, i2, true);
                } else if (((Boolean) ps7.B0.getValue()).booleanValue()) {
                    f = s72.b(this.f8626a).a(w52.w(f, 128, true), 15.0f);
                }
                if (f == null) {
                    kg8.o("ImageCacheRequest", "loadFromFastCapture, getBurstCacheData bitmap is null ", null);
                    t = 0;
                    objectRef.element = t;
                } else {
                    t = new dsa(f, null);
                    objectRef.element = t;
                }
            } else {
                if (z4) {
                    String J2 = qwb.J();
                    Intrinsics.checkNotNullExpressionValue(J2, "getName(...)");
                    Bitmap h = bl5.h(J2, null, i2, false);
                    if (h == null) {
                        kg8.o("ImageCacheRequest", "loadFromFastCapture, getQuickCacheData bitmap is null ", null);
                    } else {
                        t = new dsa(h, null);
                        objectRef.element = t;
                    }
                }
                t = 0;
                objectRef.element = t;
            }
        } else {
            d dVar = new d(this, objectRef, fcb);
            Lazy lazy = bi2.f2377a;
            Intrinsics.checkNotNullParameter(dVar, "callBack");
            a5a d2 = bi2.d(0);
            if (d2 == null) {
                if (bi8.f2380a) {
                    kg8.s("BytesBufferPool", 3, null, new hi2(0), 4);
                }
                dVar.invoke((d) new ai2(0));
            } else {
                ai2 b2 = d2.b(0);
                if (b2 != null) {
                    bi2.e++;
                    bi2.f++;
                } else {
                    bi2.e++;
                    b2 = new ai2(0);
                }
                try {
                    dVar.invoke((d) new ai2(0));
                    d2.d(b2);
                    if (bi2.b()) {
                        kg8.c("BytesBufferPool", 3, new gi2(0, b2, d2));
                    }
                } catch (Throwable th) {
                    d2.d(b2);
                    throw th;
                }
            }
        }
        dsa dsa = (dsa) objectRef.element;
        if (dsa == null) {
            return null;
        }
        Bitmap bitmap = dsa.f;
        if (bitmap != null) {
            mk4.a(bitmap);
        }
        return dsa;
    }

    public final gic b(int i) {
        boolean z;
        Rect rect;
        gic gic;
        CacheType cacheType;
        CacheType cacheType2;
        wy4 wy4;
        c cVar = this.j;
        cVar.getClass();
        boolean z2 = false;
        if (m6m.j(i) || m6m.h(i) || m6m.l(i)) {
            z = true;
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = cVar.c;
        if (z && (!linkedHashMap.isEmpty())) {
            z2 = true;
        }
        String str = null;
        if (!z2 || m6m.h(i) || (wy4 = (wy4) linkedHashMap.get(cVar.a(i, this.c))) == null) {
            rect = null;
        } else {
            rect = wy4.b;
        }
        qwb qwb = this.d;
        fue fue = qwb.b;
        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
        long p = qwb.p();
        long j = this.e;
        if (jkn.d(qwb)) {
            str = "video/dolby-vision";
        }
        Intrinsics.checkNotNullParameter(fue, "path");
        if (m6m.l(i)) {
            if (m6m.h(i)) {
                cacheType2 = CacheType.IMAGE_EXTEND_BLOB_CACHE;
            } else if (m6m.i(i)) {
                cacheType2 = CacheType.SCREEN_NAIL_BLOB_CACHE;
            } else {
                cacheType2 = CacheType.IMAGE_BLOB_CACHE;
            }
            gic = new ffn(fue, cacheType2, i, p, j, str, rect);
        } else {
            if (m6m.h(i)) {
                cacheType = CacheType.IMAGE_EXTEND_BLOB_CACHE;
            } else if (m6m.i(i)) {
                cacheType = CacheType.SCREEN_NAIL_BLOB_CACHE;
            } else {
                cacheType = CacheType.IMAGE_BLOB_CACHE;
            }
            gic = new ora(fue, cacheType, i, p, rect, str);
        }
        return gic;
    }

    public abstract dsa c(fcb fcb, int i);

    public final void d(fcb fcb, Bitmap bitmap, int i, boolean z) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        mk4.f7211a.getClass();
        if (mk4.e && !mk4.f) {
            mk4.b(mk4.c, bitmap);
        }
        if (!z) {
            bArr = w52.d(bitmap, Bitmap.CompressFormat.JPEG, 90);
        } else {
            bArr = w52.d(bitmap, Bitmap.CompressFormat.PNG, 100);
        }
        if (!fcb.isCancelled()) {
            gic b2 = b(i);
            Intrinsics.checkNotNull(bArr);
            bl5.i(b2, bArr);
            if (this.i != 6) {
                return;
            }
            if (m6m.j(i) || m6m.h(i) || m6m.l(i)) {
                j8j.b(this.d, i);
            }
        }
    }

    /* compiled from: ImageCacheRequest.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<ai2, Unit> {
        final /* synthetic */ Ref.ObjectRef<dsa> $imageData;
        final /* synthetic */ fcb $jc;
        final /* synthetic */ pra this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(pra pra, Ref.ObjectRef<dsa> objectRef, fcb fcb) {
            super(1);
            this.this$0 = pra;
            this.$imageData = objectRef;
            this.$jc = fcb;
        }

        /* JADX INFO: finally extract failed */
        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r5v12, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v37, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Code restructure failed: missing block: B:157:0x043d, code lost:
            if (r1 == null) goto L_0x043f;
         */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARNING: Removed duplicated region for block: B:142:0x03d1  */
        /* JADX WARNING: Removed duplicated region for block: B:148:0x040c  */
        /* JADX WARNING: Removed duplicated region for block: B:151:0x0413  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x004b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.ai2 r24) {
            /*
            // Method dump skipped, instructions count: 1108
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pra.d.invoke(com.oplus.aiunit.vision.ai2):void");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ai2 ai2) {
            invoke(ai2);
            return Unit.INSTANCE;
        }
    }
}
