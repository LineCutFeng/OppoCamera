package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: CachedResizableSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nCachedResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,582:1\n766#2:583\n857#2,2:584\n1549#2:586\n1620#2,3:587\n1045#2:590\n1045#2:591\n1549#2:592\n1620#2,3:593\n766#2:596\n857#2,2:597\n1045#2:599\n1045#2:600\n1549#2:601\n1620#2,3:602\n766#2:605\n857#2,2:606\n1045#2:608\n1045#2:609\n*S KotlinDebug\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n156#1:583\n156#1:584,2\n160#1:586\n160#1:587,3\n176#1:590\n182#1:591\n285#1:592\n285#1:593,3\n290#1:596\n290#1:597,2\n297#1:599\n303#1:600\n411#1:601\n411#1:602,3\n415#1:605\n415#1:606,2\n422#1:608\n428#1:609\n*E\n"})
/* loaded from: classes10.dex */
public final class tv2<Slot> extends yvi implements Map<Integer, Slot>, KMappedMarker {
    public final b<Slot> h;
    public final /* synthetic */ Map<Integer, Slot> i;
    public final Map<Integer, Slot> j;
    public final TreeMap k = new TreeMap();
    public final a l = new a();

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public final class a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public interface b<Slot> {
        void a(int i, Slot slot);

        void b(int i, Slot slot);

        Slot c(int i);

        void d(int i, Slot slot);
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n297#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10536a;

        public c(int i) {
            this.f10536a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10536a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(i - intValue)), Integer.valueOf(Math.abs(i - ((Number) t2).intValue())));
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n303#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10537a;

        public d(int i) {
            this.f10537a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10537a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - i)), Integer.valueOf(Math.abs(((Number) t2).intValue() - i)));
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ int $count;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $newLimit;
        final /* synthetic */ Set<Integer> $newSlotsFromRemainedSlots;
        final /* synthetic */ IntRange $newWindowRange;
        final /* synthetic */ int $oldFocus;
        final /* synthetic */ int $oldLimit;
        final /* synthetic */ IntRange $oldWindowRange;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, int i3, int i4, int i5, int i6, IntRange intRange, IntRange intRange2, Set<Integer> set, List<Integer> list, List<Integer> list2, List<Integer> list3) {
            super(0);
            this.$start = i;
            this.$count = i2;
            this.$oldFocus = i3;
            this.$newFocus = i4;
            this.$oldLimit = i5;
            this.$newLimit = i6;
            this.$oldWindowRange = intRange;
            this.$newWindowRange = intRange2;
            this.$newSlotsFromRemainedSlots = set;
            this.$movingSlotsInRemainedSlots = list;
            this.$expiredSlots = list2;
            this.$appendingSlots = list3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return StringsKt.trimIndent("[offsetSlotsForInserted]\n            start=" + this.$start + ",\n            count=" + this.$count + ",\n            oldFocus: " + this.$oldFocus + " --> newFocus: " + this.$newFocus + ",\n            oldLimit: " + this.$oldLimit + " --> newLimit: " + this.$newLimit + ",\n            oldWindowRange: " + this.$oldWindowRange + " --> newWindowRange: " + this.$newWindowRange + ",\n            newSlotsInRemainedSlots: " + this.$newSlotsFromRemainedSlots + ",\n            movingSlotsInRemainedSlots: " + this.$movingSlotsInRemainedSlots + ",\n            expiredSlots: " + this.$expiredSlots + ",\n            appendingSlots: " + this.$appendingSlots + ",\n        ");
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nCachedResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForInserted$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,582:1\n1855#2,2:583\n1855#2,2:585\n1855#2,2:587\n*S KotlinDebug\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForInserted$2\n*L\n323#1:583,2\n331#1:585,2\n334#1:587,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ int $count;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $newLimit;
        final /* synthetic */ tv2<Slot> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<Integer> list, tv2<Slot> tv2, int i, int i2, List<Integer> list2, List<Integer> list3, int i3) {
            super(0);
            this.$movingSlotsInRemainedSlots = list;
            this.this$0 = tv2;
            this.$newFocus = i;
            this.$newLimit = i2;
            this.$expiredSlots = list2;
            this.$appendingSlots = list3;
            this.$count = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            tv2<Slot> tv2 = this.this$0;
            int i = this.$count;
            for (Number number : this.$movingSlotsInRemainedSlots) {
                int intValue = number.intValue();
                tv2.l(tv2, intValue, intValue + i);
            }
            tv2<Slot> tv22 = this.this$0;
            tv22.b = this.$newFocus;
            tv22.f12735a = this.$newLimit;
            for (Number number2 : this.$expiredSlots) {
                tv22.f(number2.intValue());
            }
            tv2<Slot> tv23 = this.this$0;
            for (Number number3 : this.$appendingSlots) {
                tv23.e(number3.intValue());
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n176#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10538a;

        public g(int i) {
            this.f10538a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10538a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(i - intValue)), Integer.valueOf(Math.abs(i - ((Number) t2).intValue())));
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n182#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class h<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10539a;

        public h(int i) {
            this.f10539a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10539a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - i)), Integer.valueOf(Math.abs(((Number) t2).intValue() - i)));
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $from;
        final /* synthetic */ int $to;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2) {
            super(0);
            this.$from = i;
            this.$to = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[offsetSlotsForMoved] from(");
            sb.append(this.$from);
            sb.append(") equals to(");
            return cic.a(sb, this.$to, "), ignored");
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ int $from;
        final /* synthetic */ boolean $isSlideToStart;
        final /* synthetic */ IntProgression $movingRange;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ Set<Integer> $newSlotsFromRemainedSlots;
        final /* synthetic */ IntRange $newWindowRange;
        final /* synthetic */ int $oldFocus;
        final /* synthetic */ IntRange $oldWindowRange;
        final /* synthetic */ int $slideOffset;
        final /* synthetic */ int $to;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, int i2, int i3, int i4, IntRange intRange, IntRange intRange2, boolean z, int i5, IntProgression intProgression, Set<Integer> set, List<Integer> list, List<Integer> list2, List<Integer> list3) {
            super(0);
            this.$from = i;
            this.$to = i2;
            this.$oldFocus = i3;
            this.$newFocus = i4;
            this.$oldWindowRange = intRange;
            this.$newWindowRange = intRange2;
            this.$isSlideToStart = z;
            this.$slideOffset = i5;
            this.$movingRange = intProgression;
            this.$newSlotsFromRemainedSlots = set;
            this.$movingSlotsInRemainedSlots = list;
            this.$expiredSlots = list2;
            this.$appendingSlots = list3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return StringsKt.trimIndent("[offsetSlotsForMoved]\n            from=" + this.$from + ",\n            to=" + this.$to + ",\n            oldFocus: " + this.$oldFocus + " --> newFocus: " + this.$newFocus + ",\n            oldWindowRange: " + this.$oldWindowRange + " --> newWindowRange: " + this.$newWindowRange + ",\n            isSlideToStart: " + this.$isSlideToStart + ",\n            slideOffset: " + this.$slideOffset + ",\n            movingRange: " + this.$movingRange + ",\n            newSlotsInRemainedSlots: " + this.$newSlotsFromRemainedSlots + ",\n            movingSlotsInRemainedSlots: " + this.$movingSlotsInRemainedSlots + ",\n            expiredSlots: " + this.$expiredSlots + ",\n            appendingSlots: " + this.$appendingSlots + ",\n        ");
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nCachedResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForMoved$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,582:1\n1855#2,2:583\n1855#2,2:585\n1855#2,2:587\n*S KotlinDebug\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForMoved$3\n*L\n207#1:583,2\n219#1:585,2\n222#1:587,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ int $from;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $slideOffset;
        final /* synthetic */ int $to;
        final /* synthetic */ tv2<Slot> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(tv2<Slot> tv2, int i, List<Integer> list, int i2, int i3, List<Integer> list2, List<Integer> list3, int i4) {
            super(0);
            this.this$0 = tv2;
            this.$from = i;
            this.$movingSlotsInRemainedSlots = list;
            this.$to = i2;
            this.$newFocus = i3;
            this.$expiredSlots = list2;
            this.$appendingSlots = list3;
            this.$slideOffset = i4;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: java.util.Map<java.lang.Integer, Slot> */
        /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: com.oplus.aiunit.vision.tv2$b<Slot> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            tv2<Slot> tv2 = this.this$0;
            int i = this.$from;
            TreeMap treeMap = tv2.k;
            Object remove = treeMap.remove(Integer.valueOf(i));
            if (remove != null) {
                StringBuilder a2 = bl2.a("[doDetachSlot] detaching ", i, ", but ", i, " remains content ");
                a2.append(remove);
                n85.c("CachedResizableSlidingWindow", a2.toString(), null);
            }
            Slot remove2 = tv2.j.remove(Integer.valueOf(i));
            if (remove2 != null) {
                treeMap.put(Integer.valueOf(i), remove2);
                tv2.h.d(i, remove2);
            }
            tv2<Slot> tv22 = this.this$0;
            int i2 = this.$slideOffset;
            for (Number number : this.$movingSlotsInRemainedSlots) {
                int intValue = number.intValue();
                tv2.l(tv22, intValue, intValue + i2);
            }
            tv2<Slot> tv23 = this.this$0;
            int i3 = this.$from;
            int i4 = this.$to;
            Integer valueOf = Integer.valueOf(i4);
            Map<Integer, Slot> map = tv23.j;
            Object remove3 = map.remove(valueOf);
            if (remove3 != null) {
                StringBuilder a3 = bl2.a("[doAttachSlot] attaching ", i3, ", but ", i3, " remains content ");
                a3.append(remove3);
                n85.c("CachedResizableSlidingWindow", a3.toString(), null);
            }
            Object remove4 = tv23.k.remove(Integer.valueOf(i3));
            if (remove4 != null) {
                map.put(Integer.valueOf(i4), remove4);
                tv23.h.b(i4, remove4);
            }
            tv2<Slot> tv24 = this.this$0;
            tv24.b = this.$newFocus;
            for (Number number2 : this.$expiredSlots) {
                tv24.f(number2.intValue());
            }
            tv2<Slot> tv25 = this.this$0;
            for (Number number3 : this.$appendingSlots) {
                tv25.e(number3.intValue());
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n422#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class l<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10540a;

        public l(int i) {
            this.f10540a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10540a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(i - intValue)), Integer.valueOf(Math.abs(i - ((Number) t2).intValue())));
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow\n*L\n1#1,328:1\n428#2:329\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class m<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f10541a;

        public m(int i) {
            this.f10541a = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int intValue = ((Number) t).intValue();
            int i = this.f10541a;
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(intValue - i)), Integer.valueOf(Math.abs(((Number) t2).intValue() - i)));
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ int $count;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $newLimit;
        final /* synthetic */ Set<Integer> $newSlotsFromRemainedSlots;
        final /* synthetic */ IntRange $newWindowRange;
        final /* synthetic */ int $oldFocus;
        final /* synthetic */ int $oldLimit;
        final /* synthetic */ IntRange $oldWindowRange;
        final /* synthetic */ List<Integer> $remainedSlotsInOldWindow;
        final /* synthetic */ IntRange $removingSlotsInOldWindow;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, int i2, int i3, int i4, int i5, int i6, IntRange intRange, IntRange intRange2, IntRange intRange3, List<Integer> list, Set<Integer> set, List<Integer> list2, List<Integer> list3, List<Integer> list4) {
            super(0);
            this.$start = i;
            this.$count = i2;
            this.$oldFocus = i3;
            this.$newFocus = i4;
            this.$oldLimit = i5;
            this.$newLimit = i6;
            this.$oldWindowRange = intRange;
            this.$newWindowRange = intRange2;
            this.$removingSlotsInOldWindow = intRange3;
            this.$remainedSlotsInOldWindow = list;
            this.$newSlotsFromRemainedSlots = set;
            this.$movingSlotsInRemainedSlots = list2;
            this.$expiredSlots = list3;
            this.$appendingSlots = list4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return StringsKt.trimIndent("[offsetSlotsForRemoved]\n            start=" + this.$start + ",\n            count=" + this.$count + ",\n            oldFocus: " + this.$oldFocus + " --> newFocus: " + this.$newFocus + ",\n            oldLimit: " + this.$oldLimit + " --> newLimit: " + this.$newLimit + ",\n            oldWindowRange: " + this.$oldWindowRange + " --> newWindowRange: " + this.$newWindowRange + ",\n            removingSlotsInOldWindow: " + this.$removingSlotsInOldWindow + ",\n            remainedSlotsInOldWindow: " + this.$remainedSlotsInOldWindow + ",\n            newSlotsFromRemainedSlots: " + this.$newSlotsFromRemainedSlots + ",\n            movingSlotsInRemainedSlots: " + this.$movingSlotsInRemainedSlots + ",\n            expiredElements: " + this.$expiredSlots + ",\n            appendingElements: " + this.$appendingSlots + ",\n        ");
        }
    }

    /* compiled from: CachedResizableSlidingWindow.kt */
    @SourceDebugExtension({"SMAP\nCachedResizableSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForRemoved$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,582:1\n1855#2,2:583\n1855#2,2:585\n1855#2,2:587\n1855#2,2:589\n*S KotlinDebug\n*F\n+ 1 CachedResizableSlidingWindow.kt\ncom/oplus/gallery/photopager/tools/slidingwindow/CachedResizableSlidingWindow$offsetSlotsForRemoved$2\n*L\n449#1:583,2\n452#1:585,2\n460#1:587,2\n463#1:589,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<Integer> $appendingSlots;
        final /* synthetic */ int $count;
        final /* synthetic */ List<Integer> $expiredSlots;
        final /* synthetic */ List<Integer> $movingSlotsInRemainedSlots;
        final /* synthetic */ int $newFocus;
        final /* synthetic */ int $newLimit;
        final /* synthetic */ IntRange $removingSlotsInOldWindow;
        final /* synthetic */ tv2<Slot> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(IntRange intRange, tv2<Slot> tv2, List<Integer> list, int i, int i2, List<Integer> list2, List<Integer> list3, int i3) {
            super(0);
            this.$removingSlotsInOldWindow = intRange;
            this.this$0 = tv2;
            this.$movingSlotsInRemainedSlots = list;
            this.$newFocus = i;
            this.$newLimit = i2;
            this.$expiredSlots = list2;
            this.$appendingSlots = list3;
            this.$count = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IntRange intRange = this.$removingSlotsInOldWindow;
            tv2<Slot> tv2 = this.this$0;
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                tv2.f(((IntIterator) it).nextInt());
            }
            tv2<Slot> tv22 = this.this$0;
            int i = this.$count;
            for (Number number : this.$movingSlotsInRemainedSlots) {
                int intValue = number.intValue();
                tv2.l(tv22, intValue, intValue - i);
            }
            tv2<Slot> tv23 = this.this$0;
            tv23.b = this.$newFocus;
            tv23.f12735a = this.$newLimit;
            for (Number number2 : this.$expiredSlots) {
                tv23.f(number2.intValue());
            }
            tv2<Slot> tv24 = this.this$0;
            for (Number number3 : this.$appendingSlots) {
                tv24.e(number3.intValue());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tv2(int i2, b bVar) {
        super(i2);
        TreeMap treeMap = new TreeMap();
        Intrinsics.checkNotNullParameter(bVar, "slotCallback");
        Intrinsics.checkNotNullParameter(treeMap, "cacheContainer");
        this.h = bVar;
        this.i = treeMap;
        this.j = treeMap;
    }

    public static final void l(tv2 tv2, int i2, int i3) {
        Integer valueOf = Integer.valueOf(i3);
        Map<Integer, Slot> map = tv2.j;
        Slot remove = map.remove(valueOf);
        if (remove != null) {
            StringBuilder a2 = bl2.a("[doMoveSlot] moving ", i2, " -> ", i3, ", but ");
            a2.append(i3);
            a2.append(" remains content ");
            a2.append(remove);
            n85.c("CachedResizableSlidingWindow", a2.toString(), null);
        }
        Slot remove2 = map.remove(Integer.valueOf(i2));
        if (remove2 != null) {
            b<Slot> bVar = tv2.h;
            bVar.d(i2, remove2);
            map.put(Integer.valueOf(i3), remove2);
            bVar.b(i3, remove2);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.BiFunction] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object compute(Integer num, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.Function] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfAbsent(Integer num, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.BiFunction] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfPresent(Integer num, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return this.i.containsKey(Integer.valueOf(((Number) obj).intValue()));
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.i.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<Integer, Slot>> entrySet() {
        return this.i.entrySet();
    }

    @Override // java.util.Map
    public final Slot get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        return this.i.get(Integer.valueOf(((Number) obj).intValue()));
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.i.isEmpty();
    }

    @Override // java.util.Map
    public final Set<Integer> keySet() {
        return this.i.keySet();
    }

    public final void m(int i2, int i3) {
        int i4;
        boolean z;
        if (i3 <= 0) {
            n85.f("CachedResizableSlidingWindow", "[offsetSlotsForInserted] count(" + i3 + ") must be positive, check code!!!", null);
            return;
        }
        int i5 = this.b;
        int i6 = this.f12735a;
        int i7 = i6 + i3;
        if (i2 <= i5) {
            i4 = i5 + i3;
        } else {
            i4 = i5;
        }
        IntRange i8 = i();
        IntRange k2 = yvi.k(i4, i7, this.c);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(i8, 10));
        Iterator<Integer> it = i8.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (nextInt >= i2) {
                nextInt += i3;
            }
            arrayList.add(Integer.valueOf(nextInt));
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : i8) {
            if (num.intValue() >= i2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(num);
            }
        }
        List asReversed = CollectionsKt.asReversed(arrayList2);
        List sortedWith = CollectionsKt.sortedWith(SetsKt.minus(set, (Iterable) k2), new c(i4));
        List sortedWith2 = CollectionsKt.sortedWith(CollectionsKt.minus((Iterable) k2, (Iterable) set), new d(i4));
        n85.b("CachedResizableSlidingWindow", new e(i2, i3, i5, i4, i6, i7, i8, k2, set, asReversed, sortedWith, sortedWith2));
        g("notifyForInserted", new f(asReversed, this, i4, i7, sortedWith, sortedWith2, i3));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.util.function.BiFunction] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object merge(Integer num, Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void o(int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        IntProgression intProgression;
        boolean z4;
        if (i2 == i3) {
            n85.b("CachedResizableSlidingWindow", new i(i2, i3));
            return;
        }
        int i6 = this.b;
        if (i2 == i6) {
            z = true;
        } else {
            z = false;
        }
        if (MathKt.getSign(i2 - i6) == MathKt.getSign(i3 - this.b)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i2 < i3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i4 = -1;
        } else {
            i4 = 1;
        }
        if (z) {
            i5 = i3;
        } else if (z2) {
            i5 = this.b;
        } else {
            i5 = this.b + i4;
        }
        IntRange i7 = i();
        IntRange k2 = yvi.k(i5, this.f12735a, this.c);
        if (z3) {
            intProgression = new IntRange(i2 + 1, i3);
        } else {
            intProgression = RangesKt.downTo(i2 - 1, i3);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : intProgression) {
            int intValue = num.intValue();
            int first = i7.getFirst();
            if (intValue > i7.getLast() || first > intValue) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(i7, 10));
        Iterator<Integer> it = i7.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (nextInt == i2) {
                nextInt = i3;
            } else if (CollectionsKt.contains(intProgression, Integer.valueOf(nextInt))) {
                nextInt += i4;
            }
            arrayList2.add(Integer.valueOf(nextInt));
        }
        Set set = CollectionsKt.toSet(arrayList2);
        List sortedWith = CollectionsKt.sortedWith(SetsKt.minus(set, (Iterable) k2), new g(i5));
        List sortedWith2 = CollectionsKt.sortedWith(CollectionsKt.minus((Iterable) k2, (Iterable) set), new h(i5));
        n85.b("CachedResizableSlidingWindow", new j(i2, i3, i6, i5, i7, k2, z3, i4, intProgression, set, arrayList, sortedWith, sortedWith2));
        g("notifyForMoved", new k(this, i2, arrayList, i3, i5, sortedWith, sortedWith2, i4));
    }

    public final void p(int i2, int i3) {
        boolean z;
        int i4;
        boolean z2;
        if (i3 <= 0) {
            n85.f("CachedResizableSlidingWindow", "[offsetSlotsForRemoved] count(" + i3 + ") must be positive, check code!!!", null);
            return;
        }
        int i5 = this.b;
        int i6 = this.f12735a;
        IntRange until = RangesKt.until(i2, i2 + i3);
        int i7 = this.f12735a - i3;
        int first = until.getFirst();
        int last = until.getLast();
        int i8 = this.b;
        if (first > i8 || i8 > last) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i4 = RangesKt.coerceAtMost(i2, i7);
        } else {
            if (i2 <= i8) {
                i8 -= i3;
            }
            i4 = i8;
        }
        IntRange i9 = i();
        IntRange k2 = yvi.k(i4, i7, this.c);
        List<Integer> b2 = g3b.b(i9, until);
        List<Integer> list = b2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Number number : list) {
            int intValue = number.intValue();
            if (intValue >= i2) {
                intValue -= i3;
            }
            arrayList.add(Integer.valueOf(intValue));
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() >= i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList2.add(obj);
            }
        }
        List sortedWith = CollectionsKt.sortedWith(SetsKt.minus(set, (Iterable) k2), new l(i4));
        List sortedWith2 = CollectionsKt.sortedWith(CollectionsKt.minus((Iterable) k2, (Iterable) set), new m(i4));
        n85.b("CachedResizableSlidingWindow", new n(i2, i3, i5, i4, i6, i7, i9, k2, until, b2, set, arrayList2, sortedWith, sortedWith2));
        g("notifyForRemoved", new o(until, this, arrayList2, i4, i7, sortedWith, sortedWith2, i3));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Integer num, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends Integer, ? extends Slot> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object putIfAbsent(Integer num, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Slot remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object replace(Integer num, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super Integer, ? super Slot, ? extends Slot> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.i.size();
    }

    @Override // java.util.Map
    public final Collection<Slot> values() {
        return this.i.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(Integer num, Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
