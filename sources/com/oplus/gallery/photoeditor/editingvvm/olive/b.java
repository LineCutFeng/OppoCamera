package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.dsa;
import com.oplus.aiunit.vision.e1b;
import com.oplus.aiunit.vision.fo7;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.ihe;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kqd;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lh0;
import com.oplus.aiunit.vision.lqd;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mpa;
import com.oplus.aiunit.vision.mqd;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nqd;
import com.oplus.aiunit.vision.oqd;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rpb;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.uin;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.vin;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w85;
import com.oplus.aiunit.vision.wod;
import com.oplus.aiunit.vision.xsk;
import com.oplus.aiunit.vision.z85;
import com.oplus.aiunit.vision.zgl;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.olive.b;
import com.oplus.gallery.standard_lib.codec.videoframe.DecoderVendor;
import com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: OLiveThumbnailBitmapLoader.kt */
/* loaded from: classes10.dex */
public final class b implements AutoCloseable {
    public static final boolean c = fo7.h("debug.is_user_meicam_retrieve", true);

    /* renamed from: a  reason: collision with root package name */
    public final a f14857a;
    public final Lazy b = LazyKt.lazy(C0936b.INSTANCE);

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f14858a;
        public final String b;
        public final long c;
        public final long d;
        public final wod e;
        public final mpa f;
        public final boolean g;

        public a(Uri uri, String str, long j, long j2, wod wod, mpa mpa, boolean z) {
            Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(wod, "oliveDecode");
            this.f14858a = uri;
            this.b = str;
            this.c = j;
            this.d = j2;
            this.e = wod;
            this.f = mpa;
            this.g = z;
        }

        public final Uri a() {
            return this.f14858a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14858a, aVar.f14858a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && this.g == aVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.e.hashCode() + u8b.a(this.d, u8b.a(this.c, nl.b(this.b, this.f14858a.hashCode() * 31, 31), 31), 31)) * 31;
            mpa mpa = this.f;
            if (mpa == null) {
                i = 0;
            } else {
                i = mpa.hashCode();
            }
            return Boolean.hashCode(this.g) + ((hashCode + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveInfo(imageUri=");
            sb.append(this.f14858a);
            sb.append(", filePath=");
            sb.append(this.b);
            sb.append(", offset=");
            sb.append(this.c);
            sb.append(", length=");
            sb.append(this.d);
            sb.append(", oliveDecode=");
            sb.append(this.e);
            sb.append(", oliveVideoEngine=");
            sb.append(this.f);
            sb.append(", isHdrVideoOlive=");
            return lg2.c(sb, this.g, ')');
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    @SourceDebugExtension({"SMAP\nOLiveThumbnailBitmapLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveThumbnailBitmapLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveThumbnailBitmapLoader$cachingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,414:1\n29#2:415\n81#3:416\n*S KotlinDebug\n*F\n+ 1 OLiveThumbnailBitmapLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveThumbnailBitmapLoader$cachingAbility$2\n*L\n78#1:415\n78#1:416\n*E\n"})
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0936b extends Lambda implements Function0<g5a> {
        public static final C0936b INSTANCE = new C0936b();

        public C0936b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final g5a invoke() {
            Context context = zt4.f13129a;
            AutoCloseable autoCloseable = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(g5a.class);
            }
            return (g5a) autoCloseable;
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bitmap bitmap, long j) {
            super(0);
            this.$bitmap = bitmap;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getBitmapByInputStream] bitmap = ");
            Bitmap bitmap = this.$bitmap;
            Integer num = null;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
            sb.append(" * ");
            Bitmap bitmap2 = this.$bitmap;
            if (bitmap2 != null) {
                num = Integer.valueOf(bitmap2.getHeight());
            }
            sb.append(num);
            sb.append(", costTime = ");
            return gg8.a(System.currentTimeMillis(), this.$startTime, sb);
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[getBitmapByInputStream] decodeOri = "));
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getBitmapByInputStream] bitmap = ");
            sb.append(this.$it);
            sb.append(", size = ");
            Bitmap bitmap = this.$it;
            sb.append(bitmap != null ? a42.r(bitmap) : null);
            sb.append('}');
            return sb.toString();
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<InputStream> {
        final /* synthetic */ wod $oliveDecode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(wod wod) {
            super(0);
            this.$oliveDecode = wod;
        }

        @Override // kotlin.jvm.functions.Function0
        public final InputStream invoke() {
            return this.$oliveDecode.h();
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OLiveThumbnailBitmapLoader", f = "OLiveThumbnailBitmapLoader.kt", i = {0, 0, 0, 0, 0, 0}, l = {113}, m = "getThumbnailBitmap", n = {"this", "cacheKey", "cacheOptions", "timeMs", "timeStart", "maxLength"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "I$0"})
    /* loaded from: classes10.dex */
    public static final class g extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar, Continuation<? super g> continuation) {
            super(continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.Q(null, 0, null, this);
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;
        final /* synthetic */ long $timeMs;
        final /* synthetic */ long $timeStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Bitmap bitmap, long j, long j2) {
            super(0);
            this.$it = bitmap;
            this.$timeMs = j;
            this.$timeStart = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getThumbnailBitmap] from thumbnailCache. size=[");
            zgl.a(this.$it, sb, '*');
            rpb.a(this.$it, sb, "], timeMs=");
            sb.append(this.$timeMs);
            sb.append(", costTime=");
            return lh0.a(System.currentTimeMillis(), this.$timeStart, sb, " ms");
        }
    }

    /* compiled from: OLiveThumbnailBitmapLoader.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $maxLength;
        final /* synthetic */ long $timeMs;
        final /* synthetic */ long $timeStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, Bitmap bitmap, long j, long j2) {
            super(0);
            this.$maxLength = i;
            this.$bitmap = bitmap;
            this.$timeMs = j;
            this.$timeStart = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getThumbnailBitmap] from decode: maxLength=");
            sb.append(this.$maxLength);
            sb.append(" size=[");
            zgl.a(this.$bitmap, sb, '*');
            rpb.a(this.$bitmap, sb, "], timeMs=");
            sb.append(this.$timeMs);
            sb.append(", costTime=");
            return lh0.a(System.currentTimeMillis(), this.$timeStart, sb, " ms");
        }
    }

    public b(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "oliveInfo");
        this.f14857a = aVar;
    }

    public static Bitmap a(int i2, Function0 function0) {
        Object obj;
        Bitmap bitmap;
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            InputStream inputStream = (InputStream) function0.invoke();
            if (inputStream != null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStream2 = (InputStream) function0.invoke();
                if (inputStream2 != null) {
                    BitmapFactory.decodeStream(inputStream2, null, options);
                    CloseableKt.closeFinally(inputStream2, null);
                }
                options.inSampleSize = w85.c(((float) i2) / ((float) RangesKt.coerceAtLeast(options.outWidth, options.outHeight)));
                options.inJustDecodeBounds = false;
                Bitmap d2 = ihe.d(inputStream, options);
                if (d2 != null) {
                    bitmap = w52.x(d2, null, i2, false, true);
                } else {
                    bitmap = null;
                }
                CloseableKt.closeFinally(inputStream, null);
            } else {
                bitmap = null;
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("OLiveThumbnailBitmapLoader", 3, null, new d(r9), 4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bitmap2 = obj;
        }
        Bitmap bitmap3 = bitmap2;
        kg8.c("OLiveThumbnailBitmapLoader", 3, new e(bitmap3));
        kg8.c("OLiveThumbnailBitmapLoader", 3, new c(bitmap3, currentTimeMillis));
        return bitmap3;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable, kotlin.Pair] */
    public static Pair s(wod wod) {
        Intrinsics.checkNotNullParameter(wod, "oliveDecode");
        InputStream h2 = wod.h();
        th = 0;
        if (h2 == null) {
            return th;
        }
        try {
            return ihe.f(h2, 1);
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                CloseableKt.closeFinally(h2, th);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0132  */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Q(com.oplus.aiunit.vision.qlc r24, long r25, java.util.List<? extends com.oplus.aiunit.vision.yde> r27, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Integer, android.graphics.Bitmap>> r28) {
        /*
        // Method dump skipped, instructions count: 318
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.b.Q(com.oplus.aiunit.vision.qlc, long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int X() {
        Size size;
        float f2;
        e1b k;
        int e2 = m6m.e(m6m.g(0));
        mpa mpa = this.f14857a.f;
        if (mpa == null || (k = mpa.k()) == null || (size = k.c()) == null) {
            size = new Size(0, 0);
        }
        if (xsk.d(size) > 0) {
            f2 = ((float) xsk.c(size)) / ((float) xsk.d(size));
        } else {
            f2 = 0.0f;
        }
        return (int) (((float) e2) * f2);
    }

    @WorkerThread
    public final synchronized Bitmap c(int i2, wod wod) {
        Intrinsics.checkNotNullParameter(wod, "oliveDecode");
        return a(i2, new kqd(wod));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        g5a g5a = (g5a) this.b.getValue();
        if (g5a != null) {
            g5a.close();
        }
    }

    @WorkerThread
    public final synchronized Bitmap k(int i2, long j, qlc qlc) {
        Bitmap bitmap;
        Bitmap bitmap2;
        kg8.c("OLiveThumbnailBitmapLoader", 3, new lqd(j, i2));
        a aVar = this.f14857a;
        if (aVar.c >= 0 && aVar.d >= 0) {
            long currentTimeMillis = System.currentTimeMillis();
            if (qlc == null) {
                kg8.c("OLiveThumbnailBitmapLoader", 3, oqd.INSTANCE);
                return null;
            } else if (c) {
                FutureTask futureTask = new FutureTask(new Callable(j) { // from class: com.oplus.aiunit.vision.jqd
                    public final /* synthetic */ long b;

                    {
                        this.b = r2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        e1b k;
                        b bVar = b.this;
                        Intrinsics.checkNotNullParameter(bVar, "this$0");
                        mpa mpa = bVar.f14857a.f;
                        if (mpa == null || (k = mpa.k()) == null) {
                            return null;
                        }
                        return k.m(this.b, bVar.f14857a.g);
                    }
                });
                tfj.e(Dispatchers.INSTANCE).getExecutor().execute(futureTask);
                Bitmap bitmap3 = (Bitmap) futureTask.get();
                kg8.c("OLiveThumbnailBitmapLoader", 3, new mqd(currentTimeMillis));
                return bitmap3;
            } else {
                uin n0 = n0();
                n0.n(i2);
                dsa k = n0.k(j, -1, OptionFlag.OPTION_CLOSEST);
                if (k != null) {
                    bitmap = k.f;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    CloseableKt.closeFinally(n0, null);
                    return bitmap;
                }
                kg8.s("OLiveThumbnailBitmapLoader", 3, null, nqd.INSTANCE, 4);
                dsa k2 = n0.k(j, -1, OptionFlag.OPTION_CLOSEST_SYNC);
                if (k2 != null) {
                    bitmap2 = k2.f;
                } else {
                    bitmap2 = null;
                }
                CloseableKt.closeFinally(n0, null);
                return bitmap2;
            }
        }
        kg8.G(3, "OLiveThumbnailBitmapLoader", "[getBitmapFromVideoThumbnailDecoder] fail. offset=" + this.f14857a + ".offset, length=" + this.f14857a + ".length");
        return null;
    }

    public final a m() {
        return this.f14857a;
    }

    @WorkerThread
    public final synchronized Bitmap n(int i2, wod wod) {
        Intrinsics.checkNotNullParameter(wod, "oliveDecode");
        return a(i2, new f(wod));
    }

    public final uin n0() {
        uin a2 = vin.a(new z85(DecoderVendor.TBL), false);
        ut7 j = ut7.j();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        a aVar = this.f14857a;
        ParcelFileDescriptor e2 = j.e(context, aVar.f14858a);
        if (e2 != null) {
            Intrinsics.checkNotNull(e2);
            FileDescriptor fileDescriptor = e2.getFileDescriptor();
            Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
            a2.setDataSource(fileDescriptor, aVar.c, aVar.d);
        }
        return a2;
    }
}
