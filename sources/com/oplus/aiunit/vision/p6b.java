package com.oplus.aiunit.vision;

import androidx.collection.SparseArrayCompat;
import com.oplus.aiunit.vision.l6b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntentRouter.kt */
@SourceDebugExtension({"SMAP\nIntentRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentRouter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/IntentRouter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
/* loaded from: classes9.dex */
public final class p6b {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArrayCompat<List<l6b>> f8357a = new SparseArrayCompat<>();
    public final AtomicInteger b = new AtomicInteger(-1);

    /* compiled from: IntentRouter.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ l6b $intentFilter;
        final /* synthetic */ p6b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(p6b p6b, l6b l6b) {
            super(1);
            this.this$0 = p6b;
            this.$intentFilter = l6b;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            p6b p6b = this.this$0;
            l6b l6b = this.$intentFilter;
            synchronized (p6b) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                p6b.b(new q6b(l6b, booleanRef, i, booleanRef2));
                if (!booleanRef2.element) {
                    p6b.f8357a.put(i, CollectionsKt.mutableListOf(l6b));
                }
                if (!p6b.f8357a.isEmpty()) {
                    p6b.b(new r6b(p6b, new Ref.IntRef()));
                }
            }
        }
    }

    public final l6b a() {
        l6b l6b = new l6b();
        a aVar = new a(this, l6b);
        l6b.a aVar2 = l6b.g;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        aVar2.f6643a = aVar;
        int incrementAndGet = this.b.incrementAndGet();
        this.f8357a.append(incrementAndGet, CollectionsKt.mutableListOf(l6b));
        aVar2.f6643a.invoke(Integer.valueOf(incrementAndGet));
        return l6b;
    }

    public final void b(Function2<? super Integer, ? super List<l6b>, Boolean> function2) {
        List<l6b> list;
        SparseArrayCompat<List<l6b>> sparseArrayCompat = this.f8357a;
        if (!sparseArrayCompat.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = sparseArrayCompat.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(Integer.valueOf(sparseArrayCompat.keyAt(i)));
            }
            CollectionsKt.sort(arrayList);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int intValue = ((Number) arrayList.get(i2)).intValue();
                if (intValue != -3 && (list = sparseArrayCompat.get(intValue)) != null && function2.invoke(Integer.valueOf(intValue), list).booleanValue()) {
                    return;
                }
            }
            List<l6b> list2 = sparseArrayCompat.get(-3);
            if (list2 != null) {
                function2.invoke(-3, list2).booleanValue();
            }
        }
    }
}
