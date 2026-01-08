package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import androidx.preference.PreferenceManager;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.cache.CacheType;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiskCacheManagerService.kt */
@Deprecated(message = "过时了，后续不对业务开放，仅业务内部使用，待改造", replaceWith = @ReplaceWith(expression = "使用缓存能力 ICachingAbility 替代", imports = {}))
/* loaded from: classes8.dex */
public final class bl5 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2416a;
    public static final Lazy b = LazyKt.lazy(f.INSTANCE);
    public static final Lazy c = LazyKt.lazy(e.INSTANCE);
    public static final Lazy d = LazyKt.lazy(i.INSTANCE);
    public static final Lazy e = LazyKt.lazy(c.INSTANCE);
    public static final Lazy f = LazyKt.lazy(j.INSTANCE);
    public static final Lazy g = LazyKt.lazy(k.INSTANCE);
    public static final Lazy h = LazyKt.lazy(b.INSTANCE);
    public static final Lazy i = LazyKt.lazy(g.INSTANCE);
    public static final Lazy j = LazyKt.lazy(d.INSTANCE);
    public static final Lazy k = LazyKt.lazy(h.INSTANCE);

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2417a;

        static {
            int[] iArr = new int[CacheType.values().length];
            try {
                iArr[CacheType.IMAGE_BLOB_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CacheType.SCREEN_NAIL_BLOB_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CacheType.FACE_BLOB_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CacheType.TILE_BLOB_CACHE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CacheType.TILE_YUV_BLOB_CACHE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CacheType.IMAGE_EXTEND_BLOB_CACHE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CacheType.LIFT_AND_SHIFT_BLOB_CACHE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CacheType.GROUP_PHOTO_FACE_BLOB_CACHE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CacheType.OLIVE_CONTENT_INFO_CACHE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f2417a = iArr;
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<eh2> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final eh2 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new eh2(context);
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<nra> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "facecache", 5000, 209715200, 8, "FaceCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<nra> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "groupPhotoFaceCache", 40, 209715200, 1, "GroupPhotoFaceService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<nra> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "imgcache", 50000, 1048576000, 15, "ImageCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<nra> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "imgExtCache", 5000, 335544320, 15, "ExtendCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<nra> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "liftandshiftcache", 40, 524288000, 1, "LnSCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<nra> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "oliveContentInfoCache", 10000, 2097152, 1, "oliveContentInfoService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<nra> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "screennailcache", ErrorCode.REASON_TEE, 838860800, 12, "ScreenNailCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<nra> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "tilecache", 5000, 209715200, 12, "TileCacheService");
        }
    }

    /* compiled from: DiskCacheManagerService.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<nra> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final nra invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new nra(context, "tilecache-yuv", 50, 1887436800, 6, "TileYuvCacheService");
        }
    }

    @JvmStatic
    public static final void a(gic gic) {
        Intrinsics.checkNotNullParameter(gic, "cacheKey");
        nra e2 = e(gic.a());
        byte[] c2 = gic.c();
        e2.getClass();
        Intrinsics.checkNotNullParameter(c2, "key");
        g62 g62 = e2.c;
        if (g62 != null) {
            long d2 = xw4.d(c2);
            synchronized (g62) {
                try {
                    if (bi8.k()) {
                        kg8.c("ImageBlobCacheService", 3, new kra(d2));
                    }
                    g62.c(d2);
                } catch (IOException e3) {
                    String str = e2.b;
                    kg8.o(str, "clearImageData " + e2.f7733a + " exception:", e3);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @JvmStatic
    public static final void b(Context context) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        String[] strArr = {"imgcache", "facecache", "screennailcache", "tilecache", "imgExtCache", "oliveContentInfoCache"};
        HashMap<String, g62> hashMap = h62.f4930a;
        if (context != null) {
            if (csd.b(37)) {
                file = context.getExternalFilesDir("blob_cache");
            } else {
                file = context.getExternalCacheDir();
            }
            h62.a(file, strArr);
            if (csd.b(37)) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                if (defaultSharedPreferences.getInt("old_cache_already_delete", 0) == 0) {
                    defaultSharedPreferences.edit().putInt("old_cache_already_delete", 1).apply();
                    h62.a(context.getExternalCacheDir(), strArr);
                }
            }
        }
    }

    @JvmStatic
    public static final boolean c(gic gic) {
        boolean z;
        Intrinsics.checkNotNullParameter(gic, "cacheKey");
        nra e2 = e(gic.a());
        byte[] c2 = gic.c();
        e2.getClass();
        Intrinsics.checkNotNullParameter(c2, "key");
        g62 g62 = e2.c;
        if (g62 == null) {
            return false;
        }
        try {
            synchronized (g62) {
                long d2 = xw4.d(c2);
                if (g62.X(g62.n, d2) || g62.X(g62.o, d2)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            return z;
        } catch (IOException e3) {
            kg8.l(e2.b, 3, vdo.a(new StringBuilder("exists "), e2.f7733a, " exception:"), e3);
            return false;
        }
    }

    @JvmStatic
    public static final synchronized g62 d(Context context, String str, int i2, int i3, int i4) {
        g62 b2;
        synchronized (bl5.class) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "filename");
            if (!f2416a) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                int i5 = 0;
                try {
                    i5 = defaultSharedPreferences.getInt("cache-up-to-date", 0);
                } catch (ClassCastException | IllegalStateException unused) {
                }
                if (i5 == 0) {
                    defaultSharedPreferences.edit().putInt("cache-up-to-date", 1).commit();
                    b(context);
                }
                f2416a = true;
            }
            b2 = h62.b(context, str, i2, i3, i4);
        }
        return b2;
    }

    public static nra e(CacheType cacheType) {
        switch (a.f2417a[cacheType.ordinal()]) {
            case 1:
                return (nra) c.getValue();
            case 2:
                return (nra) d.getValue();
            case 3:
                return (nra) e.getValue();
            case 4:
                return (nra) f.getValue();
            case 5:
                return (nra) g.getValue();
            case 6:
                return (nra) b.getValue();
            case 7:
                return (nra) i.getValue();
            case 8:
                return (nra) j.getValue();
            case 9:
                return (nra) k.getValue();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @JvmStatic
    public static final Bitmap f(Uri uri, String str) {
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(str, "imageCaption");
        eh2 eh2 = (eh2) h.getValue();
        eh2.getClass();
        Intrinsics.checkNotNullParameter(str, "localImageCaption");
        Context context = eh2.f3683a;
        th = 0;
        if (uri == null) {
            uri = Uri.parse(eh2.b + str + ".jpg");
            boolean z2 = true;
            if (y11.f.c().length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (rr2.a()) {
                    ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            str2 = acquireUnstableContentProviderClient.getType(uri);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, th);
                            }
                        }
                    } else {
                        str2 = th;
                    }
                } else {
                    str2 = context.getContentResolver().getType(uri);
                }
                if (!(str2 == null || str2.length() == 0)) {
                    z2 = false;
                }
                if (z2) {
                    kg8.c("BurstCacheService", 3, zg2.INSTANCE);
                    return th;
                }
                uri = Uri.parse(str2);
            }
        }
        Bitmap.Config config = w85.f11599a;
        try {
            ksa ksa = new ksa(ImageDecoder.createSource(context.getContentResolver(), uri));
            LinkedHashMap linkedHashMap = ksa.b;
            if (linkedHashMap.containsKey("allocator")) {
                linkedHashMap.remove("allocator");
            }
            linkedHashMap.put("allocator", new isa());
            return ksa.a();
        } catch (Exception e2) {
            kg8.o("DecodeUtils", "decode uri=" + uri + " fail=", e2);
            return th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0061 A[Catch: IOException -> 0x00b4, TryCatch #1 {IOException -> 0x00b4, blocks: (B:5:0x002c, B:6:0x0037, B:9:0x003e, B:11:0x0043, B:12:0x0044, B:15:0x004a, B:18:0x004f, B:20:0x0053, B:23:0x005b, B:26:0x0061, B:30:0x0069, B:32:0x006c, B:33:0x0074, B:35:0x0090, B:37:0x009d, B:39:0x00a3, B:7:0x0038, B:10:0x0041), top: B:44:0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009d A[Catch: IOException -> 0x00b4, TryCatch #1 {IOException -> 0x00b4, blocks: (B:5:0x002c, B:6:0x0037, B:9:0x003e, B:11:0x0043, B:12:0x0044, B:15:0x004a, B:18:0x004f, B:20:0x0053, B:23:0x005b, B:26:0x0061, B:30:0x0069, B:32:0x006c, B:33:0x0074, B:35:0x0090, B:37:0x009d, B:39:0x00a3, B:7:0x0038, B:10:0x0041), top: B:44:0x002c }] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean g(com.oplus.aiunit.vision.gic r9, com.oplus.aiunit.vision.ai2 r10) {
        /*
        // Method dump skipped, instructions count: 216
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bl5.g(com.oplus.aiunit.vision.gic, com.oplus.aiunit.vision.ai2):boolean");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @JvmStatic
    public static final Bitmap h(String str, Uri uri, int i2, boolean z) {
        String str2;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "imageCaption");
        eh2 eh2 = (eh2) h.getValue();
        eh2.getClass();
        Intrinsics.checkNotNullParameter(str, "picTitle");
        long currentTimeMillis = System.currentTimeMillis();
        if (uri == null) {
            Uri parse = Uri.parse(eh2.b + str + ".jpg");
            boolean a2 = rr2.a();
            Context context = eh2.f3683a;
            th = 0;
            if (a2) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(parse);
                if (acquireUnstableContentProviderClient != null) {
                    try {
                        str2 = acquireUnstableContentProviderClient.getType(parse);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, th);
                        }
                    }
                } else {
                    str2 = th;
                }
            } else {
                str2 = context.getContentResolver().getType(parse);
            }
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.c("BurstCacheService", 3, dh2.INSTANCE);
                return th;
            }
            uri = Uri.parse(str2);
        }
        Bitmap bitmap = (Bitmap) qi8.b(bic.a("decodeFromExif.", i2), new bh2(eh2, uri, z));
        if (bitmap == null) {
            bitmap = (Bitmap) qi8.b(bic.a("decodeFileWithResize.", i2), new ch2(eh2, uri, i2));
        }
        kg8.c("BurstCacheService", 3, new ah2(currentTimeMillis));
        return bitmap;
    }

    @JvmStatic
    public static final void i(gic gic, byte[] bArr) {
        Intrinsics.checkNotNullParameter(gic, "cacheKey");
        Intrinsics.checkNotNullParameter(bArr, "value");
        nra e2 = e(gic.a());
        byte[] c2 = gic.c();
        e2.getClass();
        Intrinsics.checkNotNullParameter(c2, "key");
        Intrinsics.checkNotNullParameter(bArr, "value");
        g62 g62 = e2.c;
        if (g62 != null) {
            long d2 = xw4.d(c2);
            byte[] bArr2 = bi2.a(c2.length + bArr.length).c;
            System.arraycopy(c2, 0, bArr2, 0, c2.length);
            System.arraycopy(bArr, 0, bArr2, c2.length, bArr.length);
            synchronized (g62) {
                try {
                    if (bi8.k()) {
                        kg8.c("ImageBlobCacheService", 3, new mra(d2, bArr2));
                    }
                    g62.m(d2, bArr2);
                } catch (IOException e3) {
                    String str = e2.b;
                    kg8.o(str, "putImageData " + e2.f7733a + " exception:", e3);
                }
                Unit unit = Unit.INSTANCE;
            }
            bi2.c(new ai2(bArr2));
            return;
        }
        String str2 = e2.b;
        kg8.K(str2, "putImageData " + e2.f7733a + " mCache is null", null);
    }
}
