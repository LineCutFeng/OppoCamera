package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.tv2;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ResizableSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,579:1\n1045#2:580\n1045#2:581\n1045#2:582\n*S KotlinDebug\n*F\n+ 1 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow\n*L\n336#1:580\n340#1:581\n425#1:582\n*E\n"})
/* loaded from: classes10.dex */
public class yvi {
    public static final IntRange g = new IntRange(0, -1);
    public int b;
    public int c;
    public Pair<IntRange, ? extends List<Integer>> e;

    /* renamed from: a  reason: collision with root package name */
    public int f12735a = -1;
    public Pair<a, IntRange> d = b();
    public String f = "";

    /* compiled from: ResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        public static final Pools.SimplePool<a> d = new Pools.SimplePool<>(3);

        /* renamed from: a  reason: collision with root package name */
        public int f12736a;
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            this.f12736a = i;
            this.b = i2;
            this.c = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f12736a == aVar.f12736a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f12736a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WindowCacheKey(focus=");
            sb.append(this.f12736a);
            sb.append(", slidingLimit=");
            sb.append(this.b);
            sb.append(", offsetLimit=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: ResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $newSlidingLimit;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$newSlidingLimit = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeSlidingLimit] newSlidingLimit=" + this.$newSlidingLimit;
        }
    }

    /* compiled from: ResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $newFocus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$newFocus = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeWindowFocus] newFocus=" + this.$newFocus;
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow\n*L\n1#1,328:1\n336#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12737a;

        public d(int i) {
            this.f12737a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f12737a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(i - intValue)), Integer.valueOf(Math.abs(i - ((Number) t2).intValue())));
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow\n*L\n1#1,328:1\n340#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class e<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12738a;

        public e(int i) {
            this.f12738a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f12738a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - i)), Integer.valueOf(Math.abs(((Number) t2).intValue() - i)));
        }
    }

    /* compiled from: ResizableSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow$doUpdateWindow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,579:1\n1855#2,2:580\n1855#2,2:582\n*S KotlinDebug\n*F\n+ 1 ResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/ResizableSlidingWindow$doUpdateWindow$1\n*L\n349#1:580,2\n352#1:582,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<Integer> $appendingPositions;
        final /* synthetic */ List<Integer> $expiredPositions;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $newOffsetLimit;
        final /* synthetic */ int $newSlidingLimit;
        final /* synthetic */ yvi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(yvi yvi, int i, int i2, int i3, List<Integer> list, List<Integer> list2) {
            super(0);
            this.this$0 = yvi;
            this.$newFocus = i;
            this.$newSlidingLimit = i2;
            this.$newOffsetLimit = i3;
            this.$expiredPositions = list;
            this.$appendingPositions = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            yvi yvi = this.this$0;
            yvi.b = this.$newFocus;
            yvi.f12735a = this.$newSlidingLimit;
            yvi.c = this.$newOffsetLimit;
            for (Number number : this.$expiredPositions) {
                yvi.f(number.intValue());
            }
            yvi yvi2 = this.this$0;
            for (Number number2 : this.$appendingPositions) {
                yvi2.e(number2.intValue());
            }
        }
    }

    public yvi(int i) {
        this.c = i;
        IntRange i2 = i();
        this.e = new Pair<>(i2, CollectionsKt.sortedWith(i2, new zvi(this)));
    }

    @VisibleForTesting(otherwise = 4)
    public static IntRange k(int i, int i2, int i3) {
        IntRange intRange = g;
        if (i2 < 0) {
            return intRange;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(i3, 0);
        int i4 = i - coerceAtLeast;
        int i5 = i + coerceAtLeast;
        if (i4 <= i2 && i5 >= 0) {
            return new IntRange(RangesKt.coerceAtLeast(i4, 0), RangesKt.coerceAtMost(i5, i2));
        }
        return intRange;
    }

    public final Pair<a, IntRange> b() {
        int i = this.b;
        int i2 = this.f12735a;
        int i3 = this.c;
        IntRange k = k(i, i2, i3);
        a acquire = a.d.acquire();
        if (acquire != null) {
            acquire.f12736a = i;
            acquire.b = i2;
            acquire.c = i3;
        } else {
            acquire = null;
        }
        if (acquire == null) {
            acquire = new a(i, i2, i3);
        }
        return new Pair<>(acquire, k);
    }

    public final void c(int i) {
        n85.b("ResizableSlidingWindow", new b(i));
        h(this.b, i, this.c);
    }

    public final void d(int i) {
        n85.b("ResizableSlidingWindow", new c(i));
        h(i, this.f12735a, this.c);
    }

    public final void e(int i) {
        tv2.a aVar = ((tv2) this).l;
        if (aVar != null) {
            tv2<Slot> tv2 = tv2.this;
            Object c2 = tv2.h.c(i);
            tv2.j.put(Integer.valueOf(i), c2);
            tv2.h.b(i, c2);
        }
    }

    public final void f(int i) {
        tv2.a aVar = ((tv2) this).l;
        if (aVar != null) {
            tv2<Slot> tv2 = tv2.this;
            Object remove = tv2.j.remove(Integer.valueOf(i));
            if (remove != null) {
                tv2.b<Slot> bVar = tv2.h;
                bVar.d(i, remove);
                bVar.a(i, remove);
            }
        }
    }

    public final void g(String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "operation");
        Intrinsics.checkNotNullParameter(function0, "block");
        if (Intrinsics.areEqual(this.f, "")) {
            this.f = str;
            function0.invoke();
            this.f = "";
            return;
        }
        String a2 = vdo.a(zm7.b(str, " is requested, but "), this.f, " is executing!!! Don't call change*** in Callback");
        n85.c("ResizableSlidingWindow", "[doUpdateOrThrow] " + a2, null);
        throw new ConcurrentModificationException(a2);
    }

    public final void h(int i, int i2, int i3) {
        IntRange i4 = i();
        IntRange k = k(i, i2, i3);
        g("doUpdateWindow", new f(this, i, i2, i3, CollectionsKt.sortedWith(g3b.b(i4, k), new d(i)), CollectionsKt.sortedWith(g3b.b(k, i4), new e(i))));
    }

    public final IntRange i() {
        a first = this.d.getFirst();
        if (!(this.b == first.f12736a && this.f12735a == first.b && this.c == first.c)) {
            this.d = b();
            a.d.release(first);
        }
        return this.d.getSecond();
    }

    public final List<Integer> j() {
        if (!Intrinsics.areEqual(i(), this.e.getFirst())) {
            IntRange i = i();
            this.e = new Pair<>(i, CollectionsKt.sortedWith(i, new zvi(this)));
        }
        return (List) this.e.getSecond();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("slidingLimit=");
        sb.append(this.f12735a);
        sb.append(", focus=");
        sb.append(this.b);
        sb.append(", offsetLimit=");
        sb.append(this.c);
        sb.append(", capacity=");
        sb.append((this.c * 2) + 1);
        sb.append(", window=");
        sb.append(i());
        sb.append(", windowSize=");
        IntRange i = i();
        sb.append(RangesKt.coerceAtLeast((i.getLast() - i.getFirst()) + 1, 0));
        return sb.toString();
    }
}
