package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingStack.kt */
@SourceDebugExtension({"SMAP\nOperatingStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingStack.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/stack/OperatingStack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,525:1\n1549#2:526\n1620#2,3:527\n1549#2:530\n1620#2,3:531\n766#2:535\n857#2,2:536\n1855#2,2:538\n1#3:534\n*S KotlinDebug\n*F\n+ 1 OperatingStack.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/stack/OperatingStack\n*L\n195#1:526\n195#1:527,3\n205#1:530\n205#1:531,3\n367#1:535\n367#1:536,2\n373#1:538,2\n*E\n"})
/* loaded from: classes10.dex */
public final class lee implements wda<yde> {

    /* renamed from: a  reason: collision with root package name */
    public final wda<yde> f6730a = new bdd();
    public final sde b = new sde();
    public final ArrayList c = new ArrayList();

    /* compiled from: OperatingStack.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<yde, Unit> {
        final /* synthetic */ Function1<yde, Unit> $onRedoItem;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.yde, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super yde, Unit> function1) {
            super(1);
            this.$onRedoItem = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(yde yde) {
            invoke(yde);
            return Unit.INSTANCE;
        }

        public final void invoke(yde yde) {
            kg8.b("OperatingStack", 3, "redo: record = " + yde);
            Function1<yde, Unit> function1 = this.$onRedoItem;
            if (function1 != null) {
                function1.invoke(yde);
            }
        }
    }

    public lee() {
        i();
    }

    public static ArrayList k(lee lee, int i, Function1 function1, int i2) {
        boolean z;
        int i3;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 2) != 0) {
            i3 = 0;
        } else {
            i3 = i;
        }
        lee.getClass();
        Intrinsics.checkNotNullParameter(function1, "predicate");
        return o(lee, i3, z, function1, false, false, 52);
    }

    public static yde m(lee lee, yde yde, boolean z) {
        lee.getClass();
        Intrinsics.checkNotNullParameter(yde, "record");
        Iterator it = o(lee, -1, true, new iee(z, yde), true, false, 36).iterator();
        int i = 8;
        yde yde2 = null;
        while (it.hasNext()) {
            yde yde3 = (yde) it.next();
            int a2 = bee.a(yde, z) - bee.a(yde3, z);
            boolean z2 = true;
            if (1 > a2 || a2 >= i) {
                z2 = false;
            }
            if (z2) {
                yde2 = yde3;
                i = a2;
            }
        }
        return yde2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x00d3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList o(com.oplus.aiunit.vision.lee r5, int r6, boolean r7, kotlin.jvm.functions.Function1 r8, boolean r9, boolean r10, int r11) {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lee.o(com.oplus.aiunit.vision.lee, int, boolean, kotlin.jvm.functions.Function1, boolean, boolean, int):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.qma
    public final boolean b() {
        return this.f6730a.b();
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<yde> c() {
        return this.f6730a.c();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final List<yde> clear() {
        List<yde> clear = this.f6730a.clear();
        this.c.clear();
        return clear;
    }

    @Override // com.oplus.aiunit.vision.qma
    public final boolean d() {
        return this.f6730a.d();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final List<yde> e() {
        return this.f6730a.e();
    }

    @Override // com.oplus.aiunit.vision.wda
    public final int f() {
        return this.f6730a.f();
    }

    @Override // com.oplus.aiunit.vision.qma
    public final void g(Function1<? super yde, Unit> function1) {
        this.f6730a.g(new a(function1));
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<yde> h(int i) {
        return this.f6730a.h(i);
    }

    @Override // com.oplus.aiunit.vision.wda
    public final void i() {
        this.f6730a.i();
    }

    @Override // com.oplus.aiunit.vision.wda
    public final List<yde> j() {
        return this.f6730a.j();
    }

    public final yde l(Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(function1, "predicate");
        return (yde) CollectionsKt.firstOrNull((List<? extends Object>) o(this, 0, false, function1, z, true, 7));
    }

    public final List<yde> n(int i, Boolean bool) {
        wda<yde> wda = this.f6730a;
        if (i != 0 || !Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return wda.h(i);
        }
        return CollectionsKt.plus((Collection) wda.h(i), (Iterable) CollectionsKt.reversed(this.c));
    }

    /* renamed from: p */
    public final yde peek() {
        return this.f6730a.peek();
    }

    /* renamed from: q */
    public final yde pop() {
        yde pop = this.f6730a.pop();
        kg8.b("OperatingStack", 3, "pop: record = " + pop);
        return pop;
    }

    /* renamed from: r */
    public final void push(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "element");
        kg8.b("OperatingStack", 3, "push: element = " + yde);
        this.f6730a.push(yde);
    }

    /* renamed from: s */
    public final yde a() {
        yde a2 = this.f6730a.a();
        kg8.b("OperatingStack", 3, "undo: record = " + a2);
        return a2;
    }
}
