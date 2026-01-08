package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;

/* compiled from: OliveEditorImpl.kt */
@SourceDebugExtension({"SMAP\nOliveEditorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/olive/OliveEditorImpl\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,440:1\n46#2,3:441\n46#2,3:444\n46#2,3:448\n46#2,3:451\n46#2,3:462\n1#3:447\n288#4,2:454\n533#4,6:456\n288#4,2:465\n3828#5:467\n4347#5,2:468\n3828#5:470\n4347#5,2:471\n*S KotlinDebug\n*F\n+ 1 OliveEditorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/olive/OliveEditorImpl\n*L\n54#1:441,3\n93#1:444,3\n137#1:448,3\n163#1:451,3\n217#1:462,3\n164#1:454,2\n212#1:456,6\n218#1:465,2\n245#1:467\n245#1:468,2\n258#1:470\n258#1:471,2\n*E\n"})
/* loaded from: classes10.dex */
public final class tzd {
    public static final long e;
    public static final long f;

    /* renamed from: a  reason: collision with root package name */
    public final mpa f10593a;
    public final wam b;
    public pgn c;
    public LongRange d;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        e = timeUnit.toMicros(9);
        f = timeUnit.toMicros(375);
    }

    public tzd(mpa mpa, wam wam) {
        Intrinsics.checkNotNullParameter(mpa, "engine");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        this.f10593a = mpa;
        this.b = wam;
        this.d = new LongRange(0, wam.d());
    }

    public static String a(long j, List list) {
        return CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, new kzd(j), 31, null);
    }

    public static List b(eb1 eb1, dcn dcn, long j, float f2) {
        long b = dcn.b();
        long j2 = e;
        if (b <= j2) {
            return CollectionsKt.emptyList();
        }
        List createListBuilder = CollectionsKt.createListBuilder();
        int i = (dcn.d() > j2 ? 1 : (dcn.d() == j2 ? 0 : -1));
        float f3 = dcn.d;
        if (i > 0) {
            createListBuilder.add(TuplesKt.to(0L, Float.valueOf(1.0f)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(MathKt.roundToLong((((float) dcn.c()) / f3) * f2)), Float.valueOf(1.0f)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(MathKt.roundToLong((((float) dcn.c()) / f3) * f2) + j), Float.valueOf(1.0f / f3)));
        } else {
            createListBuilder.add(TuplesKt.to(0L, Float.valueOf(1.0f / f3)));
        }
        if (((float) eb1.a()) - (((float) MathKt.roundToLong(((float) dcn.e()) / f3)) * f2) > ((float) j2)) {
            createListBuilder.add(TuplesKt.to(Long.valueOf(MathKt.roundToLong((((float) dcn.e()) / f3) * f2) - j), Float.valueOf(1.0f / f3)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(MathKt.roundToLong((((float) dcn.e()) / f3) * f2)), Float.valueOf(1.0f)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(eb1.a()), Float.valueOf(1.0f)));
        } else {
            createListBuilder.add(TuplesKt.to(Long.valueOf(eb1.a()), Float.valueOf(1.0f / f3)));
        }
        return CollectionsKt.build(createListBuilder);
    }

    public static List c(dcn dcn, pgn pgn) {
        long b = dcn.b();
        long j = e;
        if (b <= j) {
            return CollectionsKt.emptyList();
        }
        long min = Math.min(dcn.a() / ((long) 3), f);
        List createListBuilder = CollectionsKt.createListBuilder();
        int i = (dcn.d() > j ? 1 : (dcn.d() == j ? 0 : -1));
        float f2 = dcn.d;
        if (i > 0) {
            createListBuilder.add(TuplesKt.to(0L, Float.valueOf(f2)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(min), Float.valueOf(1.0f)));
        } else {
            createListBuilder.add(TuplesKt.to(0L, Float.valueOf(1.0f)));
        }
        if (pgn.i - dcn.e() > j) {
            createListBuilder.add(TuplesKt.to(Long.valueOf(dcn.a() - min), Float.valueOf(1.0f)));
            createListBuilder.add(TuplesKt.to(Long.valueOf(dcn.a()), Float.valueOf(f2)));
        } else {
            createListBuilder.add(TuplesKt.to(Long.valueOf(dcn.a()), Float.valueOf(1.0f)));
        }
        return CollectionsKt.build(createListBuilder);
    }

    public static long d(eb1 eb1, long j, long j2, float f2) {
        boolean z;
        long[] jArr = {j, (j2 - j) / ((long) 3), eb1.a() - j2, MathKt.roundToLong(((float) f) / f2)};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            long j3 = jArr[i];
            if (j3 >= e) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(Long.valueOf(j3));
            }
        }
        return ((Number) CollectionsKt___CollectionsKt.m541minOrThrow((Iterable<? extends Comparable>) arrayList)).longValue();
    }
}
