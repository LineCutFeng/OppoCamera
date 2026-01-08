package com.oplus.gallery.picture_page.predecode;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.c1m;
import com.oplus.aiunit.vision.cwb;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lu2;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.mu2;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.r1l;
import com.oplus.aiunit.vision.tb;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.vp9;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zu2;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CameraThumbInfoProcessor.kt */
/* loaded from: classes10.dex */
public final class a {
    public static final Lazy<Bundle> c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Boolean> d = LazyKt.lazy(C0979a.INSTANCE);
    public static final int e = 92170;

    /* renamed from: a  reason: collision with root package name */
    public final g5a.b f15240a;
    public final Bundle b;

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* renamed from: com.oplus.gallery.picture_page.predecode.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0979a extends Lambda implements Function0<Boolean> {
        public static final C0979a INSTANCE = new C0979a();

        public C0979a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.a());
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Bundle> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bundle invoke() {
            Bundle bundle = new Bundle();
            bundle.putInt("version", c1m.a());
            bundle.putInt("targetSize", ((Number) c1m.b.getValue()).intValue());
            bundle.putBoolean("compressWithLongSide", true);
            return bundle;
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c {
        public static final boolean a() {
            Lazy<Bundle> lazy = a.c;
            return a.d.getValue().booleanValue();
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    @SourceDebugExtension({"SMAP\nCameraThumbInfoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraThumbInfoProcessor.kt\ncom/oplus/gallery/picture_page/predecode/CameraThumbInfoProcessor$ThumbInfo\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n76#2,2:306\n1#3:308\n*S KotlinDebug\n*F\n+ 1 CameraThumbInfoProcessor.kt\ncom/oplus/gallery/picture_page/predecode/CameraThumbInfoProcessor$ThumbInfo\n*L\n172#1:306,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d {
        public static final C0980a j = new C0980a();

        /* renamed from: a  reason: collision with root package name */
        public final long f15241a;
        public final String b;
        public final String c;
        public final long d;
        public final int e;
        public final Bitmap f;
        public final Bitmap g;
        public final byte[] h;
        public final UltraHdrInfo i;

        /* compiled from: CameraThumbInfoProcessor.kt */
        @SourceDebugExtension({"SMAP\nCameraThumbInfoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraThumbInfoProcessor.kt\ncom/oplus/gallery/picture_page/predecode/CameraThumbInfoProcessor$ThumbInfo$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1#2:306\n*E\n"})
        /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0980a {

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0981a extends Lambda implements Function0<String> {
                final /* synthetic */ Bundle $extraInfo;
                final /* synthetic */ String $key;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0981a(String str, Bundle bundle) {
                    super(0);
                    this.$key = str;
                    this.$extraInfo = bundle;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[ThumbInfo.create] [DebugS6] extraInfo[");
                    sb.append(this.$key);
                    sb.append("]: ");
                    Bitmap bitmap = (Bitmap) this.$extraInfo.getParcelable(this.$key, Bitmap.class);
                    sb.append(bitmap != null ? a42.v(bitmap) : null);
                    return sb.toString();
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ Bundle $extraInfo;
                final /* synthetic */ String $key;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str, Bundle bundle) {
                    super(0);
                    this.$key = str;
                    this.$extraInfo = bundle;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] extraInfo[" + this.$key + "]: " + this.$extraInfo.get(this.$key);
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$c */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ UltraHdrInfo $ultraHdrInfo;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(UltraHdrInfo ultraHdrInfo) {
                    super(0);
                    this.$ultraHdrInfo = ultraHdrInfo;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[ThumbInfo.create] [DebugS6] ultraHdrInfo:");
                    UltraHdrInfo ultraHdrInfo = this.$ultraHdrInfo;
                    sb.append(ultraHdrInfo != null ? ultraHdrInfo.toDetailString() : null);
                    return sb.toString();
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$d  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0982d extends Lambda implements Function0<String> {
                public static final C0982d INSTANCE = new C0982d();

                public C0982d() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found dateModifiedInSec.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$e */
            /* loaded from: classes10.dex */
            public static final class e extends Lambda implements Function0<String> {
                public static final e INSTANCE = new e();

                public e() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found filePath.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$f */
            /* loaded from: classes10.dex */
            public static final class f extends Lambda implements Function0<String> {
                public static final f INSTANCE = new f();

                public f() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] Not found grayBitmap.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$g */
            /* loaded from: classes10.dex */
            public static final class g extends Lambda implements Function0<String> {
                public static final g INSTANCE = new g();

                public g() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found mediaId.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$h */
            /* loaded from: classes10.dex */
            public static final class h extends Lambda implements Function0<String> {
                public static final h INSTANCE = new h();

                public h() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found mimeType.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$i */
            /* loaded from: classes10.dex */
            public static final class i extends Lambda implements Function0<String> {
                public static final i INSTANCE = new i();

                public i() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found quickType.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$j */
            /* loaded from: classes10.dex */
            public static final class j extends Lambda implements Function0<String> {
                public static final j INSTANCE = new j();

                public j() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found thumbBitmap.";
                }
            }

            /* compiled from: CameraThumbInfoProcessor.kt */
            /* renamed from: com.oplus.gallery.picture_page.predecode.a$d$a$k */
            /* loaded from: classes10.dex */
            public static final class k extends Lambda implements Function0<String> {
                final /* synthetic */ Throwable $it;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public k(Throwable th) {
                    super(0);
                    this.$it = th;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[ThumbInfo.create] [DebugS6] param error! Not found ultraHdrInfo. " + this.$it;
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: java.lang.Object */
            /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.lang.Object */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARNING: Code restructure failed: missing block: B:29:0x0082, code lost:
                if (r1 == null) goto L_0x0084;
             */
            @androidx.annotation.RequiresApi(34)
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static com.oplus.gallery.picture_page.predecode.a.d a(android.os.Bundle r24) {
                /*
                // Method dump skipped, instructions count: 376
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.picture_page.predecode.a.d.C0980a.a(android.os.Bundle):com.oplus.gallery.picture_page.predecode.a$d");
            }
        }

        public d(long j2, String str, String str2, long j3, int i, Bitmap bitmap, Bitmap bitmap2, byte[] bArr, UltraHdrInfo ultraHdrInfo) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            Intrinsics.checkNotNullParameter(bitmap, "thumbBitmap");
            this.f15241a = j2;
            this.b = str;
            this.c = str2;
            this.d = j3;
            this.e = i;
            this.f = bitmap;
            this.g = bitmap2;
            this.h = bArr;
            this.i = ultraHdrInfo;
        }

        @RequiresApi(34)
        public final Bitmap a() {
            Bitmap bitmap = this.g;
            if (bitmap == null || !h01.c()) {
                return null;
            }
            Bitmap bitmap2 = this.f;
            Bitmap a2 = w42.a(bitmap2);
            if (a2 != null) {
                bitmap2 = a2;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap2.getWidth() / 2, bitmap2.getHeight() / 2, true);
            if (Intrinsics.areEqual(createScaledBitmap, bitmap)) {
                Bitmap a3 = w42.a(bitmap);
                if (a3 != null) {
                    bitmap = a3;
                }
                createScaledBitmap = bitmap;
            }
            UltraHdrInfo ultraHdrInfo = this.i;
            if (ultraHdrInfo != null) {
                bitmap2.setGainmap(com.oplus.gallery.addon.graphics.a.d(createScaledBitmap, ultraHdrInfo));
            } else {
                byte[] bArr = this.h;
                if (bArr != null) {
                    bitmap2.setGainmap(vp9.c(createScaledBitmap, bitmap2, bArr));
                }
            }
            return bitmap2;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(d.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.picture_page.predecode.CameraThumbInfoProcessor.ThumbInfo");
            d dVar = (d) obj;
            if (this.f15241a != dVar.f15241a || !Intrinsics.areEqual(this.b, dVar.b) || !Intrinsics.areEqual(this.c, dVar.c) || this.d != dVar.d || this.e != dVar.e || !Intrinsics.areEqual(this.f, dVar.f) || !Intrinsics.areEqual(this.g, dVar.g)) {
                return false;
            }
            byte[] bArr = this.h;
            if (bArr != null) {
                byte[] bArr2 = dVar.h;
                if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                    return false;
                }
            } else if (dVar.h != null) {
                return false;
            }
            if (!Intrinsics.areEqual(this.i, dVar.i)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i;
            int i2;
            int a2 = mi.a(this.f, (u8b.a(this.d, nl.b(this.c, nl.b(this.b, Long.hashCode(this.f15241a) * 31, 31), 31), 31) + this.e) * 31, 31);
            int i3 = 0;
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                i = bitmap.hashCode();
            } else {
                i = 0;
            }
            int i4 = (a2 + i) * 31;
            byte[] bArr = this.h;
            if (bArr != null) {
                i2 = Arrays.hashCode(bArr);
            } else {
                i2 = 0;
            }
            int i5 = (i4 + i2) * 31;
            UltraHdrInfo ultraHdrInfo = this.i;
            if (ultraHdrInfo != null) {
                i3 = ultraHdrInfo.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ThumbInfo(mediaId=");
            sb.append(this.f15241a);
            sb.append(", filePath=");
            sb.append(this.b);
            sb.append(", mimeType=");
            sb.append(this.c);
            sb.append(", dateModifiedInSec=");
            sb.append(this.d);
            sb.append(", quickType=");
            sb.append(this.e);
            sb.append(", thumbBitmap=");
            sb.append(this.f);
            sb.append(", grayBitmap=");
            sb.append(this.g);
            sb.append(", localHdrInfo=");
            tb.b(this.h, sb, ", ultraHdrInfo=");
            sb.append(this.i);
            sb.append(')');
            return sb.toString();
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveThumbBitmapToCache] [DebugS6] copyBitmap cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $cacheKey;
        final /* synthetic */ long $startTime;
        final /* synthetic */ Bitmap $thumbBmpCopied;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j, lu2 lu2, Bitmap bitmap) {
            super(0);
            this.$startTime = j;
            this.$cacheKey = lu2;
            this.$thumbBmpCopied = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveThumbBitmapToCache] [DebugS6] cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " cacheKey:");
            sb.append(this.$cacheKey);
            sb.append(" bmp:");
            sb.append(a42.v(this.$thumbBmpCopied));
            return sb.toString();
        }
    }

    static {
        new c();
        int i = m6m.f7064a;
    }

    public a(g5a.b bVar, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bVar, "screenNailCache");
        Intrinsics.checkNotNullParameter(bundle, "extraInfo");
        this.f15240a = bVar;
        this.b = bundle;
    }

    @RequiresApi(34)
    public static void a(g5a.b bVar, d dVar) {
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap a2 = dVar.a();
        if (a2 != null || (a2 = w42.a(dVar.f)) != null) {
            if (c.a()) {
                kg8.c("CameraThumbInfo", 3, new e(currentTimeMillis));
            }
            fue d2 = ((fue) r1l.f9242a.getValue()).d(dVar.f15241a);
            Intrinsics.checkNotNullExpressionValue(d2, "getChild(...)");
            cwb c2 = mu2.c(d2, dVar.d, dVar.c, null, 8);
            bVar.b(c2, a2, new zu2(e, StorageType.MEMORY_ONLY, null, 0, 0.0f, 28));
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new b(a2, bVar, c2, null), 3, null);
            kg8.c("CameraThumbInfo", 3, new f(currentTimeMillis, c2, a2));
        }
    }
}
