package com.google.auto.common;

import com.google.auto.common.MoreStreams;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.oplus.aiunit.vision.dfc;
import com.oplus.aiunit.vision.e4d;
import com.oplus.aiunit.vision.efc;
import com.oplus.aiunit.vision.f4d;
import com.oplus.aiunit.vision.g4d;
import com.oplus.aiunit.vision.i4d;
import com.oplus.aiunit.vision.j4d;
import com.oplus.aiunit.vision.k4d;
import com.oplus.aiunit.vision.l4d;
import com.oplus.aiunit.vision.yec;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/* loaded from: classes5.dex */
public final class MoreStreams {
    private MoreStreams() {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map.Entry lambda$toImmutableBiMap$3(Function function, Function function2, Object obj) {
        return Maps.immutableEntry(function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ImmutableBiMap.Builder lambda$toImmutableBiMap$5(ImmutableBiMap.Builder builder, ImmutableBiMap.Builder builder2) {
        return builder.putAll((Map) builder2.build());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map.Entry lambda$toImmutableMap$0(Function function, Function function2, Object obj) {
        return Maps.immutableEntry(function.apply(obj), function2.apply(obj));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ImmutableMap.Builder lambda$toImmutableMap$2(ImmutableMap.Builder builder, ImmutableMap.Builder builder2) {
        return builder.putAll(builder2.build());
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, K> function, Function<? super T, V> function2) {
        return Collectors.mapping(new Function(function, function2) { // from class: com.oplus.aiunit.vision.h4d

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f4914a;
            public final /* synthetic */ Function b;

            {
                this.f4914a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MoreStreams.lambda$toImmutableBiMap$3(this.f4914a, this.b, obj);
            }
        }, Collector.of(new i4d(), new j4d(), new k4d(), new dfc(2), new Collector.Characteristics[0]));
    }

    public static <T> Collector<T, ?, ImmutableList<T>> toImmutableList() {
        return Collectors.collectingAndThen(Collectors.toList(), new efc(2));
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, K> function, Function<? super T, V> function2) {
        return Collectors.mapping(new Function(function, function2) { // from class: com.oplus.aiunit.vision.d4d

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function f3111a;
            public final /* synthetic */ Function b;

            {
                this.f3111a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MoreStreams.lambda$toImmutableMap$0(this.f3111a, this.b, obj);
            }
        }, Collector.of(new e4d(0), new f4d(), new g4d(), new yec(2), new Collector.Characteristics[0]));
    }

    public static <T> Collector<T, ?, ImmutableSet<T>> toImmutableSet() {
        return Collectors.collectingAndThen(Collectors.toList(), new l4d(0));
    }
}
