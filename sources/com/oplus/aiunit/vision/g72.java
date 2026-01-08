package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import androidx.annotation.VisibleForTesting;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.j62;
import com.oplus.aiunit.vision.l62;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.foundation.cache.diskcache.BlockCache;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BlockSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nBlockSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/BlockSlidingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,759:1\n1#2:760\n1855#3,2:761\n*S KotlinDebug\n*F\n+ 1 BlockSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/BlockSlidingWindow\n*L\n99#1:761,2\n*E\n"})
/* loaded from: classes10.dex */
public final class g72 extends com.oplus.gallery.business_lib.timeline.viewmodel.a implements r4a, a.c {
    public static final /* synthetic */ int H = 0;
    public final String B;
    public final j62.a D;
    public final Lazy C = LazyKt.lazy(j.INSTANCE);
    public final LinkedHashMap E = new LinkedHashMap();
    public final a F = new a();
    public final rim G = new rim(this, 8);

    /* compiled from: BlockSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nBlockSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/BlockSlidingWindow$BlockDataUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,759:1\n1855#2,2:760\n1855#2,2:763\n1855#2,2:765\n1#3:762\n*S KotlinDebug\n*F\n+ 1 BlockSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/BlockSlidingWindow$BlockDataUpdater\n*L\n659#1:760,2\n704#1:763,2\n710#1:765,2\n*E\n"})
    /* loaded from: classes10.dex */
    public final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final HashSet<Integer> f4443a = new HashSet<>(32);
        public final HashMap<Integer, BlockCache> b = new HashMap<>(16);
        public final HashSet<Integer> c = new HashSet<>(32);
        public final Object d = new Object();

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        public static final boolean a(g72 g72, int i, BlockCache blockCache, x62 x62, int i2) {
            qlc o;
            boolean z;
            boolean z2;
            int i3;
            vam u = g72.u(i2);
            int i4 = 0;
            if (u == null || (o = g72.o(i2)) == null) {
                return false;
            }
            int i5 = g72.t().i(i2, i);
            int itemIndexInBlock = blockCache.f13958a.getItemIndexInBlock(l62.c.a(o.p(), o.x(), o.z(), o.o()));
            if (itemIndexInBlock < 0) {
                return false;
            }
            int i6 = g72.t().i(i2, i);
            int K = o.K();
            if (i6 >= 0) {
                Lazy lazy = x62.i;
                if (i6 < ((int[]) lazy.getValue()).length) {
                    ((int[]) lazy.getValue())[i6] = K;
                }
            }
            if (i5 < 0 || i5 >= x62.b().length) {
                z = false;
            } else {
                z = true;
            }
            if (z && itemIndexInBlock >= 0 && itemIndexInBlock < x62.b().length) {
                x62.b()[i5] = itemIndexInBlock;
            }
            Intrinsics.checkNotNullParameter(u, "viewData");
            if (i5 >= 0) {
                int i7 = x62.d;
                IntRange until = RangesKt.until(i7, x62.c + i7);
                int first = until.getFirst();
                int last = until.getLast();
                int i8 = x62.d + i5;
                if (first > i8 || i8 > last) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) x62.g.getValue();
                    ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                        i3 = reentrantReadWriteLock.getReadHoldCount();
                    } else {
                        i3 = 0;
                    }
                    for (int i9 = 0; i9 < i3; i9++) {
                        readLock.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                    writeLock.lock();
                    try {
                        ((Map) x62.h.getValue()).put(Integer.valueOf(i5), u);
                        u.g = x62;
                        Unit unit = Unit.INSTANCE;
                        return true;
                    } finally {
                        while (i4 < i3) {
                            readLock.lock();
                            i4++;
                        }
                        writeLock.unlock();
                    }
                }
            }
            kg8.o("TIMELINE.BlockData", "addViewData. out of item range. index=" + i5 + ", " + x62, null);
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            BlockCache remove;
            boolean z;
            boolean z2;
            g72 g72;
            com.oplus.gallery.business_lib.timeline.viewmodel.b bVar;
            this.c.clear();
            Object obj = this.d;
            g72 g722 = g72.this;
            synchronized (obj) {
                Set<Integer> keySet = this.b.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
                Integer num = (Integer) CollectionsKt.firstOrNull(keySet);
                if (num == null) {
                    i = -1;
                } else {
                    Intrinsics.checkNotNull(num);
                    i = num.intValue();
                }
                remove = this.b.remove(Integer.valueOf(i));
                Iterator<Integer> it = g722.t().j(i).iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    if (this.f4443a.remove(Integer.valueOf(nextInt))) {
                        this.c.add(Integer.valueOf(nextInt));
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            BlockCache blockCache = remove;
            if (blockCache != null) {
                HashSet<Integer> hashSet = this.c;
                System.currentTimeMillis();
                Bitmap bitmap = blockCache.b.get();
                if (bitmap == null) {
                    mq.b("updateBlockData. blockBitmap is null, blockIndex:", i, g72.this.B, 3);
                } else {
                    g72 g723 = g72.this;
                    int i2 = g72.H;
                    x62 P = g723.P(i);
                    if (P != null) {
                        boolean z3 = false;
                        if (hashSet.contains(Integer.valueOf(g72.this.t().j(i).getFirst()))) {
                            IntRange j = g72.this.t().j(i);
                            g72 g724 = g72.this;
                            Iterator<Integer> it2 = j.iterator();
                            z2 = false;
                            while (it2.hasNext()) {
                                z2 |= a(g724, i, blockCache, P, ((IntIterator) it2).nextInt());
                            }
                        } else {
                            g72 g725 = g72.this;
                            Iterator<Integer> it3 = hashSet.iterator();
                            z2 = false;
                            while (it3.hasNext()) {
                                z2 |= a(g725, i, blockCache, P, it3.next().intValue());
                            }
                        }
                        if (!z2) {
                            kg8.H(g72.this.B, 3, new f72(i));
                        } else {
                            synchronized (P) {
                                z62 a2 = P.a();
                                a2.j = bitmap;
                                a2.g.setShader(a42.u(bitmap));
                                x62.d(bitmap);
                            }
                            g72 g726 = g72.this;
                            if (i < 0) {
                                g726.getClass();
                            } else {
                                z3 = g726.v.d.contains(i);
                            }
                            if (z3 && (bVar = (g72 = g72.this).r) != null) {
                                bVar.invoke((com.oplus.gallery.business_lib.timeline.viewmodel.b) g72);
                            }
                            int i3 = g72.H;
                        }
                    }
                }
            }
            synchronized (this.d) {
                z = !this.b.isEmpty();
            }
            if (z) {
                Handler n = g72.this.n();
                if (n != null) {
                    n.removeCallbacks(this);
                }
                Handler n2 = g72.this.n();
                if (n2 != null) {
                    n2.post(this);
                }
            }
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4444a;

        static {
            int[] iArr = new int[TimeNodeType.values().length];
            try {
                iArr[TimeNodeType.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeNodeType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4444a = iArr;
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $buildCount;
        final /* synthetic */ Ref.IntRef $freeCount;
        final /* synthetic */ IntRange $newRange;
        final /* synthetic */ IntRange $oldRange;
        final /* synthetic */ g72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(g72 g72, Ref.IntRef intRef, Ref.IntRef intRef2, IntRange intRange, IntRange intRange2) {
            super(0);
            this.this$0 = g72;
            this.$freeCount = intRef;
            this.$buildCount = intRef2;
            this.$oldRange = intRange;
            this.$newRange = intRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeBuildBlockData. fg:" + this.this$0.q + ", free:" + this.$freeCount.element + ", build:" + this.$buildCount.element + ", old:" + this.$oldRange + ", new:" + this.$newRange;
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ g72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(g72 g72) {
            super(0);
            this.this$0 = g72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int length = this.this$0.t().c.length;
            for (int i = 0; i < length; i++) {
                this.this$0.Q(i);
            }
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ IntRange $newItemRange;
        final /* synthetic */ g72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(IntRange intRange, IntRange intRange2, g72 g72) {
            super(0);
            this.$newItemRange = intRange;
            this.$itemRange = intRange2;
            this.this$0 = g72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange. invalid visible, visible(" + this.$newItemRange + "),origin(" + this.$itemRange + "), totalSize: " + this.this$0.j;
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $blockRange;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(IntRange intRange) {
            super(0);
            this.$blockRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange. block wrong, block" + this.$blockRange;
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ afi $oldRangeInfo;
        final /* synthetic */ g72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(g72 g72, afi afi) {
            super(0);
            this.this$0 = g72;
            this.$oldRangeInfo = afi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            g72 g72 = this.this$0;
            if (!g72.q) {
                mtk mtk = g72.g;
                boolean z = false;
                if (mtk != null && mtk.j(g72)) {
                    z = true;
                }
                if (!z) {
                    g72 g722 = this.this$0;
                    g722.R(g722.v.d, this.$oldRangeInfo.d);
                    g72 g723 = this.this$0;
                    g723.l(g723.v.f1913a, this.$oldRangeInfo.f1913a);
                    return;
                }
            }
            g72 g724 = this.this$0;
            g724.R(g724.v.e, this.$oldRangeInfo.e);
            g72 g725 = this.this$0;
            g725.l(g725.v.b, this.$oldRangeInfo.b);
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ afi $oldRangeInfo;
        final /* synthetic */ long $time;
        final /* synthetic */ g72 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(g72 g72, long j, afi afi) {
            super(0);
            this.this$0 = g72;
            this.$time = j;
            this.$oldRangeInfo = afi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setVisibleRange. end, fg:");
            sb.append(this.this$0.q);
            sb.append(", time:");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", newRange:");
            sb.append(this.this$0.v);
            sb.append(", oldRange:");
            sb.append(this.$oldRangeInfo);
            return sb.toString();
        }
    }

    /* compiled from: BlockSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getColor(R$color.base_timeline_gray_placeholder_color));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g72(x8j x8j, Function0<? extends com.oplus.gallery.framework.abilities.data.model.a<qlc>> function0, boolean z) {
        super(x8j, function0, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(function0, "onModelGetter");
        this.B = "TIMELINE.BlockSlidingWindow#" + x8j.f12011a;
        int i2 = x8j.m;
        int i3 = x8j.f;
        int i4 = x8j.g;
        int i5 = x8j.k;
        j62.a aVar = new j62.a(i2, i3, i4, i5, i5 / x8j.s, x8j.c, x8j.d, x8j.n);
        this.D = aVar;
        Lazy<j62> lazy = j62.c;
        j62 a2 = j62.c.a();
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        a2.a(aVar).q = this;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void C() {
        super.C();
        fw4.g(null, new e(this), 3);
        Lazy<j62> lazy = j62.c;
        j62 a2 = j62.c.a();
        j62.a aVar = this.D;
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new m62(a2.a(aVar), null), 3, null);
        j62 a3 = j62.c.a();
        a3.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        a3.a(aVar).q = null;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void D() {
        com.oplus.gallery.business_lib.timeline.viewmodel.b bVar;
        super.D();
        Lazy<j62> lazy = j62.c;
        j62 a2 = j62.c.a();
        j62.a aVar = this.D;
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        a2.a(aVar).p(true);
        boolean z = false;
        if (t().g) {
            t().g = false;
            Handler n = n();
            if (n != null) {
                n.post(new qim(this, 8));
            }
        }
        StringBuilder sb = new StringBuilder("buildActiveBlockData. fg: ");
        sb.append(this.q);
        sb.append(", ");
        afi afi = this.v;
        sb.append(afi);
        kg8.b(this.B, 3, sb.toString());
        IntRange intRange = afi.e;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                if (P(first) != null && afi.d.contains(first)) {
                    z = true;
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        if (z && (bVar = this.r) != null) {
            bVar.invoke((com.oplus.gallery.business_lib.timeline.viewmodel.b) this);
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void G() {
        super.G();
        Lazy<j62> lazy = j62.c;
        j62 a2 = j62.c.a();
        j62.a aVar = this.D;
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new o62(a2.a(aVar), null), 3, null);
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void H(int i2, qlc qlc, vam vam) {
        Intrinsics.checkNotNullParameter(vam, "viewData");
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        x62 x62 = vam.g;
        if (x62 != null) {
            int b2 = t().b(i2);
            int i3 = t().i(i2, b2);
            b bVar = null;
            if (x62.b != b2) {
                vam.e = null;
                vam.g = null;
            } else {
                ReentrantReadWriteLock.ReadLock readLock = ((ReentrantReadWriteLock) x62.g.getValue()).readLock();
                readLock.lock();
                try {
                    vam vam2 = (vam) ((Map) x62.h.getValue()).get(Integer.valueOf(i3));
                    readLock.unlock();
                    if (!Intrinsics.areEqual(vam, vam2)) {
                        a.e eVar = vam.e;
                        if (eVar instanceof b) {
                            bVar = (b) eVar;
                        }
                        if (bVar != null && bVar.g()) {
                            bVar.q();
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    readLock.unlock();
                    throw th;
                }
            }
        }
        super.H(i2, qlc, vam);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void L(IntRange intRange, IntRange intRange2, IntRange intRange3) {
        int i2;
        com.oplus.gallery.business_lib.timeline.viewmodel.b bVar;
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        long currentTimeMillis = System.currentTimeMillis();
        IntRange intRange4 = new IntRange(intRange.getFirst(), RangesKt.coerceAtMost(intRange.getLast(), this.j - 1));
        boolean isEmpty = intRange4.isEmpty();
        String str = this.B;
        if (!isEmpty) {
            int k = w65.k(intRange4);
            x8j x8j = this.f13679a;
            if (k <= x8j.h && intRange4.getFirst() >= 0 && intRange4.getLast() <= this.j - 1) {
                if (intRange2.isEmpty() || w65.k(intRange2) > (i2 = x8j.k)) {
                    kg8.H(str, 3, new g(intRange2));
                    return;
                }
                afi afi = new afi();
                afi afi2 = this.v;
                IntRange intRange5 = afi2.f1913a;
                Intrinsics.checkNotNullParameter(intRange5, "<set-?>");
                afi.f1913a = intRange5;
                IntRange intRange6 = afi2.d;
                Intrinsics.checkNotNullParameter(intRange6, "<set-?>");
                afi.d = intRange6;
                IntRange intRange7 = afi2.b;
                Intrinsics.checkNotNullParameter(intRange7, "<set-?>");
                afi.b = intRange7;
                IntRange intRange8 = afi2.e;
                Intrinsics.checkNotNullParameter(intRange8, "<set-?>");
                afi.e = intRange8;
                Intrinsics.checkNotNullParameter(intRange4, "<set-?>");
                afi2.f1913a = intRange4;
                Intrinsics.checkNotNullParameter(intRange2, "<set-?>");
                afi2.d = intRange2;
                int first = intRange2.getFirst();
                int last = intRange2.getLast();
                int coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((((first + last) + 1) / 2) - (i2 / 2), t().a() - i2), 0);
                IntRange until = RangesKt.until(coerceAtLeast, RangesKt.coerceAtMost(i2, t().a()) + coerceAtLeast);
                IntRange intRange9 = new IntRange(t().j(until.getFirst()).getFirst(), RangesKt.coerceAtMost(t().j(until.getLast()).getLast(), this.j - 1));
                if (intRange9.isEmpty() || intRange9.getFirst() < 0 || intRange9.getLast() > this.j - 1) {
                    kg8.l(str, 3, "setActiveBlockRange. invalid activeRange(" + intRange9 + "), origin(" + new IntRange(first, last) + "), totalSize: " + this.j, null);
                } else {
                    if (w65.k(intRange9) > x8j.h) {
                        kg8.l(str, 3, "setActiveBlockRange. (BlockCacheSize x CountOfBlock) must less than ActiveCacheSize.", null);
                    }
                    kg8.b(str, 3, "setActiveBlockRange. newBlock:" + until + ", newActive:" + intRange9 + ", old:" + afi2);
                    if (w65.i(afi2.b, intRange9)) {
                        Intrinsics.checkNotNullParameter(intRange9, "<set-?>");
                        afi2.b = intRange9;
                        M(intRange9);
                    }
                    Intrinsics.checkNotNullParameter(until, "<set-?>");
                    afi2.e = until;
                }
                this.s.f(afi2.f1913a, afi2.b);
                J(new h(this, afi));
                if (w65.i(afi2.f1913a, afi.f1913a) && (bVar = this.r) != null) {
                    bVar.invoke((com.oplus.gallery.business_lib.timeline.viewmodel.b) this);
                }
                I();
                kg8.c(str, 3, new i(this, currentTimeMillis, afi));
                return;
            }
        }
        kg8.H(str, 3, new f(intRange4, intRange, this));
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void N(ExtraMap extraMap, qlc qlc) {
        Intrinsics.checkNotNullParameter(extraMap, "map");
        if (qlc != null) {
            extraMap.put("thumbRotation", Integer.valueOf(vlc.g(qlc)));
            String o = qlc.o();
            if (o != null) {
                Intrinsics.checkNotNull(o);
                extraMap.put(AlbumViewData.SUPPORT_COVER_CROP_RECT, o);
            }
            extraMap.put("fileSize", Long.valueOf(qlc.x()));
            extraMap.put("dateModifiedInSec", Long.valueOf(qlc.p()));
            extraMap.put("dateTakenInMs", Long.valueOf(qlc.q()));
        }
    }

    public final x62 P(int i2) {
        x62 x62;
        if (i2 < 0) {
            mq.b("buildBlockDataIfNeed: blockIndex < 0 : ", i2, this.B, 3);
            return null;
        }
        ybm t = t();
        if (i2 < 0) {
            t.getClass();
            x62 = null;
        } else {
            x62[] x62Arr = t.c;
            x62 = x62Arr[i2 % x62Arr.length];
        }
        if (x62 == null) {
            return null;
        }
        IntRange j2 = t().j(i2);
        t().a();
        int n = t().n();
        synchronized (x62) {
            int first = j2.getFirst();
            int k = w65.k(j2);
            if (!(i2 == -1 || i2 == x62.b)) {
                x62.c();
                x62.b = i2;
                x62.a().d = i2;
            }
            x62.d = first;
            x62.c = k;
            x62.a().c = k;
            x62.l = n;
        }
        return x62;
    }

    public final boolean Q(int i2) {
        x62 x62;
        if (i2 < 0) {
            return false;
        }
        ybm t = t();
        if (i2 < 0) {
            t.getClass();
            x62 = null;
        } else {
            x62[] x62Arr = t.c;
            x62 = x62Arr[i2 % x62Arr.length];
        }
        if (x62 == null) {
            return false;
        }
        synchronized (x62) {
            if (x62.b != i2) {
                return false;
            }
            x62.c();
            x62.e = null;
            return true;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void R(IntRange intRange, IntRange intRange2) {
        boolean z;
        Intrinsics.checkNotNullParameter(intRange, "newRange");
        Intrinsics.checkNotNullParameter(intRange2, "oldRange");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first <= last) {
            while (true) {
                int first2 = intRange.getFirst();
                if (first > intRange.getLast() || first2 > first) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && Q(first)) {
                    intRef.element++;
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        int first3 = intRange.getFirst();
        int last2 = intRange.getLast();
        if (first3 <= last2) {
            while (true) {
                P(first3);
                intRef2.element++;
                if (first3 == last2) {
                    break;
                }
                first3++;
            }
        }
        kg8.c(this.B, 5, new d(this, intRef, intRef2, intRange2, intRange));
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.c
    public final a.d a(String str, CropRatio cropRatio) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        return null;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.c
    public final a.d b(int i2, CropRatio cropRatio) {
        x62 x62;
        Bitmap bitmap;
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(cropRatio, "cropRatio");
        vam u = u(i2);
        if (u == null || (x62 = u.g) == null || (bitmap = x62.a().j) == null) {
            return null;
        }
        int i4 = t().i(i2, x62.b);
        if (i4 < 0 || i4 >= x62.b().length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i3 = x62.b()[i4];
        } else {
            i3 = -1;
        }
        if (i3 < 0) {
            return null;
        }
        int width = bitmap.getWidth();
        int i5 = this.f13679a.c;
        int i6 = width / i5;
        int i7 = (i3 % i5) * i6;
        int i8 = (i3 / i5) * i6;
        return new a.d(bitmap, new Rect(i7, i8, i7 + i6, i6 + i8));
    }

    @Override // com.oplus.aiunit.vision.r4a
    public final Bitmap c(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "bitmapConfig");
        boolean z = rfm.f9454a;
        if (!rfm.d) {
            return null;
        }
        x8j x8j = this.f13679a;
        return w42.f(x8j.f * x8j.c, x8j.g * x8j.d, config);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.r4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(com.oplus.gallery.foundation.cache.diskcache.Block r8, android.graphics.Bitmap r9) {
        /*
            r7 = this;
            boolean r0 = com.oplus.aiunit.vision.rfm.f9454a
            boolean r0 = com.oplus.aiunit.vision.rfm.d
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            if (r8 != 0) goto L_0x000a
            return
        L_0x000a:
            com.oplus.aiunit.vision.ybm r0 = r7.t()
            int r1 = r8.getDateKey()
            java.util.List<com.oplus.aiunit.vision.gam> r2 = r0.b
            java.util.concurrent.locks.ReentrantReadWriteLock r3 = r0.h
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r3 = r3.readLock()
            r3.lock()
            int r4 = r2.size()     // Catch: all -> 0x0083
            int r5 = r0.l     // Catch: all -> 0x0083
            r6 = 0
            if (r5 < 0) goto L_0x002a
            if (r5 >= r4) goto L_0x002a
            r4 = 1
            goto L_0x002b
        L_0x002a:
            r4 = r6
        L_0x002b:
            if (r4 == 0) goto L_0x003f
            java.lang.Object r4 = r2.get(r5)     // Catch: all -> 0x0083
            com.oplus.aiunit.vision.gam r4 = (com.oplus.aiunit.vision.gam) r4     // Catch: all -> 0x0083
            java.lang.String r5 = r4.f4497a     // Catch: all -> 0x0083
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: all -> 0x0083
            if (r5 != r1) goto L_0x003f
            r3.unlock()
            goto L_0x0065
        L_0x003f:
            java.util.Iterator r2 = r2.iterator()     // Catch: all -> 0x0083
        L_0x0043:
            boolean r4 = r2.hasNext()     // Catch: all -> 0x0083
            if (r4 == 0) goto L_0x005f
            java.lang.Object r4 = r2.next()     // Catch: all -> 0x0083
            com.oplus.aiunit.vision.gam r4 = (com.oplus.aiunit.vision.gam) r4     // Catch: all -> 0x0083
            java.lang.String r5 = r4.f4497a     // Catch: all -> 0x0083
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: all -> 0x0083
            if (r5 != r1) goto L_0x0043
            int r1 = r4.b     // Catch: all -> 0x0083
            r0.l = r1     // Catch: all -> 0x0083
            r3.unlock()
            goto L_0x0065
        L_0x005f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0083
            r3.unlock()
            r4 = 0
        L_0x0065:
            if (r4 == 0) goto L_0x0082
            kotlin.ranges.IntRange r0 = r4.f
            int r0 = r0.getFirst()
            int r8 = r8.getIndexInNode()
            int r8 = r8 + r0
            if (r8 >= 0) goto L_0x0075
            goto L_0x007d
        L_0x0075:
            com.oplus.aiunit.vision.afi r7 = r7.v
            kotlin.ranges.IntRange r7 = r7.e
            boolean r6 = r7.contains(r8)
        L_0x007d:
            if (r6 != 0) goto L_0x0082
            com.oplus.aiunit.vision.w42.g(r9)
        L_0x0082:
            return
        L_0x0083:
            r7 = move-exception
            r3.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g72.d(com.oplus.gallery.foundation.cache.diskcache.Block, android.graphics.Bitmap):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final a.e f(int i2, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        return new b(this, i2, qlc);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void k(PrintWriter printWriter) {
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        printWriter.println("-------------- Dump LayoutType." + this.f13679a + " start --------------");
        printWriter.println("-------------- Dump blockData info --------------");
        int length = t().c.length;
        for (int i2 = 0; i2 < length; i2++) {
            StringBuilder a2 = be8.a("idx:", i2, ", ");
            a2.append(t().c[i2]);
            printWriter.println(a2.toString());
        }
        Lazy<j62> lazy = j62.c;
        j62 a3 = j62.c.a();
        j62.a aVar = this.D;
        a3.getClass();
        Intrinsics.checkNotNullParameter(aVar, "type");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        l62 a4 = a3.a(aVar);
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new n62(printWriter, a4, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final int r() {
        return ((Number) this.C.getValue()).intValue();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final String s() {
        return this.B;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void x(boolean z) {
        super.x(z);
        if (z) {
            Ref.IntRef intRef = new Ref.IntRef();
            afi afi = this.v;
            IntRange intRange = afi.d;
            IntRange intRange2 = afi.e;
            h72 h72 = new h72(this, intRef);
            Intrinsics.checkNotNullParameter(intRange, "visibleRange");
            Intrinsics.checkNotNullParameter(intRange2, "activeRange");
            Intrinsics.checkNotNullParameter(h72, TrackHelper.KEY_ACTION_NAME);
            if (!intRange2.isEmpty()) {
                int first = intRange.getFirst() - 1;
                int last = intRange.getLast();
                loop0: while (true) {
                    last++;
                    do {
                        if (first < intRange2.getFirst() && last > intRange2.getLast()) {
                            break loop0;
                        } else if (first >= intRange2.getFirst()) {
                            h72.invoke((h72) Integer.valueOf(first));
                            first--;
                        }
                    } while (last > intRange2.getLast());
                    h72.invoke((h72) Integer.valueOf(last));
                }
            }
            kg8.b(this.B, 3, "freeInvisibleBlockData. rangeInfo:" + afi + ", freeCount:" + intRef.element);
        }
        Lazy<j62> lazy = j62.c;
        j62 a2 = j62.c.a();
        j62.a aVar = this.D;
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new p62(a2.a(aVar), null), 3, null);
        Intrinsics.checkNotNullParameter(aVar, "cacheType");
        a2.a(aVar).p(false);
    }

    /* compiled from: BlockSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nBlockSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockSlidingWindow.kt\ncom/oplus/gallery/timelinepage/slidingwindow/BlockSlidingWindow$BlockThumbnailTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,759:1\n1#2:760\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b extends a.e {
        public final long r;
        public BlockCache s;
        public final /* synthetic */ g72 t;

        /* compiled from: BlockSlidingWindow.kt */
        /* loaded from: classes10.dex */
        public final class a extends a.e.C0686a {
            public final /* synthetic */ b c;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, k5a k5a) {
                super(bVar, k5a);
                Intrinsics.checkNotNullParameter(k5a, "cancelable");
                this.c = bVar;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:47:0x0160, code lost:
                if (r12 == r4.size()) goto L_0x01ca;
             */
            @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.e.C0686a
            /* renamed from: a */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final android.graphics.Bitmap e(com.oplus.aiunit.vision.fcb r31) {
                /*
                // Method dump skipped, instructions count: 582
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g72.b.a.e(com.oplus.aiunit.vision.fcb):android.graphics.Bitmap");
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(com.oplus.aiunit.vision.g72 r14, int r15, com.oplus.aiunit.vision.qlc r16) {
            /*
                r13 = this;
                r6 = r13
                r1 = r14
                java.lang.String r0 = "item"
                r7 = r16
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r6.t = r1
                com.oplus.aiunit.vision.x8j r0 = r1.f13679a
                int r4 = r0.f
                int r5 = r0.g
                r0 = r13
                r2 = r15
                r3 = r16
                r0.<init>(r1, r2, r3, r4, r5)
                int r11 = r16.z()
                long r0 = r16.p()
                long r9 = r16.x()
                java.lang.String r12 = r16.o()
                r7 = r0
                long r0 = com.oplus.aiunit.vision.l62.c.a(r7, r9, r11, r12)
                r6.r = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g72.b.<init>(com.oplus.aiunit.vision.g72, int, com.oplus.aiunit.vision.qlc):void");
        }

        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.e, com.oplus.gallery.basebiz.task.IThumbTask
        public final IThumbTask.TaskType b() {
            boolean z = true;
            if (this.e.D() == 1) {
                return IThumbTask.TaskType.CLOUD;
            }
            if (this.o) {
                return IThumbTask.TaskType.LOCAL_RETRY;
            }
            ybm t = this.t.t();
            int i = this.d;
            if (t.j(t.b(i)).getFirst() != i) {
                z = false;
            }
            if (z) {
                return IThumbTask.TaskType.BLOCK;
            }
            return IThumbTask.TaskType.LOCAL;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x001e  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0020  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x004d  */
        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.e, com.oplus.aiunit.vision.r42
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void i(android.graphics.Bitmap r5) {
            /*
                r4 = this;
                int r5 = com.oplus.aiunit.vision.g72.H
                com.oplus.aiunit.vision.g72 r5 = r4.t
                boolean r0 = r5.x
                r1 = 3
                r2 = 0
                r3 = 1
                if (r0 != 0) goto L_0x0017
                int r0 = r4.f9270a
                if (r0 != r1) goto L_0x0011
                r0 = r3
                goto L_0x0012
            L_0x0011:
                r0 = r2
            L_0x0012:
                if (r0 == 0) goto L_0x0015
                goto L_0x0017
            L_0x0015:
                r0 = r2
                goto L_0x0018
            L_0x0017:
                r0 = r3
            L_0x0018:
                r5.x = r0
                int r0 = r4.f9270a
                if (r0 != r1) goto L_0x0020
                r0 = r3
                goto L_0x0021
            L_0x0020:
                r0 = r2
            L_0x0021:
                if (r0 == 0) goto L_0x003c
                int r0 = r4.d
                boolean r0 = r5.v(r0)
                if (r0 == 0) goto L_0x003c
                android.os.Handler r0 = r5.n()
                if (r0 == 0) goto L_0x0050
                com.oplus.aiunit.vision.rim r5 = r5.G
                r0.removeCallbacks(r5)
                r1 = 50
                r0.postDelayed(r5, r1)
                goto L_0x0050
            L_0x003c:
                android.os.Handler r0 = r5.n()
                if (r0 == 0) goto L_0x004b
                com.oplus.aiunit.vision.im7 r1 = r5.y
                boolean r0 = r0.hasCallbacks(r1)
                if (r0 != r3) goto L_0x004b
                r2 = r3
            L_0x004b:
                if (r2 == 0) goto L_0x0050
                r5.I()
            L_0x0050:
                r4.q()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g72.b.i(android.graphics.Bitmap):void");
        }

        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.e
        public final a.e.C0686a o() {
            return new a(this, this);
        }

        public final void q() {
            boolean z;
            Handler n;
            BlockCache blockCache = this.s;
            if (blockCache != null) {
                a aVar = this.t.F;
                int i = this.d;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(blockCache, "blockCache");
                Object obj = aVar.d;
                g72 g72 = g72.this;
                synchronized (obj) {
                    aVar.b.put(Integer.valueOf(g72.t().b(i)), blockCache);
                    aVar.f4443a.add(Integer.valueOf(i));
                }
                Handler n2 = g72.this.n();
                if (n2 == null || n2.hasCallbacks(aVar)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && (n = g72.this.n()) != null) {
                    n.post(aVar);
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a.e, com.oplus.aiunit.vision.r42
        public final void k(Bitmap bitmap) {
        }
    }
}
