package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.yu2;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.LHdrMetadataPack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nAbsGalleryMediaBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsGalleryMediaBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/AbsGalleryMediaBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1002:1\n1#2:1003\n288#3,2:1004\n1549#3:1006\n1620#3,3:1007\n1855#3,2:1010\n*S KotlinDebug\n*F\n+ 1 AbsGalleryMediaBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/AbsGalleryMediaBitmapRequester\n*L\n321#1:1004,2\n643#1:1006\n643#1:1007,3\n659#1:1010,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class gm implements p4a {
    public static final Lazy<Boolean> o = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Integer> p = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Boolean> q = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<Boolean> r = LazyKt.lazy(e.INSTANCE);
    public static final Lazy<c.a> s = LazyKt.lazy(c.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f4639a;
    public final swb b;
    public final rxi c;
    public final z1a d;
    public final g5a e;
    public final c7a f;
    public final k5a g;
    public final boolean h;
    public final boolean i = bi8.a();
    public final String j;
    public final int k;
    public final g l;
    public final Lazy m;
    public final Lazy n;

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.bitmap.requester.cache.close", false));
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<up9> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final up9 invoke() {
            gm gmVar = this.this$0;
            pxa<Drawable> a2 = new bq9(gmVar.f4639a, gmVar.b, gmVar.c).request();
            Drawable drawable = a2 != null ? a2.f8733a : null;
            if (drawable instanceof up9) {
                return (up9) drawable;
            }
            return null;
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(fo7.j("debug.bitmap.requester.id", -1));
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request] start. " + this.this$0.b + ' ' + this.this$0.c;
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<a> {
        public static final c INSTANCE = new c();

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a implements f32 {
            @Override // com.oplus.aiunit.vision.f32
            public final Bitmap a(int i, int i2, Bitmap.Config config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return w42.f(i, i2, config);
            }
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request] end. request is cancelled";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(34));
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Boolean> $cacheBlock;
        final /* synthetic */ Function0<Boolean> $sourceBlock;
        final /* synthetic */ gm this$0;

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[request] getMediaCacheKey is null, originalResource or ICachingAbility may occurred error";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(gm gmVar, Function0<Boolean> function0, Function0<Boolean> function02) {
            super(0);
            this.this$0 = gmVar;
            this.$sourceBlock = function0;
            this.$cacheBlock = function02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            gm gmVar = this.this$0;
            if (!gmVar.h || !gmVar.c.a().a(yu2.i.b)) {
                this.$sourceBlock.invoke();
                return;
            }
            Long e = this.this$0.e();
            Unit unit = null;
            if (e != null) {
                gm gmVar2 = this.this$0;
                Function0<Boolean> function0 = this.$cacheBlock;
                Function0<Boolean> function02 = this.$sourceBlock;
                long longValue = e.longValue();
                iua iua = iua.f5637a;
                swb swb = gmVar2.b;
                iua.getClass();
                Intrinsics.checkNotNullParameter(swb, "originalResource");
                Intrinsics.checkNotNullParameter(function0, "cacheBlock");
                Intrinsics.checkNotNullParameter(function02, "sourceBlock");
                Lazy lazy = iua.b;
                synchronized (((HashMap) lazy.getValue())) {
                    obj = ((HashMap) lazy.getValue()).get(Long.valueOf(longValue));
                    if (obj == null) {
                        ((HashMap) lazy.getValue()).put(Long.valueOf(longValue), new CountDownLatch(1));
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (countDownLatch != null) {
                    kg8.i("ImageLoadingLockManager", new jua(longValue), 2);
                    if (!countDownLatch.await(1, TimeUnit.SECONDS)) {
                        kg8.P("ImageLoadingLockManager", null, new mua(longValue), 2);
                        if (((long) (swb.f10117a.y() * swb.f10117a.R())) > 208000000 || swb.f10117a.x() > 5368709120L) {
                            kg8.G(3, "ImageLoadingLockManager", "[loadingMediaBitmap], high resolution or big file, not parallel decode, return");
                        } else {
                            function02.invoke();
                        }
                    } else if (!function0.invoke().booleanValue()) {
                        kg8.H("ImageLoadingLockManager", 3, new kua(longValue));
                        function02.invoke();
                    } else {
                        kg8.c("ImageLoadingLockManager", 3, new lua(longValue));
                    }
                } else {
                    function02.invoke();
                    synchronized (((HashMap) lazy.getValue())) {
                        CountDownLatch countDownLatch2 = (CountDownLatch) ((HashMap) lazy.getValue()).remove(Long.valueOf(longValue));
                        if (countDownLatch2 != null) {
                            countDownLatch2.countDown();
                        }
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.H(this.this$0.f(), 3, a.INSTANCE);
            }
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(37));
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        public static final e0 INSTANCE = new e0();

        public e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request] hit cache";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class f {
        public static f32 a() {
            return gm.s.getValue();
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(Ref.ObjectRef<Bitmap> objectRef) {
            super(0);
            this.$resultBitmap = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[request] adjustColorSpace ");
            Bitmap bitmap = this.$resultBitmap.element;
            sb.append(bitmap != null ? a42.v(bitmap) : null);
            return sb.toString();
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    @SourceDebugExtension({"SMAP\nAbsGalleryMediaBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsGalleryMediaBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/AbsGalleryMediaBitmapRequester$CropOperator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1002:1\n1#2:1003\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4640a;
        public final qwb b;
        public final LinkedHashMap c;

        public g(Context context, qwb qwb) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(qwb, "localItem");
            this.f4640a = context;
            this.b = qwb;
            this.c = yy4.a.a(qwb.b0);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request] failed to adjustColorSpace, msg=" + this.$it;
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(Ref.ObjectRef<Bitmap> objectRef) {
            super(0);
            this.$resultBitmap = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[request] end. ");
            Bitmap bitmap = this.$resultBitmap.element;
            sb.append(bitmap != null ? a42.v(bitmap) : null);
            return sb.toString();
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f4642a;
        public final int b;
        public final boolean c = false;

        public i(Bitmap bitmap, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.f4642a = bitmap;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Intrinsics.areEqual(this.f4642a, iVar.f4642a) && this.b == iVar.b && this.c == iVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + l65.a(this.b, this.f4642a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DecodedBitmapInfo(bitmap=");
            sb.append(this.f4642a);
            sb.append(", thumbnailType=");
            sb.append(this.b);
            sb.append(", isPartial=");
            return lg2.c(sb, this.c, ')');
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;
        final /* synthetic */ Ref.BooleanRef $shouldRecycleBitmap;
        final /* synthetic */ gm this$0;

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<Bitmap> objectRef) {
                super(0);
                this.$resultBitmap = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[request] cacheBlock ");
                Bitmap bitmap = this.$resultBitmap.element;
                sb.append(bitmap != null ? a42.v(bitmap) : null);
                return sb.toString();
            }
        }

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $start;
            final /* synthetic */ gm this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(gm gmVar, long j) {
                super(0);
                this.this$0 = gmVar;
                this.$start = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[request] ");
                sb.append(this.this$0.b);
                sb.append(" cache invalid, get bitmap from cache after await. total=");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                edo.a(j, sb, "ms, ");
                sb.append(this.this$0.c);
                return sb.toString();
            }
        }

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[request] get bitmap from cache fail";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(Ref.ObjectRef<Bitmap> objectRef, gm gmVar, Ref.BooleanRef booleanRef) {
            super(0);
            this.$resultBitmap = objectRef;
            this.this$0 = gmVar;
            this.$shouldRecycleBitmap = booleanRef;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            long currentTimeMillis = System.currentTimeMillis();
            this.$resultBitmap.element = this.this$0.c();
            boolean z = false;
            this.$shouldRecycleBitmap.element = false;
            gm gmVar = this.this$0;
            if (gmVar.i) {
                kg8.c(gmVar.f(), 3, new a(this.$resultBitmap));
                kg8.c(this.this$0.f(), 3, new b(this.this$0, currentTimeMillis));
            }
            if (this.$resultBitmap.element == null) {
                kg8.H(this.this$0.f(), 3, c.INSTANCE);
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class j0 extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;
        final /* synthetic */ Ref.BooleanRef $shouldRecycleBitmap;
        final /* synthetic */ gm this$0;

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.ObjectRef<Bitmap> objectRef) {
                super(0);
                this.$resultBitmap = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[request] sourceBlock ");
                Bitmap bitmap = this.$resultBitmap.element;
                sb.append(bitmap != null ? a42.v(bitmap) : null);
                return sb.toString();
            }
        }

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $start;
            final /* synthetic */ gm this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, gm gmVar) {
                super(0);
                this.$start = j;
                this.this$0 = gmVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[request] cache invalid, total=");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                edo.a(j, sb, "ms, ");
                sb.append(this.this$0.c);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(Ref.ObjectRef<Bitmap> objectRef, gm gmVar, Ref.BooleanRef booleanRef) {
            super(0);
            this.$resultBitmap = objectRef;
            this.this$0 = gmVar;
            this.$shouldRecycleBitmap = booleanRef;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            long currentTimeMillis = System.currentTimeMillis();
            this.$resultBitmap.element = this.this$0.j();
            gm gmVar = this.this$0;
            if (gmVar.i) {
                kg8.c(gmVar.f(), 3, new a(this.$resultBitmap));
                kg8.c(this.this$0.f(), 3, new b(currentTimeMillis, this.this$0));
            }
            this.$shouldRecycleBitmap.element = false;
            return Boolean.TRUE;
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeLocalFile] " + this.this$0.b + ", decodeOriginal failed bimap is null";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "decodeLocalFile.saveBitmapIntoCache";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ h $decodeOption;
        final /* synthetic */ List<j> $resizedList;
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(gm gmVar, List<j> list, h hVar) {
            super(0);
            this.this$0 = gmVar;
            this.$resizedList = list;
            this.$decodeOption = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.k(d65.c(this.$decodeOption.f4641a), this.$resizedList);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeLocalFile] cancelable isCancelled ";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f() + ".decodeOriginal";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<i> {
        final /* synthetic */ h $decodeOption;
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(gm gmVar, h hVar) {
            super(0);
            this.this$0 = gmVar;
            this.$decodeOption = hVar;
        }

        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Throwable, com.oplus.aiunit.vision.gm$i] */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x01c7, code lost:
            if (r3.isRecycled() == true) goto L_0x01cb;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.gm.i invoke() {
            /*
            // Method dump skipped, instructions count: 492
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gm.p.invoke():com.oplus.aiunit.vision.gm$i");
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resizeBitmap";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<List<? extends j>> {
        final /* synthetic */ h $decodeOption;
        final /* synthetic */ i $decodeResult;
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(gm gmVar, h hVar, i iVar) {
            super(0);
            this.this$0 = gmVar;
            this.$decodeOption = hVar;
            this.$decodeResult = iVar;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.gm$j>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends j> invoke() {
            Bitmap bitmap;
            gm gmVar = this.this$0;
            h hVar = this.$decodeOption;
            i iVar = this.$decodeResult;
            int i = gmVar.k;
            Intrinsics.checkNotNullParameter(hVar, "decodeOption");
            Intrinsics.checkNotNullParameter(iVar, "decodeBitmapInfo");
            long currentTimeMillis = System.currentTimeMillis();
            int e = m6m.e(i);
            ArrayList arrayList = new ArrayList();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Bitmap bitmap2 = iVar.f4642a;
            boolean z = false;
            boolean z2 = !iVar.c && (m6m.j(i) || m6m.h(i)) && m6m.e(iVar.b) >= m6m.e(m6m.b()) && t0d.i(hVar.d);
            Lazy<Boolean> lazy = gm.o;
            if (z2) {
                Bitmap x = w52.x(bitmap2, f.a(), m6m.e(m6m.b()), false, false);
                if (x != null) {
                    booleanRef.element = !Intrinsics.areEqual(x, bitmap2);
                    arrayList.add(new j(x, m6m.b(), tjd.f10378a, false));
                } else {
                    kg8.H(gmVar.f(), 3, new rm(gmVar));
                }
            }
            if (m6m.j(i) || m6m.l(i) || m6m.h(i)) {
                bitmap = w52.y(bitmap2, f.a(), e, false, false);
            } else {
                bitmap = w52.x(bitmap2, f.a(), e, false, false);
            }
            if (booleanRef.element && !Intrinsics.areEqual(bitmap, bitmap2)) {
                z = true;
            }
            booleanRef.element = z;
            if (z) {
                w42.g(bitmap2);
            }
            if (bitmap != null) {
                arrayList.add(new j(bitmap, gmVar.k, tjd.f10378a, true));
            }
            if (gmVar.i) {
                kg8.c(gmVar.f(), 3, new sm(currentTimeMillis, booleanRef, iVar, bitmap));
            }
            return arrayList;
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmapFromCache] cacheAbility is null";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getBitmapFromCache.saveBitmapIntoCache";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<j> $resizedList;
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(gm gmVar, List<j> list) {
            super(0);
            this.this$0 = gmVar;
            this.$resizedList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            gm gmVar = this.this$0;
            gmVar.k(d65.c(gmVar.b.c()), this.$resizedList);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<Boolean> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.this$0.d.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("is_region_cn", false);
                    th = null;
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function0<Boolean> {
        final /* synthetic */ gm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(gm gmVar) {
            super(0);
            this.this$0 = gmVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.this$0.d.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_ultra_hdr", false);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                    th = null;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Convert LHDR to UHDR";
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<Gainmap> {
        final /* synthetic */ up9 $hdrDrawable;
        final /* synthetic */ Bitmap $this_prepareGainmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(up9 up9, Bitmap bitmap) {
            super(0);
            this.$hdrDrawable = up9;
            this.$this_prepareGainmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Gainmap invoke() {
            return vp9.a(this.$hdrDrawable, this.$this_prepareGainmap);
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Decode Gainmap";
        }
    }

    static {
        new f();
    }

    public gm(Context context, swb swb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "originalResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f4639a = context;
        this.b = swb;
        this.c = rxi;
        this.d = z1a;
        this.e = g5a;
        this.f = c7a;
        this.g = k5a;
        this.h = z2;
        fue fue = swb.f10117a.b;
        int i2 = rxi.f9686a;
        StringBuilder a2 = wdo.a(String.valueOf(fue));
        if (i2 == 1) {
            str = ",THUMBNAIL";
        } else if (m6m.i(i2)) {
            str = ",FULL_THUMBNAIL";
        } else if (m6m.j(i2)) {
            str = ",MICRO_THUMBNAIL";
        } else if (m6m.h(i2)) {
            str = ",EXTEND_THUMBNAIL";
        } else if (i2 == 5) {
            str = ",LARGE_THUMBNAIL";
        } else {
            str = bic.a(",", i2);
        }
        a2.append(str);
        this.j = a2.toString();
        this.k = rxi.f9686a;
        d65.c(swb.c());
        this.l = new g(context, swb.f10117a);
        this.m = LazyKt.lazy(new w(this));
        this.n = LazyKt.lazy(new v(this));
    }

    @VisibleForTesting(otherwise = 2)
    public final j a(int i2, Bitmap bitmap) {
        boolean z2;
        boolean z3;
        Bitmap bitmap2;
        boolean z4;
        RectF a2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int e2 = m6m.e(i2);
        sy4 sy4 = this.c.f;
        g gVar = this.l;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(sy4, "inCropParams");
        if (m6m.j(i2) || m6m.l(i2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            sy4 = tjd.f10378a;
        } else if (bse.f(sy4)) {
            wy4 wy4 = (wy4) gVar.c.get(CropRatio.RATIO_1_1);
            if (wy4 == null || (a2 = wy4.a(0)) == null) {
                sy4 = j93.f5809a;
            } else {
                Intrinsics.checkNotNullParameter(a2, "cropRectInPercent");
                sy4 = new xy4(a2);
            }
        }
        Intrinsics.checkNotNullParameter(sy4, "<this>");
        if (bse.f(sy4) || bse.g(sy4)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Object a3 = sy4.a();
            if (a3 instanceof RectF) {
                RectF rectF = (RectF) a3;
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Intrinsics.checkNotNullParameter(rectF, "percentCropRect");
                float f2 = (float) width;
                float f3 = (float) height;
                bitmap2 = w52.s(bitmap, e2, false, false, new Rect(RangesKt.coerceAtLeast(MathKt.roundToInt(rectF.left * f2), 0), RangesKt.coerceAtLeast(MathKt.roundToInt(rectF.top * f3), 0), RangesKt.coerceAtMost(MathKt.roundToInt(rectF.right * f2), width), RangesKt.coerceAtMost(MathKt.roundToInt(rectF.bottom * f3), height)), f.a());
            } else {
                kg8.l(f(), 3, "[cropBitmap] Not support the crop params types..", null);
                bitmap2 = null;
            }
        } else if (bse.f(sy4)) {
            bitmap2 = w52.s(bitmap, e2, true, false, null, f.a());
        } else {
            if (i2 == 14) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                bitmap2 = w52.y(bitmap, f.a(), e2, true, false);
            } else {
                bitmap2 = bitmap;
            }
        }
        if (!Intrinsics.areEqual(bitmap2, bitmap)) {
            w42.g(bitmap);
        }
        if (bitmap2 != null) {
            return new j(bitmap2, this.k, sy4, true);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0197  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(com.oplus.aiunit.vision.gm.h r23, boolean r24) {
        /*
        // Method dump skipped, instructions count: 458
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gm.b(com.oplus.aiunit.vision.gm$h, boolean):android.graphics.Bitmap");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0136  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap c() {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gm.c():android.graphics.Bitmap");
    }

    public Bitmap d(g5a g5a) {
        Intrinsics.checkNotNullParameter(g5a, "cacheAbility");
        return null;
    }

    public final Long e() {
        lu2 a2;
        StorageType storageType;
        g5a g5a = this.e;
        if (g5a == null || (a2 = mu2.a(this.b, tjd.f10378a)) == null) {
            return null;
        }
        rxi rxi = this.c;
        if (rxi.a().a(yu2.c.b)) {
            storageType = StorageType.MEMORY_AND_DISK;
        } else if (rxi.a().a(yu2.e.b)) {
            storageType = StorageType.MEMORY_ONLY;
        } else if (!rxi.a().a(yu2.d.b)) {
            return null;
        } else {
            storageType = StorageType.DISK_ONLY;
        }
        zu2 zu2 = new zu2(rxi.f9686a, storageType, rxi.e, 0, 0.0f, 24);
        g5a.b F3 = g5a.F3();
        if (F3 != null) {
            return F3.d(a2, zu2);
        }
        return null;
    }

    public abstract String f();

    @VisibleForTesting(otherwise = 4)
    public abstract dsa g(h hVar, int i2, rxi rxi, k5a k5a);

    @RequiresApi(34)
    public final void h(Bitmap bitmap) {
        boolean z2;
        IHdrMetadataPack iHdrMetadataPack;
        if (!this.c.d() || !((Boolean) this.m.getValue()).booleanValue() || !m6m.k(this.k)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Gainmap gainmap = null;
        if (!z2) {
            bitmap.setGainmap(null);
        } else if (!a42.i(bitmap)) {
            up9 up9 = (up9) qi8.c(z.INSTANCE, new a0(this));
            if (up9 != null) {
                iHdrMetadataPack = up9.getMetadata();
            } else {
                iHdrMetadataPack = null;
            }
            if (iHdrMetadataPack instanceof LHdrMetadataPack) {
                gainmap = (Gainmap) qi8.c(x.INSTANCE, new y(up9, bitmap));
            } else if (up9 != null) {
                gainmap = up9.b();
            }
            bitmap.setGainmap(gainmap);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v11, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v45, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v50, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v20, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02b0, code lost:
        if (r0 == null) goto L_0x02b2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x027f  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0327  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0335  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0357 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0247  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: i */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.pxa<android.graphics.Bitmap> request() {
        /*
        // Method dump skipped, instructions count: 857
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gm.request():com.oplus.aiunit.vision.pxa");
    }

    public abstract Bitmap j();

    /* JADX WARNING: Removed duplicated region for block: B:58:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0168  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0181  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r25, java.util.List r26) {
        /*
        // Method dump skipped, instructions count: 446
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gm.k(int, java.util.List):void");
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final String f4641a;
        public final Uri b;
        public final int c;
        public final String d;
        public final Function1<Integer, Boolean> e;

        /* compiled from: AbsGalleryMediaBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<Integer, Boolean> {
            final /* synthetic */ swb $localMediaResourceKey;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(swb swb) {
                super(1);
                this.$localMediaResourceKey = swb;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Boolean invoke(int i) {
                return Boolean.valueOf(this.$localMediaResourceKey.f10117a.Z(i));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, Uri uri, int i, String str2, Function1<? super Integer, Boolean> function1) {
            Intrinsics.checkNotNullParameter(str, "filePath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            Intrinsics.checkNotNullParameter(function1, "isYuvAndLargePage");
            this.f4641a = str;
            this.b = uri;
            this.c = i;
            this.d = str2;
            this.e = function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Intrinsics.areEqual(this.f4641a, hVar.f4641a) && Intrinsics.areEqual(this.b, hVar.b) && this.c == hVar.c && Intrinsics.areEqual(this.d, hVar.d) && Intrinsics.areEqual(this.e, hVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f4641a.hashCode() * 31;
            Uri uri = this.b;
            if (uri == null) {
                i = 0;
            } else {
                i = uri.hashCode();
            }
            return this.e.hashCode() + nl.b(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31);
        }

        public final String toString() {
            return "DecodeOption(filePath=" + this.f4641a + ", fileUri=" + this.b + ", mediaId=" + this.c + ", mimeType=" + this.d + ", isYuvAndLargePage=" + this.e + ')';
        }

        public /* synthetic */ h(String str, Uri uri, int i, int i2) {
            this(str, (i2 & 2) != 0 ? null : uri, (i2 & 4) != 0 ? 0 : i, "image/jpeg", (i2 & 16) != 0 ? jm.INSTANCE : null);
        }

        /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
        public h(swb swb) {
            this(swb.c(), swb.a(), swb.d(), swb.f(), new a(swb));
            Intrinsics.checkNotNullParameter(swb, "localMediaResourceKey");
        }
    }

    /* compiled from: AbsGalleryMediaBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f4643a;
        public final int b;
        public final sy4 c;
        public final boolean d;
        public final ColorSpace e;

        public j(Bitmap bitmap, int i, sy4 sy4, boolean z, ColorSpace colorSpace) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(sy4, "cropParams");
            this.f4643a = bitmap;
            this.b = i;
            this.c = sy4;
            this.d = z;
            this.e = colorSpace;
        }

        public final Bitmap a() {
            return this.f4643a;
        }

        public final boolean b() {
            return this.f4643a.isRecycled();
        }

        public final boolean c() {
            return this.d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            if (Intrinsics.areEqual(this.f4643a, jVar.f4643a) && this.b == jVar.b && Intrinsics.areEqual(this.c, jVar.c) && this.d == jVar.d && Intrinsics.areEqual(this.e, jVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.b, this.f4643a.hashCode() * 31, 31);
            int a3 = rd5.a(this.d, (this.c.hashCode() + a2) * 31, 31);
            ColorSpace colorSpace = this.e;
            if (colorSpace == null) {
                i = 0;
            } else {
                i = colorSpace.hashCode();
            }
            return a3 + i;
        }

        public final String toString() {
            return "ResizedBitmapInfo(bitmap=" + this.f4643a + ", thumbnailType=" + this.b + ", cropParams=" + this.c + ", isRequested=" + this.d + ", colorSpace=" + this.e + ')';
        }

        public /* synthetic */ j(Bitmap bitmap, int i, sy4 sy4, boolean z) {
            this(bitmap, i, sy4, z, bitmap.getColorSpace());
        }
    }
}
