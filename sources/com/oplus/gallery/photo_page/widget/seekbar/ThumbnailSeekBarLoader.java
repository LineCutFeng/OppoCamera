package com.oplus.gallery.photo_page.widget.seekbar;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Size;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.w42;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: ThumbnailSeekBarLoader.kt */
@SourceDebugExtension({"SMAP\nThumbnailSeekBarLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailSeekBarLoader.kt\ncom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,544:1\n1#2:545\n17#3,5:546\n22#3:553\n1313#4,2:551\n1549#5:554\n1620#5,3:555\n1855#5,2:558\n*S KotlinDebug\n*F\n+ 1 ThumbnailSeekBarLoader.kt\ncom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader\n*L\n218#1:546,5\n218#1:553\n238#1:551,2\n333#1:554\n333#1:555,3\n347#1:558,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ThumbnailSeekBarLoader {
    public c b;
    public e d;
    public a e;
    public Job g;

    /* renamed from: a  reason: collision with root package name */
    public Interpolator f14670a = new LinearInterpolator();
    public c c = new c(0);
    public final AtomicLong f = new AtomicLong(0);
    public boolean h = true;

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader$PanelSpecMode;", "", "(Ljava/lang/String;I)V", "AUTO_SIZE", "SLICE_SIZE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PanelSpecMode extends Enum<PanelSpecMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PanelSpecMode[] $VALUES;
        public static final PanelSpecMode AUTO_SIZE = new PanelSpecMode("AUTO_SIZE", 0);
        public static final PanelSpecMode SLICE_SIZE = new PanelSpecMode("SLICE_SIZE", 1);

        private static final /* synthetic */ PanelSpecMode[] $values() {
            return new PanelSpecMode[]{AUTO_SIZE, SLICE_SIZE};
        }

        static {
            PanelSpecMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PanelSpecMode(String str, int i) {
        }

        public static EnumEntries<PanelSpecMode> getEntries() {
            return $ENTRIES;
        }

        public static PanelSpecMode valueOf(String str) {
            return (PanelSpecMode) Enum.valueOf(PanelSpecMode.class, str);
        }

        public static PanelSpecMode[] values() {
            return (PanelSpecMode[]) $VALUES.clone();
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f14671a;
        public final Canvas b;
        public final b c;
        public boolean d;
        public final ReentrantLock e = new ReentrantLock();

        public a(Bitmap bitmap, Canvas canvas, b bVar) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(bVar, "bitmapData");
            this.f14671a = bitmap;
            this.b = canvas;
            this.c = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14671a, aVar.f14671a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f14671a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "BitmapCache(bitmap=" + this.f14671a + ", canvas=" + this.b + ", bitmapData=" + this.c + ')';
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f14672a;
        public final c b;
        public final boolean c;

        public b(Bitmap bitmap, c cVar, boolean z) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(cVar, "bitmapSpec");
            this.f14672a = bitmap;
            this.b = cVar;
            this.c = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14672a, bVar.f14672a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Boolean.hashCode(this.c) + ((hashCode + (this.f14672a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BitmapData(bitmap=");
            sb.append(this.f14672a);
            sb.append(", bitmapSpec=");
            sb.append(this.b);
            sb.append(", hasContent=");
            return lg2.c(sb, this.c, ')');
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14673a;
        public final boolean b;
        public final Size c;
        public final int d;
        public final Size e;
        public final int f;
        public final PanelSpecMode g;
        public final Lazy h;
        public final Lazy i;

        /* compiled from: ThumbnailSeekBarLoader.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14674a;

            static {
                int[] iArr = new int[PanelSpecMode.values().length];
                try {
                    iArr[PanelSpecMode.AUTO_SIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PanelSpecMode.SLICE_SIZE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14674a = iArr;
            }
        }

        /* compiled from: ThumbnailSeekBarLoader.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(d.a(this.this$0.c) || d.a(this.this$0.e) || this.this$0.f <= 0);
            }
        }

        /* compiled from: ThumbnailSeekBarLoader.kt */
        /* renamed from: com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0902c extends Lambda implements Function0<f> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0902c(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final f invoke() {
                c cVar = this.this$0;
                cVar.getClass();
                if (((Boolean) cVar.h.getValue()).booleanValue()) {
                    return new f(0);
                }
                int i = a.f14674a[cVar.g.ordinal()];
                int i2 = cVar.f;
                int i3 = cVar.d;
                Size size = cVar.e;
                if (i == 1) {
                    Size size2 = cVar.c;
                    int width = size2.getWidth();
                    int height = size2.getHeight();
                    int width2 = size.getWidth();
                    int min = Math.min(height, size.getHeight());
                    int i4 = width2 + i3;
                    int min2 = Math.min(i2, (width + i3) / i4);
                    return new f(new Size(width2, min), new Size((i4 * min2) - i3, Math.min(height, size.getHeight())), min2, i3);
                } else if (i == 2) {
                    int width3 = size.getWidth();
                    return new f(new Size(width3, size.getHeight()), new Size(((width3 + i3) * i2) - i3, size.getHeight()), i2, i3);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public c() {
            this(0);
        }

        public final f a() {
            return (f) this.i.getValue();
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14673a == (cVar = (c) obj).f14673a && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c) && this.d == cVar.d && Intrinsics.areEqual(this.e, cVar.e) && this.f == cVar.f && this.g == cVar.g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = rd5.a(this.b, Boolean.hashCode(this.f14673a) * 31, 31);
            int a3 = l65.a(this.d, (this.c.hashCode() + a2) * 31, 31);
            return this.g.hashCode() + l65.a(this.f, (this.e.hashCode() + a3) * 31, 31);
        }

        public final String toString() {
            return "BitmapSpec(shouldAutoRecycle=" + this.f14673a + ", isRtl=" + this.b + ", constraintSize=" + this.c + ", sliceGap=" + this.d + ", sliceSize=" + this.e + ", sliceMaxCount=" + this.f + ", panelMeasureMode=" + this.g + ')';
        }

        public c(boolean z, boolean z2, Size size, int i, Size size2, int i2, PanelSpecMode panelSpecMode) {
            Intrinsics.checkNotNullParameter(size, "constraintSize");
            Intrinsics.checkNotNullParameter(size2, "sliceSize");
            Intrinsics.checkNotNullParameter(panelSpecMode, "panelMeasureMode");
            this.f14673a = z;
            this.b = z2;
            this.c = size;
            this.d = i;
            this.e = size2;
            this.f = i2;
            this.g = panelSpecMode;
            this.h = LazyKt.lazy(new b(this));
            this.i = LazyKt.lazy(new C0902c(this));
        }

        public /* synthetic */ c(int i) {
            this(true, false, new Size(0, 0), 0, new Size(0, 0), 15, PanelSpecMode.AUTO_SIZE);
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* compiled from: ThumbnailSeekBarLoader.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ String $reason;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Bitmap bitmap) {
                super(0);
                this.$reason = str;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[recycleBitmap] reason=" + this.$reason + ",  hashCode=" + this.$bitmap.hashCode();
            }
        }

        public static final boolean a(Size size) {
            if (size.getWidth() <= 0 || size.getHeight() <= 0) {
                return true;
            }
            return false;
        }

        public static void b(Bitmap bitmap, String str) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(str, "reason");
            if (bi8.i0() || bi8.h0()) {
                kg8.s("ThumbnailSeekBarLoader", 3, null, new a(str, bitmap), 4);
                new Exception().printStackTrace();
            }
            w42.g(bitmap);
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public interface e {
        void a(b bVar, String str);
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f14675a;
        public final int b;
        public final Size c;
        public final Size d;

        public f() {
            this(0);
        }

        public final boolean equals(Object obj) {
            f fVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && this.f14675a == (fVar = (f) obj).f14675a && this.b == fVar.b && Intrinsics.areEqual(this.c, fVar.c) && Intrinsics.areEqual(this.d, fVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = l65.a(this.b, Integer.hashCode(this.f14675a) * 31, 31);
            return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
        }

        public final String toString() {
            return "PanelSpec(sliceCount=" + this.f14675a + ", sliceGap=" + this.b + ", sliceSize=" + this.c + ", panelSize=" + this.d + ')';
        }

        public f(Size size, Size size2, int i, int i2) {
            Intrinsics.checkNotNullParameter(size, "sliceSize");
            Intrinsics.checkNotNullParameter(size2, "panelSize");
            this.f14675a = i;
            this.b = i2;
            this.c = size;
            this.d = size2;
        }

        public /* synthetic */ f(int i) {
            this(new Size(0, 0), new Size(0, 0), 0, 0);
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final long f14676a;
        public final int b;
        public final Bitmap c;
        public final a d;

        public g(long j, int i, Bitmap bitmap, a aVar) {
            Intrinsics.checkNotNullParameter(bitmap, "rawBitmap");
            Intrinsics.checkNotNullParameter(aVar, "bitmapCache");
            this.f14676a = j;
            this.b = i;
            this.c = bitmap;
            this.d = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            if (this.f14676a == gVar.f14676a && this.b == gVar.b && Intrinsics.areEqual(this.c, gVar.c) && Intrinsics.areEqual(this.d, gVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + mi.a(this.c, l65.a(this.b, Long.hashCode(this.f14676a) * 31, 31), 31);
        }

        public final String toString() {
            return "SliceRecord(loadingId=" + this.f14676a + ", index=" + this.b + ", rawBitmap=" + this.c + ", bitmapCache=" + this.d + ')';
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;
        final /* synthetic */ ThumbnailSeekBarLoader this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, ThumbnailSeekBarLoader thumbnailSeekBarLoader) {
            super(0);
            this.$from = str;
            this.this$0 = thumbnailSeekBarLoader;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doInvalidBitmap] from=" + this.$from + " panelSpec: " + this.this$0.c.a() + ", empty";
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[doInvalidBitmap] from="), this.$from, " sliceCount is not a positive number, skip");
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[doInvalidBitmap] from="), this.$from, " scheduling");
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader$doInvalidBitmap$4", f = "ThumbnailSeekBarLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nThumbnailSeekBarLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailSeekBarLoader.kt\ncom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader$doInvalidBitmap$4\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,544:1\n1#2:545\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ a $bitmapCache;
        final /* synthetic */ long $loadingId;
        final /* synthetic */ c $sliceRetrieverFactory;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ThumbnailSeekBarLoader this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(c cVar, ThumbnailSeekBarLoader thumbnailSeekBarLoader, a aVar, long j, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$sliceRetrieverFactory = cVar;
            this.this$0 = thumbnailSeekBarLoader;
            this.$bitmapCache = aVar;
            this.$loadingId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.$sliceRetrieverFactory, this.this$0, this.$bitmapCache, this.$loadingId, continuation);
            kVar.L$0 = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                b create = this.$sliceRetrieverFactory.create();
                ThumbnailSeekBarLoader thumbnailSeekBarLoader = this.this$0;
                a aVar = this.$bitmapCache;
                long j = this.$loadingId;
                try {
                    Result.Companion companion = Result.Companion;
                    ThumbnailSeekBarLoader.a(thumbnailSeekBarLoader, aVar, j, create);
                    Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                create.release();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[doInvalidBitmap] from="), this.$from, " bitmapCache is null, skip");
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[doInvalidBitmap] from="), this.$from, " sliceRetrieverFactory is null, skip");
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ a $bitmapCache;
        final /* synthetic */ b $bitmapData;
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, b bVar, a aVar) {
            super(0);
            this.$from = str;
            this.$bitmapData = bVar;
            this.$bitmapCache = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performInvalidateBitmap] from=" + this.$from + ", copyBitmap hashCode=" + this.$bitmapData.f14672a.hashCode() + ", srcHashCode=" + this.$bitmapCache.c.f14672a.hashCode();
        }
    }

    /* compiled from: ThumbnailSeekBarLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader$performInvalidateBitmap$2", f = "ThumbnailSeekBarLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ b $bitmapData;
        final /* synthetic */ String $from;
        int label;
        final /* synthetic */ ThumbnailSeekBarLoader this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ThumbnailSeekBarLoader thumbnailSeekBarLoader, b bVar, String str, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = thumbnailSeekBarLoader;
            this.$bitmapData = bVar;
            this.$from = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, this.$bitmapData, this.$from, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = this.this$0.d;
                if (eVar != null) {
                    b bVar = this.$bitmapData;
                    eVar.a(bVar, "performInvalidateBitmap(" + this.$from + ')');
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        new d();
    }

    /* JADX INFO: finally extract failed */
    public static final void a(ThumbnailSeekBarLoader thumbnailSeekBarLoader, a aVar, long j2, b bVar) {
        boolean z;
        Iterator it;
        long j3;
        int i2;
        int i3;
        thumbnailSeekBarLoader.getClass();
        kg8.z("ThumbnailSeekBarLoader", null, new f(j2, aVar));
        long currentTimeMillis = System.currentTimeMillis();
        f a2 = aVar.c.b.a();
        Size size = a2.c;
        int i4 = a2.f14675a;
        Iterator it2 = SequencesKt___SequencesKt.mapIndexedNotNull(SequencesKt.map(SequencesKt.map(SequencesKt.map(CollectionsKt.asSequence(RangesKt.until(0, i4)), new h(i4)), new i(thumbnailSeekBarLoader)), new j(thumbnailSeekBarLoader, j2, bVar, size)), new k(j2, aVar)).iterator();
        while (it2.hasNext()) {
            g gVar = (g) it2.next();
            Bitmap bitmap = gVar.c;
            if (thumbnailSeekBarLoader.f.get() != gVar.f14676a) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                d.b(bitmap, "isLoadIdExpired");
            } else if (d.a(new Size(bitmap.getWidth(), bitmap.getHeight()))) {
                d.b(bitmap, "emptySize");
            } else {
                a aVar2 = gVar.d;
                c cVar = aVar2.c.b;
                f a3 = cVar.a();
                Size size2 = new Size(bitmap.getWidth(), bitmap.getHeight());
                Rect rect = new Rect();
                Size size3 = a3.c;
                it = it2;
                j3 = currentTimeMillis;
                double width = ((double) size2.getWidth()) / ((double) size2.getHeight());
                double width2 = ((double) size3.getWidth()) / ((double) size3.getHeight());
                if (width < width2) {
                    int width3 = (int) (((double) size2.getWidth()) / width2);
                    int height = (size2.getHeight() - width3) / 2;
                    rect.set(0, height, size2.getWidth(), width3 + height);
                } else {
                    int height2 = (int) (((double) size2.getHeight()) * width2);
                    int width4 = (size2.getWidth() - height2) / 2;
                    rect.set(width4, 0, height2 + width4, size2.getHeight());
                }
                boolean z2 = cVar.b;
                Size size4 = a3.c;
                if (z2) {
                    i2 = a3.d.getWidth() - size4.getWidth();
                } else {
                    i2 = 0;
                }
                if (z2) {
                    i3 = -1;
                } else {
                    i3 = 1;
                }
                IntRange until = RangesKt.until(gVar.b, a3.f14675a);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until, 10));
                for (Iterator<Integer> it3 = until.iterator(); it3.hasNext(); it3 = it3) {
                    int width5 = ((size4.getWidth() + a3.b) * ((IntIterator) it3).nextInt() * i3) + i2;
                    Rect rect2 = new Rect();
                    rect2.set(width5, 0, size4.getWidth() + width5, size4.getHeight());
                    arrayList.add(rect2);
                }
                StringBuilder sb = new StringBuilder("[doDrawBitmap] sampleRegion: ");
                sb.append(rect);
                sb.append(", drawingRegions: ");
                sb.append(arrayList);
                sb.append(", isRtl: ");
                k3c.a(sb, z2, "ThumbnailSeekBarLoader", null);
                thumbnailSeekBarLoader.h = false;
                kg8.e("ThumbnailSeekBarLoader", "performDrawSlice: with lock", null);
                ReentrantLock reentrantLock = aVar2.e;
                reentrantLock.lock();
                try {
                    if (aVar2.d) {
                        kg8.K("ThumbnailSeekBarLoader", "[performDrawSlice] bitmapCache had released", null);
                        reentrantLock.unlock();
                    } else {
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            aVar2.b.drawBitmap(bitmap, rect, (Rect) it4.next(), (Paint) null);
                        }
                        Unit unit = Unit.INSTANCE;
                        reentrantLock.unlock();
                        kg8.e("ThumbnailSeekBarLoader", "performDrawSlice: unlocked", null);
                    }
                    thumbnailSeekBarLoader.c(aVar2, true, "doDrawBitmap");
                    d.b(bitmap, "doDrawBitmap_finish");
                    it2 = it;
                    currentTimeMillis = j3;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            it = it2;
            j3 = currentTimeMillis;
            it2 = it;
            currentTimeMillis = j3;
        }
        kg8.z("ThumbnailSeekBarLoader", null, new g(j2, System.currentTimeMillis() - currentTimeMillis, aVar));
    }

    public final void b(String str) {
        long incrementAndGet = this.f.incrementAndGet();
        Job job = this.g;
        boolean z = true;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
        a aVar = this.e;
        if (aVar != null) {
            if (!this.h) {
                this.h = true;
                if (bi8.i0() || bi8.h0()) {
                    kg8.P("ThumbnailSeekBarLoader", null, new l(aVar), 2);
                }
                aVar.f14671a.eraseColor(0);
            }
            c(aVar, false, "eraseBitmap");
        }
        a aVar2 = this.e;
        if (aVar2 == null) {
            kg8.c("ThumbnailSeekBarLoader", 3, new l(str));
            return;
        }
        c cVar = this.b;
        if (cVar == null) {
            kg8.c("ThumbnailSeekBarLoader", 3, new m(str));
            return;
        }
        b bVar = aVar2.c;
        f a2 = bVar.b.a();
        if (a2.f14675a > 0 && !d.a(a2.c) && !d.a(a2.d)) {
            z = false;
        }
        if (z) {
            kg8.c("ThumbnailSeekBarLoader", 3, new h(str, this));
        } else if (bVar.b.a().f14675a <= 0) {
            kg8.H("ThumbnailSeekBarLoader", 3, new i(str));
        } else {
            kg8.c("ThumbnailSeekBarLoader", 3, new j(str));
            this.g = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new k(cVar, this, aVar2, incrementAndGet, null), 3, null);
        }
    }

    public final void c(a aVar, boolean z, String str) {
        b bVar;
        if (aVar != null && (bVar = aVar.c) != null) {
            Bitmap bitmap = bVar.f14672a;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            c cVar = bVar.b;
            Intrinsics.checkNotNullParameter(cVar, "bitmapSpec");
            b bVar2 = new b(bitmap, cVar, z);
            bVar2.f14672a.prepareToDraw();
            if (bi8.i0() || bi8.h0()) {
                kg8.s("ThumbnailSeekBarLoader", 3, null, new n(str, bVar2, aVar), 4);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new o(this, bVar2, str, null), 2, null);
        }
    }

    public final void d() {
        a aVar = this.e;
        if (aVar != null) {
            ReentrantLock reentrantLock = aVar.e;
            reentrantLock.lock();
            try {
                aVar.d = true;
                if (aVar.c.b.f14673a) {
                    Bitmap bitmap = aVar.f14671a;
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Intrinsics.checkNotNullParameter("shouldAutoRecycle", "reason");
                    if (bi8.i0() || bi8.h0()) {
                        kg8.s("ThumbnailSeekBarLoader", 3, null, new d.a("shouldAutoRecycle", bitmap), 4);
                        new Exception().printStackTrace();
                    }
                    w42.g(bitmap);
                }
                aVar.b.setBitmap(null);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
        this.e = null;
    }
}
