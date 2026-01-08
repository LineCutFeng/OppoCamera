package com.oplus.aiunit.vision;

import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SegmentSelectedItemController.kt */
/* loaded from: classes8.dex */
public final class uqj extends Lambda implements Function1<mrj<Object>, Unit> {
    final /* synthetic */ tqj<Object> $newCacheSegmentSelectedItem;
    final /* synthetic */ tqj<Object> $preCacheSegmentSelectedItem;

    /* compiled from: SegmentSelectedItemController.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<mrj<Object>, Unit> {
        final /* synthetic */ tqj<Object> $newCacheSegmentSelectedItem;
        final /* synthetic */ mrj<Object> $selectedItemLink;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mrj<Object> mrj, tqj<Object> tqj) {
            super(1);
            this.$selectedItemLink = mrj;
            this.$newCacheSegmentSelectedItem = tqj;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mrj<Object> mrj) {
            invoke(mrj);
            return Unit.INSTANCE;
        }

        public final void invoke(mrj<Object> mrj) {
            Intrinsics.checkNotNullParameter(mrj, "preSelectedItemLink");
            if (mrj.c == this.$selectedItemLink.c) {
                tqj<Object> tqj = this.$newCacheSegmentSelectedItem;
                tqj.getClass();
                Intrinsics.checkNotNullParameter(mrj, "triple");
                tqj.b.add(mrj);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uqj(tqj<Object> tqj, tqj<Object> tqj2) {
        super(1);
        this.$newCacheSegmentSelectedItem = tqj;
        this.$preCacheSegmentSelectedItem = tqj2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mrj<Object> mrj) {
        invoke(mrj);
        return Unit.INSTANCE;
    }

    public final void invoke(mrj<Object> mrj) {
        Intrinsics.checkNotNullParameter(mrj, "selectedItemLink");
        if (mrj.b) {
            tqj<Object> tqj = this.$newCacheSegmentSelectedItem;
            mrj<Object> mrj2 = new mrj<>(new LinkedHashSet(mrj.f7304a), false, mrj.c);
            tqj.getClass();
            Intrinsics.checkNotNullParameter(mrj2, "triple");
            tqj.b.add(mrj2);
            mrj.b = false;
            return;
        }
        this.$preCacheSegmentSelectedItem.b(new a(mrj, this.$newCacheSegmentSelectedItem));
    }
}
