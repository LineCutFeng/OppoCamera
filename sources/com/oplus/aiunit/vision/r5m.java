package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ThumbnailLoader.kt */
@SourceDebugExtension({"SMAP\nThumbnailLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailLoader.kt\ncom/oplus/gallery/business/contentloading/loader/ThumbnailLoader\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n29#2:279\n50#2:281\n29#2:282\n81#3:280\n81#3:283\n1#4:284\n*S KotlinDebug\n*F\n+ 1 ThumbnailLoader.kt\ncom/oplus/gallery/business/contentloading/loader/ThumbnailLoader\n*L\n94#1:279\n203#1:281\n203#1:282\n94#1:280\n203#1:283\n*E\n"})
/* loaded from: classes8.dex */
public final class r5m extends ts4<Drawable> implements f5a<Drawable> {
    public final Context g;
    public final Lifecycle h;
    public final int i;
    public final boolean j;
    public final Integer k;
    public final etb l;
    public boolean m;
    public final cy2 n = new cy2();

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ r5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r5m r5m) {
            super(0);
            this.this$0 = r5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.this$0.f(yu2.c.b, j2l.d.b);
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ r5m f9289a;

        public b(r5m r5m) {
            this.f9289a = r5m;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Drawable e(fcb fcb) {
            Intrinsics.checkNotNullParameter(fcb, "jc");
            r5m r5m = this.f9289a;
            return (Drawable) qi8.c(new s5m(r5m), new t5m(this, r5m));
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ f5m $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(f5m f5m, Bitmap bitmap) {
            super(0);
            this.$it = f5m;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob]  shouldLoadHdrDrawable is false.drawable:" + this.$it.hashCode() + " createThumbnailDrawable hash:" + this.$bitmap.hashCode() + " bitmap:" + this.$bitmap;
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ f5m $resultDrawable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(f5m f5m, Bitmap bitmap) {
            super(0);
            this.$resultDrawable = f5m;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] ThumbnailDrawable (new):" + this.$resultDrawable + " drawable:" + this.$resultDrawable.hashCode() + " createThumbnailDrawable hash:" + this.$bitmap.hashCode() + " bitmap:" + this.$bitmap;
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ sxi $resourceKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(sxi sxi) {
            super(0);
            this.$resourceKey = sxi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] failed to request bitmap, resourceKey=" + this.$resourceKey;
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ r5m $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(r5m r5m, boolean z) {
            super(0);
            this.$this_runCatching = r5m;
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] thumbnailType=" + this.$this_runCatching.i + ", path " + this.$this_runCatching.f10488a.b + " isSpecialSize?, " + this.$it;
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ r5m $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(r5m r5m) {
            super(0);
            this.$this_runCatching = r5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] failed to create resourceKey, path=" + this.$this_runCatching.f10488a.b;
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ r5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(r5m r5m) {
            super(0);
            this.this$0 = r5m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] error to request bitmap, path=" + this.this$0.f10488a.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r5m(Context context, Lifecycle lifecycle, int i, boolean z, Integer num, etb etb, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = context;
        this.h = lifecycle;
        this.i = i;
        this.j = z;
        this.k = num;
        this.l = etb;
    }

    @Override // com.oplus.aiunit.vision.f5a
    public final Drawable a() {
        return (Drawable) qi8.b("ThumbnailLoader.mem.id." + this.f10488a.F() + ".thumbType." + this.i, new a(this));
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final ecb<Drawable> c() {
        return new b(this);
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.n.a();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.rxi, com.oplus.aiunit.vision.bt9] */
    public final bt9 e(int i, Bitmap bitmap) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        up9 up9;
        sxi b2 = txi.b(this.f10488a);
        th = 0;
        if (b2 == null) {
            kg8.i("ThumbnailLoader", o5m.INSTANCE, 2);
            return th;
        }
        Context applicationContext = this.g.getApplicationContext();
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
                if (b3 != null && (up9 = (up9) b3.f8733a) != null) {
                    return new bt9(bitmap, i, up9.f10921a, up9.b);
                }
                kg8.i("ThumbnailLoader", p5m.INSTANCE, 2);
                return th;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            kg8.i("ThumbnailLoader", q5m.INSTANCE, 2);
            return th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0082 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0085 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008b A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0096 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b1 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c1 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c7 A[Catch: all -> 0x014f, TRY_LEAVE, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e9 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f2 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:3:0x000a, B:5:0x0016, B:7:0x001f, B:9:0x002f, B:14:0x0039, B:16:0x003f, B:20:0x0052, B:24:0x0063, B:25:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0085, B:34:0x008b, B:35:0x008e, B:36:0x0090, B:38:0x0096, B:40:0x009a, B:42:0x00b1, B:43:0x00b7, B:45:0x00c1, B:48:0x00c7, B:56:0x00e4, B:58:0x00e9, B:60:0x00f2, B:62:0x00f8, B:66:0x0103, B:67:0x011e, B:69:0x0123, B:71:0x0131, B:74:0x0138, B:75:0x013d, B:50:0x00cf, B:52:0x00d4, B:54:0x00de), top: B:86:0x000a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable f(com.oplus.aiunit.vision.yu2 r24, com.oplus.aiunit.vision.j2l r25) {
        /*
        // Method dump skipped, instructions count: 371
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r5m.f(com.oplus.aiunit.vision.yu2, com.oplus.aiunit.vision.j2l):android.graphics.drawable.Drawable");
    }
}
