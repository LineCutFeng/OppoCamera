package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.CollectCollectors;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.MultimapBuilder;
import com.oplus.aiunit.vision.bj4;
import com.oplus.aiunit.vision.cj4;
import com.oplus.aiunit.vision.dj4;
import com.oplus.aiunit.vision.efc;
import com.oplus.aiunit.vision.ej4;
import com.oplus.aiunit.vision.ffc;
import com.oplus.aiunit.vision.gj4;
import com.oplus.aiunit.vision.hj4;
import com.oplus.aiunit.vision.idc;
import com.oplus.aiunit.vision.ij4;
import com.oplus.aiunit.vision.jj4;
import com.oplus.aiunit.vision.kj4;
import com.oplus.aiunit.vision.lj4;
import com.oplus.aiunit.vision.mfc;
import com.oplus.aiunit.vision.mj4;
import com.oplus.aiunit.vision.nj4;
import com.oplus.aiunit.vision.oj4;
import com.oplus.aiunit.vision.pj4;
import com.oplus.aiunit.vision.ri4;
import com.oplus.aiunit.vision.rj4;
import com.oplus.aiunit.vision.scc;
import com.oplus.aiunit.vision.si4;
import com.oplus.aiunit.vision.ti4;
import com.oplus.aiunit.vision.ui4;
import com.oplus.aiunit.vision.vi4;
import com.oplus.aiunit.vision.wcc;
import com.oplus.aiunit.vision.wdc;
import com.oplus.aiunit.vision.wi4;
import com.oplus.aiunit.vision.xi4;
import com.oplus.aiunit.vision.yi4;
import com.oplus.aiunit.vision.zi4;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@GwtCompatible
@ElementTypesAreNonnullByDefault
@IgnoreJRERequirement
/* loaded from: classes5.dex */
final class CollectCollectors {
    private static final Collector<Object, ?, ImmutableList<Object>> TO_IMMUTABLE_LIST = Collector.of(new vi4(), new o0(1), new p0(1), new q0(1), new Collector.Characteristics[0]);
    private static final Collector<Object, ?, ImmutableSet<Object>> TO_IMMUTABLE_SET = Collector.of(new r0(1), new s0(1), new t0(1), new u0(1), new Collector.Characteristics[0]);
    @GwtIncompatible
    private static final Collector<Range<Comparable<?>>, ?, ImmutableRangeSet<Comparable<?>>> TO_IMMUTABLE_RANGE_SET = Collector.of(new yi4(0), new zi4(), new wi4(), new xi4(), new Collector.Characteristics[0]);

    @IgnoreJRERequirement
    /* loaded from: classes5.dex */
    public static class EnumMapAccumulator<K extends Enum<K>, V> {
        private EnumMap<K, V> map = null;
        private final BinaryOperator<V> mergeFunction;

        public EnumMapAccumulator(BinaryOperator<V> binaryOperator) {
            this.mergeFunction = binaryOperator;
        }

        public EnumMapAccumulator<K, V> combine(EnumMapAccumulator<K, V> enumMapAccumulator) {
            if (this.map == null) {
                return enumMapAccumulator;
            }
            EnumMap<K, V> enumMap = enumMapAccumulator.map;
            if (enumMap == null) {
                return this;
            }
            enumMap.forEach(new h0(this));
            return this;
        }

        public void put(K k, V v) {
            EnumMap<K, V> enumMap = this.map;
            if (enumMap == null) {
                this.map = new EnumMap<>(Collections.singletonMap(k, v));
            } else {
                enumMap.merge(k, v, this.mergeFunction);
            }
        }

        public ImmutableMap<K, V> toImmutableMap() {
            EnumMap<K, V> enumMap = this.map;
            if (enumMap == null) {
                return ImmutableMap.of();
            }
            return ImmutableEnumMap.asImmutable(enumMap);
        }
    }

    @IgnoreJRERequirement
    /* loaded from: classes5.dex */
    public static final class EnumSetAccumulator<E extends Enum<E>> {
        static final Collector<Enum<?>, ?, ImmutableSet<? extends Enum<?>>> TO_IMMUTABLE_ENUM_SET = CollectCollectors.toImmutableEnumSetGeneric();
        private EnumSet<E> set;

        private EnumSetAccumulator() {
        }

        public void add(E e) {
            EnumSet<E> enumSet = this.set;
            if (enumSet == null) {
                this.set = EnumSet.of((Enum) e);
            } else {
                enumSet.add(e);
            }
        }

        public EnumSetAccumulator<E> combine(EnumSetAccumulator<E> enumSetAccumulator) {
            EnumSet<E> enumSet = this.set;
            if (enumSet == null) {
                return enumSetAccumulator;
            }
            EnumSet<E> enumSet2 = enumSetAccumulator.set;
            if (enumSet2 == null) {
                return this;
            }
            enumSet.addAll(enumSet2);
            return this;
        }

        public ImmutableSet<E> toImmutableSet() {
            EnumSet<E> enumSet = this.set;
            if (enumSet == null) {
                return ImmutableSet.of();
            }
            ImmutableSet<E> asImmutable = ImmutableEnumSet.asImmutable(enumSet);
            this.set = null;
            return asImmutable;
        }
    }

    private CollectCollectors() {
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        p pVar = new Function(function) { // from class: com.google.common.collect.p

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1432a;

            {
                this.f1432a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CollectCollectors.lambda$flatteningToImmutableListMultimap$19(this.f1432a, obj);
            }
        };
        y yVar = new Function(function2) { // from class: com.google.common.collect.y

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1445a;

            {
                this.f1445a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CollectCollectors.lambda$flatteningToImmutableListMultimap$20(this.f1445a, obj);
            }
        };
        MultimapBuilder.ListMultimapBuilder<Object, Object> arrayListValues = MultimapBuilder.linkedHashKeys().arrayListValues();
        Objects.requireNonNull(arrayListValues);
        return Collectors.collectingAndThen(flatteningToMultimap(pVar, yVar, new Supplier() { // from class: com.oplus.aiunit.vision.qj4
            @Override // java.util.function.Supplier
            public final Object get() {
                return MultimapBuilder.ListMultimapBuilder.this.build();
            }
        }), new k0(1));
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        k kVar = new Function(function) { // from class: com.google.common.collect.k

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1423a;

            {
                this.f1423a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CollectCollectors.lambda$flatteningToImmutableSetMultimap$22(this.f1423a, obj);
            }
        };
        l lVar = new Function(function2) { // from class: com.google.common.collect.l

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1425a;

            {
                this.f1425a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return CollectCollectors.lambda$flatteningToImmutableSetMultimap$23(this.f1425a, obj);
            }
        };
        MultimapBuilder.SetMultimapBuilder<Object, Object> linkedHashSetValues = MultimapBuilder.linkedHashKeys().linkedHashSetValues();
        Objects.requireNonNull(linkedHashSetValues);
        return Collectors.collectingAndThen(flatteningToMultimap(kVar, lVar, new Supplier() { // from class: com.oplus.aiunit.vision.aj4
            @Override // java.util.function.Supplier
            public final Object get() {
                return MultimapBuilder.SetMultimapBuilder.this.build();
            }
        }), new bj4());
    }

    public static <T, K, V, M extends Multimap<K, V>> Collector<T, ?, M> flatteningToMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2, Supplier<M> supplier) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(supplier);
        return Collector.of(supplier, new BiConsumer(function, function2) { // from class: com.google.common.collect.e0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1417a;
            public final /* synthetic */ Function b;

            {
                this.f1417a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$flatteningToMultimap$26(this.f1417a, this.b, (Multimap) obj, obj2);
            }
        }, new f0(), new Collector.Characteristics[0]);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$flatteningToImmutableListMultimap$19(Function function, Object obj) {
        return Preconditions.checkNotNull(function.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$flatteningToImmutableListMultimap$20(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new si4());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$flatteningToImmutableSetMultimap$22(Function function, Object obj) {
        return Preconditions.checkNotNull(function.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$flatteningToImmutableSetMultimap$23(Function function, Object obj) {
        return ((Stream) function.apply(obj)).peek(new si4());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$flatteningToMultimap$26(Function function, Function function2, Multimap multimap, Object obj) {
        Collection collection = multimap.get(function.apply(obj));
        Objects.requireNonNull(collection);
        ((Stream) function2.apply(obj)).forEachOrdered(new Consumer(collection) { // from class: com.oplus.aiunit.vision.fj4

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Collection f4162a;

            {
                this.f4162a = r1;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                this.f4162a.add(obj2);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableBiMap$11(Function function, Function function2, ImmutableBiMap.Builder builder, Object obj) {
        builder.put((ImmutableBiMap.Builder) function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object lambda$toImmutableEnumMap$12(Object obj, Object obj2) {
        throw new IllegalArgumentException("Multiple values for key: " + obj + ", " + obj2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ EnumMapAccumulator lambda$toImmutableEnumMap$13() {
        return new EnumMapAccumulator(new g0());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableEnumMap$14(Function function, Function function2, EnumMapAccumulator enumMapAccumulator, Object obj) {
        enumMapAccumulator.put((Enum) Preconditions.checkNotNull((Enum) function.apply(obj), "Null key for input %s", obj), Preconditions.checkNotNull(function2.apply(obj), "Null value for input %s", obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ EnumMapAccumulator lambda$toImmutableEnumMap$15(BinaryOperator binaryOperator) {
        return new EnumMapAccumulator(binaryOperator);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableEnumMap$16(Function function, Function function2, EnumMapAccumulator enumMapAccumulator, Object obj) {
        enumMapAccumulator.put((Enum) Preconditions.checkNotNull((Enum) function.apply(obj), "Null key for input %s", obj), Preconditions.checkNotNull(function2.apply(obj), "Null value for input %s", obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ EnumSetAccumulator lambda$toImmutableEnumSetGeneric$1() {
        return new EnumSetAccumulator();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableListMultimap$18(Function function, Function function2, ImmutableListMultimap.Builder builder, Object obj) {
        builder.put((ImmutableListMultimap.Builder) function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableMap$7(Function function, Function function2, ImmutableMap.Builder builder, Object obj) {
        builder.put(function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableMultiset$2(Function function, ToIntFunction toIntFunction, Multiset multiset, Object obj) {
        multiset.add(Preconditions.checkNotNull(function.apply(obj)), toIntFunction.applyAsInt(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ImmutableMultiset lambda$toImmutableMultiset$4(Multiset multiset) {
        return ImmutableMultiset.copyFromEntries(multiset.entrySet());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableRangeMap$17(Function function, Function function2, ImmutableRangeMap.Builder builder, Object obj) {
        builder.put((Range) function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableSetMultimap$21(Function function, Function function2, ImmutableSetMultimap.Builder builder, Object obj) {
        builder.put((ImmutableSetMultimap.Builder) function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ TreeMap lambda$toImmutableSortedMap$10(Comparator comparator) {
        return new TreeMap(comparator);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ImmutableSortedMap.Builder lambda$toImmutableSortedMap$8(Comparator comparator) {
        return new ImmutableSortedMap.Builder(comparator);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toImmutableSortedMap$9(Function function, Function function2, ImmutableSortedMap.Builder builder, Object obj) {
        builder.put((ImmutableSortedMap.Builder) function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ImmutableSortedSet.Builder lambda$toImmutableSortedSet$0(Comparator comparator) {
        return new ImmutableSortedSet.Builder(comparator);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toMultimap$24(Function function, Function function2, Multimap multimap, Object obj) {
        multimap.put(function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toMultiset$5(Function function, ToIntFunction toIntFunction, Multiset multiset, Object obj) {
        multiset.add(function.apply(obj), toIntFunction.applyAsInt(obj));
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        return Collector.of(new ti4(), new j(function, function2, 0), new ui4(0), new wdc(2), new Collector.Characteristics[0]);
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        return Collector.of(new e(), new BiConsumer(function, function2) { // from class: com.google.common.collect.f

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1419a;
            public final /* synthetic */ Function b;

            {
                this.f1419a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableEnumMap$14(this.f1419a, this.b, (CollectCollectors.EnumMapAccumulator) obj, obj2);
            }
        }, new g(), new h(), Collector.Characteristics.UNORDERED);
    }

    public static <E extends Enum<E>> Collector<E, ?, ImmutableSet<E>> toImmutableEnumSet() {
        return (Collector<E, ?, ImmutableSet<E>>) EnumSetAccumulator.TO_IMMUTABLE_ENUM_SET;
    }

    /* access modifiers changed from: private */
    public static <E extends Enum<E>> Collector<E, EnumSetAccumulator<E>, ImmutableSet<E>> toImmutableEnumSetGeneric() {
        return Collector.of(new q(), new r(), new s(), new t(), Collector.Characteristics.UNORDERED);
    }

    public static <E> Collector<E, ?, ImmutableList<E>> toImmutableList() {
        return (Collector<E, ?, ImmutableList<E>>) TO_IMMUTABLE_LIST;
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function, "keyFunction");
        Preconditions.checkNotNull(function2, "valueFunction");
        return Collector.of(new mj4(), new BiConsumer(function, function2) { // from class: com.google.common.collect.a0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1411a;
            public final /* synthetic */ Function b;

            {
                this.f1411a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableListMultimap$18(this.f1411a, this.b, (ImmutableListMultimap.Builder) obj, obj2);
            }
        }, new nj4(), new scc(3), new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        return Collector.of(new jj4(0), new BiConsumer(function, function2) { // from class: com.google.common.collect.u

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1438a;
            public final /* synthetic */ Function b;

            {
                this.f1438a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableMap$7(this.f1438a, this.b, (ImmutableMap.Builder) obj, obj2);
            }
        }, new kj4(), new efc(3), new Collector.Characteristics[0]);
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(toIntFunction);
        return Collector.of(new ri4(0), new BiConsumer(function, toIntFunction) { // from class: com.google.common.collect.b

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1413a;
            public final /* synthetic */ ToIntFunction b;

            {
                this.f1413a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableMultiset$2(this.f1413a, this.b, (Multiset) obj, obj2);
            }
        }, new c(), new d(), new Collector.Characteristics[0]);
    }

    @GwtIncompatible
    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        return Collector.of(new gj4(0), new BiConsumer(function, function2) { // from class: com.google.common.collect.o

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1430a;
            public final /* synthetic */ Function b;

            {
                this.f1430a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableRangeMap$17(this.f1430a, this.b, (ImmutableRangeMap.Builder) obj, obj2);
            }
        }, new hj4(), new ij4(), new Collector.Characteristics[0]);
    }

    @GwtIncompatible
    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return (Collector<Range<E>, ?, ImmutableRangeSet<E>>) TO_IMMUTABLE_RANGE_SET;
    }

    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        return (Collector<E, ?, ImmutableSet<E>>) TO_IMMUTABLE_SET;
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(function, "keyFunction");
        Preconditions.checkNotNull(function2, "valueFunction");
        return Collector.of(new cj4(), new BiConsumer(function, function2) { // from class: com.google.common.collect.n

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1429a;
            public final /* synthetic */ Function b;

            {
                this.f1429a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableSetMultimap$21(this.f1429a, this.b, (ImmutableSetMultimap.Builder) obj, obj2);
            }
        }, new dj4(), new ej4(), new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSortedMap<K, V>> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        return Collector.of(new Supplier(comparator) { // from class: com.google.common.collect.x

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Comparator f1444a;

            {
                this.f1444a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return CollectCollectors.lambda$toImmutableSortedMap$8(this.f1444a);
            }
        }, new BiConsumer(function, function2) { // from class: com.google.common.collect.z

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1447a;
            public final /* synthetic */ Function b;

            {
                this.f1447a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableSortedMap$9(this.f1447a, this.b, (ImmutableSortedMap.Builder) obj, obj2);
            }
        }, new lj4(), new ffc(2), Collector.Characteristics.UNORDERED);
    }

    public static <E> Collector<E, ?, ImmutableSortedSet<E>> toImmutableSortedSet(Comparator<? super E> comparator) {
        Preconditions.checkNotNull(comparator);
        return Collector.of(new Supplier(comparator) { // from class: com.google.common.collect.b0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Comparator f1414a;

            {
                this.f1414a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return CollectCollectors.lambda$toImmutableSortedSet$0(this.f1414a);
            }
        }, new oj4(), new pj4(), new wcc(3), new Collector.Characteristics[0]);
    }

    public static <T, K, V, M extends Multimap<K, V>> Collector<T, ?, M> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Supplier<M> supplier) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(supplier);
        return Collector.of(supplier, new BiConsumer(function, function2) { // from class: com.google.common.collect.c0

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1416a;
            public final /* synthetic */ Function b;

            {
                this.f1416a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toMultimap$24(this.f1416a, this.b, (Multimap) obj, obj2);
            }
        }, new d0(), new Collector.Characteristics[0]);
    }

    public static <T, E, M extends Multiset<E>> Collector<T, ?, M> toMultiset(Function<? super T, E> function, ToIntFunction<? super T> toIntFunction, Supplier<M> supplier) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(toIntFunction);
        Preconditions.checkNotNull(supplier);
        return Collector.of(supplier, new BiConsumer(function, toIntFunction) { // from class: com.google.common.collect.a

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1410a;
            public final /* synthetic */ ToIntFunction b;

            {
                this.f1410a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toMultiset$5(this.f1410a, this.b, (Multiset) obj, obj2);
            }
        }, new i(), new Collector.Characteristics[0]);
    }

    public static <T, K extends Enum<K>, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(binaryOperator);
        return Collector.of(new Supplier(binaryOperator) { // from class: com.google.common.collect.v

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BinaryOperator f1440a;

            {
                this.f1440a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return CollectCollectors.lambda$toImmutableEnumMap$15(this.f1440a);
            }
        }, new BiConsumer(function, function2) { // from class: com.google.common.collect.w

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f1442a;
            public final /* synthetic */ Function b;

            {
                this.f1442a = r1;
                this.b = r2;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CollectCollectors.lambda$toImmutableEnumMap$16(this.f1442a, this.b, (CollectCollectors.EnumMapAccumulator) obj, obj2);
            }
        }, new g(), new h(), new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new rj4(0)), new idc(3));
    }

    public static <T, K, V> Collector<T, ?, ImmutableSortedMap<K, V>> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier(comparator) { // from class: com.google.common.collect.m

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Comparator f1427a;

            {
                this.f1427a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return CollectCollectors.lambda$toImmutableSortedMap$10(this.f1427a);
            }
        }), new mfc(2));
    }
}
