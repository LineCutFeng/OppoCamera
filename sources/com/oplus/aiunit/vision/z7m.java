package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.w42;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photopager.renderer.content.tile.TileDrawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TileDrawableLoader.kt */
@SourceDebugExtension({"SMAP\nTileDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n29#2:348\n81#3:349\n1#4:350\n*S KotlinDebug\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader\n*L\n111#1:348\n111#1:349\n*E\n"})
/* loaded from: classes8.dex */
public final class z7m extends ts4<Drawable> {
    public final a g;
    public final Lifecycle h;
    public final CoroutineScope i;
    public boolean k;
    public final cy2 j = new cy2();
    public final Lazy l = LazyKt.lazy(b8m.INSTANCE);
    public final Lazy m = LazyKt.lazy(m8m.INSTANCE);

    /* compiled from: TileDrawableLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f12876a;
        public final int b;
        public final w42.b c;
        public final q91.g d;
        public final d9m e;
        public final o4a f;

        public a(Context context, int i, w42.b bVar, q91.g gVar, d9m d9m, o4a o4a) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bVar, "bitmapPool");
            Intrinsics.checkNotNullParameter(gVar, "tileLoaderConfig");
            Intrinsics.checkNotNullParameter(d9m, "tileTaskDispatcher");
            this.f12876a = context;
            this.b = i;
            this.c = bVar;
            this.d = gVar;
            this.e = d9m;
            this.f = o4a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f12876a, aVar.f12876a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.b, this.f12876a.hashCode() * 31, 31);
            int hashCode = this.d.hashCode();
            int hashCode2 = (this.e.hashCode() + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31)) * 31;
            o4a o4a = this.f;
            if (o4a == null) {
                i = 0;
            } else {
                i = o4a.hashCode();
            }
            return hashCode2 + i;
        }

        public final String toString() {
            return "TileEnvironments(context=" + this.f12876a + ", thumbnailType=" + this.b + ", bitmapPool=" + this.c + ", tileLoaderConfig=" + this.d + ", tileTaskDispatcher=" + this.e + ", tileEffectProcessor=" + this.f + ')';
        }
    }

    /* compiled from: TileDrawableLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createHdrTileDrawable] createResourceKey is null.";
        }
    }

    /* compiled from: TileDrawableLoader.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createHdrTileDrawable] hdrImageDrawable is null. ";
        }
    }

    /* compiled from: TileDrawableLoader.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createHdrTileDrawable] resourcingAbility is null ";
        }
    }

    /* compiled from: TileDrawableLoader.kt */
    @SourceDebugExtension({"SMAP\nTileDrawableLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$onCreateLoadJob$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,347:1\n29#2:348\n81#3:349\n*S KotlinDebug\n*F\n+ 1 TileDrawableLoader.kt\ncom/oplus/gallery/business/contentloading/loader/TileDrawableLoader$onCreateLoadJob$1\n*L\n166#1:348\n166#1:349\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z7m f12877a;

        public e(z7m z7m) {
            this.f12877a = z7m;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x008b A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0095  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00b7 A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0118 A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x0141 A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x0144  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x0147 A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x014e  */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x0154 A[Catch: all -> 0x0162, TRY_ENTER, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x018e A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x019f A[Catch: all -> 0x01f5, TryCatch #2 {all -> 0x01f5, blocks: (B:3:0x0010, B:5:0x001b, B:6:0x0025, B:8:0x0038, B:9:0x0042, B:13:0x0052, B:15:0x005a, B:18:0x0061, B:20:0x006c, B:24:0x0079, B:26:0x008b, B:28:0x0096, B:32:0x00a0, B:34:0x00b7, B:37:0x00be, B:39:0x00c2, B:40:0x00ce, B:43:0x00d6, B:44:0x00ee, B:46:0x0102, B:48:0x0108, B:53:0x0112, B:55:0x0118, B:60:0x0124, B:62:0x0141, B:65:0x0147, B:67:0x014f, B:72:0x015e, B:73:0x016b, B:75:0x018e, B:76:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b2, B:83:0x01b4, B:85:0x01e7, B:86:0x01eb, B:69:0x0154, B:71:0x015a), top: B:98:0x0010 }] */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final android.graphics.drawable.Drawable e(com.oplus.aiunit.vision.fcb r25) {
            /*
            // Method dump skipped, instructions count: 538
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z7m.e.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z7m(a aVar, Lifecycle lifecycle, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(aVar, "tileEnvironments");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = aVar;
        this.h = lifecycle;
        this.i = coroutineScope;
    }

    public static final e9m e(z7m z7m, t0h t0h) {
        TileDrawable.ProgressiveDisplayType progressiveDisplayType;
        if (h01.a() || !vlc.r(z7m.f10488a)) {
            progressiveDisplayType = TileDrawable.ProgressiveDisplayType.PROGRESSIVE_ONLY_PART_VISIBLE;
        } else {
            progressiveDisplayType = TileDrawable.ProgressiveDisplayType.PROGRESSIVE_NOT_PREPARE;
        }
        return new e9m(t0h, z7m.g.d.b, ((Number) z7m.m.getValue()).intValue(), progressiveDisplayType, ((Boolean) z7m.l.getValue()).booleanValue());
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final ecb<Drawable> c() {
        return new e(this);
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.j.a();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.up9, com.oplus.aiunit.vision.rxi] */
    public final up9 f(qlc qlc) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        up9 up9;
        sxi b2 = txi.b(qlc);
        th = 0;
        if (b2 == null) {
            kg8.i("TileDrawableLoader", b.INSTANCE, 2);
            return th;
        }
        Context applicationContext = this.g.f12876a.getApplicationContext();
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
        if (dka != null) {
            try {
                pxa b3 = dka.a.b(dka, b2, th, up9.class, 14);
                if (b3 == null || (up9 = (up9) b3.f8733a) == null) {
                    kg8.i("TileDrawableLoader", c.INSTANCE, 2);
                    up9 = th;
                }
                return up9;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            kg8.i("TileDrawableLoader", d.INSTANCE, 2);
            return th;
        }
    }
}
