package com.oplus.gallery.cobox.codec.frameprovider.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Gainmap;
import android.net.Uri;
import android.os.Build;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.hb8;
import com.oplus.aiunit.vision.i06;
import com.oplus.aiunit.vision.ib8;
import com.oplus.aiunit.vision.qu;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.w58;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import com.oplus.gallery.cobox.codec.frameprovider.abnormal.ImageFrameProviderException;
import com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl;
import com.oplus.gallery.cobox.codec.metadata.HDRScheme;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageFrameProviderImpl.kt */
@SourceDebugExtension({"SMAP\nImageFrameProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/ImageFrameProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,642:1\n1#2:643\n89#3,6:644\n*S KotlinDebug\n*F\n+ 1 ImageFrameProviderImpl.kt\ncom/oplus/gallery/cobox/codec/frameprovider/impl/ImageFrameProviderImpl\n*L\n301#1:644,6\n*E\n"})
/* loaded from: classes8.dex */
public final class h extends AbsFrameProviderCtrl {
    public static final Bitmap.Config k = Bitmap.Config.ALPHA_8;
    public final Context d;
    public final ib8 e;
    public final i06 f;
    public a g;
    public AbsFrameProviderCtrl.State h = AbsFrameProviderCtrl.State.Idle;
    public boolean i;
    public final qu j;

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13770a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AbsFrameProviderCtrl.State.values().length];
            try {
                iArr[AbsFrameProviderCtrl.State.Prepared.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Stopped.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Released.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbsFrameProviderCtrl.State.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13770a = iArr;
            int[] iArr2 = new int[HDRScheme.values().length];
            try {
                iArr2[HDRScheme.LOCAL_HDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HDRScheme.OPLUS_UHDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[buildNinePatchedContent] no necessary, no specified output bound";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri uri = this.$uri;
            return "[decodeImage] decode image failed for uri: " + uri + " after using ImageDecoder and BitmapFactory";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeLocalHDRImage] image file is not a extend file!!";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeLocalHDRImage] no local.hdr.linear.mask in this image file!!!";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeLocalHDRImage] no local.hdr.meta.data in this image file!!!";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* renamed from: com.oplus.gallery.cobox.codec.frameprovider.impl.h$h  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0712h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $except;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0712h(Throwable th) {
            super(0);
            this.$except = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Throwable th = this.$except;
            return "[decodeLocalHDRImage] failed, cased by :" + th + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFrame] the FrameProvider has been released.";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[prepare] frame provider(contentType: " + contentType + ") has been prepared";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ h $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(h hVar) {
            super(0);
            this.$this_run = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri uri = this.$this_run.e.f5416a;
            return "[tryDecodeAndBuildFrame] image frame provider decode " + uri + " failed";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[release] uri=", this.this$0.e.f5416a);
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(h hVar) {
            super(0);
            this.this$0 = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ContentType contentType = this.this$0.e.d;
            return "[start] frame provider(contentType: " + contentType + ") has been started.";
        }
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(h hVar, Throwable th) {
            super(0);
            this.this$0 = hVar;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Uri uri = this.this$0.e.f5416a;
            Throwable th = this.$it;
            return "[tryUpdateNinePatchContentIfNeeded] build failed, uri=" + uri + ", error=" + th;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, ib8 ib8, i06 i06) {
        super(ib8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ib8, "params");
        Intrinsics.checkNotNullParameter(i06, "dynamicRangeTransformer");
        this.d = context;
        this.e = ib8;
        this.f = i06;
        this.j = new qu(ib8.b);
    }

    public static int h(BitmapFactory.Options options, h3b h3b) {
        float f2 = 1.0f;
        if (h3b.b() <= 0 || h3b.a() <= 0) {
            return (int) 1.0f;
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int max = (int) Math.max((double) h3b.b(), (double) h3b.a());
        if (i2 > max || i3 > max) {
            float f3 = (float) max;
            f2 = (float) Math.max(Math.ceil((double) ((float) Math.max((double) (((float) i2) / f3), (double) (((float) i3) / f3)))), 1.0d);
        }
        return (int) f2;
    }

    public static boolean i(h3b h3b, h3b h3b2) {
        if (h3b2.b() > 0 && h3b2.a() > 0) {
            if (((long) h3b2.b()) * ((long) h3b2.a()) < ((long) h3b.f4901a) * ((long) h3b.b)) {
                return true;
            }
        }
        return false;
    }

    public static int l(Bitmap bitmap) {
        boolean z;
        vyl.b bVar;
        Gainmap gainmap;
        Bitmap gainmapContents;
        if (Build.VERSION.SDK_INT >= 34) {
            z = true;
        } else {
            z = false;
        }
        if (!z || bitmap == null || (gainmap = bitmap.getGainmap()) == null || (gainmapContents = gainmap.getGainmapContents()) == null) {
            bVar = null;
        } else {
            bVar = vyl.b.C0523b.b(gainmapContents);
        }
        if (bVar == null) {
            return 0;
        }
        if (vyl.b.C0523b.c(bVar)) {
            return 1;
        }
        return 3;
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final w58<Bitmap> a(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        synchronized (this) {
            a aVar = null;
            if (this.h == AbsFrameProviderCtrl.State.Started && this.g != null) {
                n();
                a aVar2 = this.g;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                    aVar2 = null;
                }
                Bitmap bitmap = aVar2.b;
                if (bitmap == null) {
                    bitmap = aVar2.f13769a;
                }
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        a aVar3 = this.g;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                        } else {
                            aVar = aVar3;
                        }
                        return aVar;
                    }
                }
                cj.d("ImageFrameProvider", null, i.INSTANCE, 2);
                return null;
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        synchronized (this) {
            int i2 = b.f13770a[this.h.ordinal()];
            if (i2 == 2) {
                cj.g("ImageFrameProvider", null, new m(this));
                Result.Companion companion = Result.Companion;
                return Result.m99constructorimpl(Unit.INSTANCE);
            } else if (i2 != 4) {
                this.h = AbsFrameProviderCtrl.State.Started;
                if (isReady()) {
                    this.f13762a.d();
                }
                Result.Companion companion2 = Result.Companion;
                return Result.m99constructorimpl(Unit.INSTANCE);
            } else {
                ContentType contentType = this.e.d;
                throw new IllegalStateException("frame provider(contentType: " + contentType + ") has been released.");
            }
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object d() {
        Object obj;
        hb8.b bVar;
        Unit unit;
        a j2;
        synchronized (this) {
            int i2 = b.f13770a[this.h.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                cj.g("ImageFrameProvider", null, new j(this));
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } else if (i2 != 4) {
                ib8 ib8 = this.e;
                MediaType mediaType = ib8.c;
                if (!(mediaType == MediaType.IMAGE || mediaType == MediaType.LIVE_PHOTO)) {
                    throw new IllegalArgumentException("ImageFrameProvider only support image and live photo.");
                }
                hb8 hb8 = ib8.e;
                if (hb8 instanceof hb8.b) {
                    bVar = (hb8.b) hb8;
                } else {
                    bVar = null;
                }
                if (bVar == null || (j2 = j(ib8.f5416a, bVar.b)) == null) {
                    unit = null;
                } else {
                    this.g = j2;
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    cj.d("ImageFrameProvider", null, new k(this), 2);
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(new ImageFrameProviderException.ImageDecodeException("decode image failed.")));
                } else {
                    this.i = m();
                    n();
                    this.h = AbsFrameProviderCtrl.State.Prepared;
                    Result.Companion companion3 = Result.Companion;
                    return Result.m99constructorimpl(Unit.INSTANCE);
                }
            } else {
                throw new IllegalStateException("frame provider(contentType: " + this.e.d + " has been released.");
            }
            return obj;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void e(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        if (((int) r2.L1()) != r0.getHeight()) goto L_0x0068;
     */
    @Override // com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r6 = this;
            boolean r0 = r6.m()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            goto L_0x0067
        L_0x0008:
            com.oplus.gallery.cobox.codec.frameprovider.impl.h$a r0 = r6.g
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = "imageFrame"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L_0x0012:
            android.graphics.Bitmap r0 = r0.b
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl.c
            r2 = r2[r1]
            com.oplus.aiunit.vision.yfb r3 = r6.b
            java.lang.Object r2 = r3.getValue(r6, r2)
            com.oplus.aiunit.vision.xa8$b r2 = (com.oplus.aiunit.vision.xa8.b) r2
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.xa8.b.a
            if (r3 == 0) goto L_0x0026
            com.oplus.aiunit.vision.xa8$b$a r2 = (com.oplus.aiunit.vision.xa8.b.a) r2
        L_0x0026:
            java.util.LinkedList r2 = com.oplus.aiunit.vision.tii.d
            com.oplus.aiunit.vision.tii r2 = com.oplus.aiunit.vision.tii.b.a()
            boolean r3 = r2.u2()
            if (r3 == 0) goto L_0x0035
            if (r0 != 0) goto L_0x0035
            goto L_0x0067
        L_0x0035:
            boolean r3 = r2.u2()
            r4 = 1
            if (r3 == 0) goto L_0x003f
            if (r0 == 0) goto L_0x003f
            goto L_0x0068
        L_0x003f:
            boolean r3 = r2.u2()
            if (r3 != 0) goto L_0x0048
            if (r0 != 0) goto L_0x0048
            goto L_0x0068
        L_0x0048:
            if (r0 == 0) goto L_0x0057
            float r3 = r2.m2()
            int r3 = (int) r3
            int r5 = r0.getWidth()
            if (r3 != r5) goto L_0x0057
            r3 = r4
            goto L_0x0058
        L_0x0057:
            r3 = r1
        L_0x0058:
            if (r3 != 0) goto L_0x005b
            goto L_0x0068
        L_0x005b:
            float r2 = r2.L1()
            int r2 = (int) r2
            int r0 = r0.getHeight()
            if (r2 == r0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r4 = r1
        L_0x0068:
            r6.i = r4
            kotlin.Pair[] r6 = new kotlin.Pair[r1]
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.s7c r0 = new com.oplus.aiunit.vision.s7c
            java.util.Map r6 = kotlin.collections.MapsKt.toMap(r6)
            r0.<init>(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.h.f():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap g(android.graphics.Bitmap r14) {
        /*
        // Method dump skipped, instructions count: 333
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.h.g(android.graphics.Bitmap):android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        a aVar;
        if (this.h.isStarted() && (aVar = this.g) != null) {
            Bitmap bitmap = aVar.b;
            if (bitmap == null) {
                bitmap = aVar.f13769a;
            }
            if (bitmap != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v49, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v30, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v32, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v56, resolved type: byte[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x025e, code lost:
        throw new java.lang.IllegalArgumentException("The provider('" + r18 + "') is crashed recently");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d3, code lost:
        if (r0.equals("content") != false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0114, code lost:
        if (r0.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) != false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x011b, code lost:
        if (r0.equals("") != false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x011d, code lost:
        r0 = r12.getContentResolver().openInputStream(r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0125, code lost:
        if (r0 == null) goto L_0x0246;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0329  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x032b  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03b3  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x03b5  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x03b8  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.cobox.codec.frameprovider.impl.h.a j(android.net.Uri r18, com.oplus.aiunit.vision.h3b r19) {
        /*
        // Method dump skipped, instructions count: 1033
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.h.j(android.net.Uri, com.oplus.aiunit.vision.h3b):com.oplus.gallery.cobox.codec.frameprovider.impl.h$a");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<android.graphics.Bitmap, byte[]> k(android.net.Uri r8, com.oplus.aiunit.vision.h3b r9) {
        /*
            r7 = this;
            java.lang.String r0 = "ImageFrameProvider"
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x006e
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r2 = new com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer     // Catch: all -> 0x006e
            r2.<init>()     // Catch: all -> 0x006e
            android.content.Context r7 = r7.d     // Catch: all -> 0x0067
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r3 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ     // Catch: all -> 0x0067
            r2.setDataSource(r7, r8, r3)     // Catch: all -> 0x0067
            boolean r7 = r2.isExtendFileType()     // Catch: all -> 0x0067
            r8 = 2
            if (r7 != 0) goto L_0x001e
            com.oplus.gallery.cobox.codec.frameprovider.impl.h$e r7 = com.oplus.gallery.cobox.codec.frameprovider.impl.h.e.INSTANCE     // Catch: all -> 0x0067
            com.oplus.aiunit.vision.cj.d(r0, r1, r7, r8)     // Catch: all -> 0x0067
            goto L_0x0039
        L_0x001e:
            java.lang.String r7 = "local.hdr.meta.data"
            byte[] r7 = r2.getExtensionData(r7)     // Catch: all -> 0x0067
            if (r7 != 0) goto L_0x002c
            com.oplus.gallery.cobox.codec.frameprovider.impl.h$g r7 = com.oplus.gallery.cobox.codec.frameprovider.impl.h.g.INSTANCE     // Catch: all -> 0x0067
            com.oplus.aiunit.vision.cj.d(r0, r1, r7, r8)     // Catch: all -> 0x0067
            goto L_0x0039
        L_0x002c:
            java.lang.String r3 = "local.hdr.linear.mask"
            byte[] r3 = r2.getExtensionData(r3)     // Catch: all -> 0x0067
            if (r3 != 0) goto L_0x003b
            com.oplus.gallery.cobox.codec.frameprovider.impl.h$f r7 = com.oplus.gallery.cobox.codec.frameprovider.impl.h.f.INSTANCE     // Catch: all -> 0x0067
            com.oplus.aiunit.vision.cj.d(r0, r1, r7, r8)     // Catch: all -> 0x0067
        L_0x0039:
            r7 = r1
            goto L_0x005f
        L_0x003b:
            android.graphics.BitmapFactory$Options r8 = new android.graphics.BitmapFactory$Options     // Catch: all -> 0x0067
            r8.<init>()     // Catch: all -> 0x0067
            r4 = 1
            r8.inJustDecodeBounds = r4     // Catch: all -> 0x0067
            android.graphics.Bitmap$Config r4 = com.oplus.gallery.cobox.codec.frameprovider.impl.h.k     // Catch: all -> 0x0067
            r8.inPreferredConfig = r4     // Catch: all -> 0x0067
            int r5 = r3.length     // Catch: all -> 0x0067
            r6 = 0
            android.graphics.BitmapFactory.decodeByteArray(r3, r6, r5, r8)     // Catch: all -> 0x0067
            int r9 = h(r8, r9)     // Catch: all -> 0x0067
            r8.inSampleSize = r9     // Catch: all -> 0x0067
            r8.inJustDecodeBounds = r6     // Catch: all -> 0x0067
            r8.inPreferredConfig = r4     // Catch: all -> 0x0067
            int r9 = r3.length     // Catch: all -> 0x0067
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeByteArray(r3, r6, r9, r8)     // Catch: all -> 0x0067
            kotlin.Pair r7 = kotlin.TuplesKt.to(r8, r7)     // Catch: all -> 0x0067
        L_0x005f:
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: all -> 0x006e
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x006e
            goto L_0x0079
        L_0x0067:
            r7 = move-exception
            throw r7     // Catch: all -> 0x0069
        L_0x0069:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r7)     // Catch: all -> 0x006e
            throw r8     // Catch: all -> 0x006e
        L_0x006e:
            r7 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0079:
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r8 == 0) goto L_0x0087
            com.oplus.gallery.cobox.codec.frameprovider.impl.h$h r9 = new com.oplus.gallery.cobox.codec.frameprovider.impl.h$h
            r9.<init>(r8)
            com.oplus.aiunit.vision.cj.a(r0, r9)
        L_0x0087:
            boolean r8 = kotlin.Result.m105isFailureimpl(r7)
            if (r8 == 0) goto L_0x008e
            goto L_0x008f
        L_0x008e:
            r1 = r7
        L_0x008f:
            kotlin.Pair r1 = (kotlin.Pair) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.codec.frameprovider.impl.h.k(android.net.Uri, com.oplus.aiunit.vision.h3b):kotlin.Pair");
    }

    public final boolean m() {
        a aVar = this.g;
        if (aVar == null) {
            return false;
        }
        byte[] bArr = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
            aVar = null;
        }
        Bitmap bitmap = aVar.f13769a;
        if (bitmap != null) {
            bArr = bitmap.getNinePatchChunk();
        }
        if (bArr != null) {
            return true;
        }
        return false;
    }

    public final void n() {
        Object obj;
        if (m() && this.i) {
            a aVar = this.g;
            a aVar2 = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                aVar = null;
            }
            try {
                Result.Companion companion = Result.Companion;
                a aVar3 = this.g;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                    aVar3 = null;
                }
                obj = Result.m99constructorimpl(g(aVar3.b));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                cj.c("ImageFrameProvider", r4, new n(this, r4));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            aVar.b = (Bitmap) obj;
            a aVar4 = this.g;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
            } else {
                aVar2 = aVar4;
            }
            Bitmap bitmap = aVar2.b;
            qu quVar = this.j;
            if (bitmap != null) {
                quVar.b(Integer.valueOf(bitmap.getWidth()), "width");
                quVar.b(Integer.valueOf(bitmap.getHeight()), "height");
            } else {
                quVar.getClass();
                Intrinsics.checkNotNullParameter("width", "key");
                synchronized (quVar.b) {
                    quVar.c = true;
                    quVar.b.remove("width");
                }
                Intrinsics.checkNotNullParameter("height", "key");
                synchronized (quVar.b) {
                    quVar.c = true;
                    quVar.b.remove("height");
                }
            }
            this.i = false;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
        synchronized (this) {
            if (b.f13770a[this.h.ordinal()] != 4) {
                a aVar = this.g;
                if (aVar != null) {
                    Bitmap bitmap = aVar.f13769a;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    a aVar2 = this.g;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                        aVar2 = null;
                    }
                    aVar2.f13769a = null;
                    a aVar3 = this.g;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                        aVar3 = null;
                    }
                    Bitmap bitmap2 = aVar3.b;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    a aVar4 = this.g;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageFrame");
                        aVar4 = null;
                    }
                    aVar4.b = null;
                    cj.a("ImageFrameProvider", new l(this));
                }
                this.h = AbsFrameProviderCtrl.State.Released;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        synchronized (this) {
            if (b.f13770a[this.h.ordinal()] != 4) {
                this.h = AbsFrameProviderCtrl.State.Stopped;
            } else {
                ContentType contentType = this.e.d;
                throw new IllegalStateException("frame provider(contentType: " + contentType + ") has been released.");
            }
        }
        return true;
    }

    /* compiled from: ImageFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements w58 {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f13769a;
        public Bitmap b = null;
        public final ehm c;
        public final ehm d;
        public final qyc e;

        public a(Bitmap bitmap, qu quVar) {
            ehm.a aVar = ehm.a.f3694a;
            Intrinsics.checkNotNullParameter(aVar, "presentationTime");
            Intrinsics.checkNotNullParameter(aVar, "duration");
            Intrinsics.checkNotNullParameter(quVar, TtmlNode.TAG_METADATA);
            this.f13769a = bitmap;
            this.c = aVar;
            this.d = aVar;
            this.e = quVar;
            ContentType contentType = ContentType.VIDEO;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final ehm a() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13769a, aVar.f13769a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.w58
        /* renamed from: getContent */
        public final Object mo83getContent() {
            Bitmap bitmap = this.b;
            if (bitmap == null) {
                return this.f13769a;
            }
            return bitmap;
        }

        @Override // com.oplus.aiunit.vision.w58
        public final qyc getMetadata() {
            return this.e;
        }

        public final int hashCode() {
            int i;
            Bitmap bitmap = this.f13769a;
            int i2 = 0;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            int i3 = i * 31;
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                i2 = bitmap2.hashCode();
            }
            int hashCode = this.c.hashCode();
            return this.e.hashCode() + ((this.d.hashCode() + ((hashCode + ((i3 + i2) * 31)) * 31)) * 31);
        }

        public final String toString() {
            Bitmap bitmap = this.f13769a;
            Bitmap bitmap2 = this.b;
            return "ImageFrameImpl(rawContent=" + bitmap + ", ninePatchContent=" + bitmap2 + ", presentationTime=" + this.c + ", duration=" + this.d + ", metadata=" + this.e + ")";
        }

        @Override // com.oplus.aiunit.vision.w58
        public final void b(SyncFenceCompat syncFenceCompat) {
        }
    }
}
