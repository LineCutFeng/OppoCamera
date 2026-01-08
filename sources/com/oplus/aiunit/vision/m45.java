package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.data.Dimension;
import com.oplus.gallery.framework.abilities.data.Order;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: DataModelGateway.kt */
@SourceDebugExtension({"SMAP\nDataModelGateway.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataModelGateway.kt\ncom/oplus/gallery/framework/dataability/impl/DataModelGateway\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1855#2,2:166\n*S KotlinDebug\n*F\n+ 1 DataModelGateway.kt\ncom/oplus/gallery/framework/dataability/impl/DataModelGateway\n*L\n48#1:166,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m45<DATA> implements c45<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final f45 f7031a;
    public final com.oplus.gallery.framework.abilities.data.model.a<DATA> b;
    public final pga c;
    public vsb e;
    public final l45 g;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final CopyOnWriteArrayList f = new CopyOnWriteArrayList();

    /* compiled from: DataModelGateway.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ m45<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m45<DATA> m45) {
            super(0);
            this.this$0 = m45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] close failed, cause:data model gateway is close, id:" + this.this$0.f7031a;
        }
    }

    /* compiled from: DataModelGateway.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ m45<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(m45<DATA> m45) {
            super(0);
            this.this$0 = m45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] data model gateway unregister listener, dataKey:" + this.this$0.f7031a + ",listener:" + this.this$0.g;
        }
    }

    /* compiled from: DataModelGateway.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ m45<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(m45<DATA> m45) {
            super(0);
            this.this$0 = m45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findIndex] findIndex failed,cause: data model gateway is close, id:" + this.this$0.f7031a;
        }
    }

    /* compiled from: DataModelGateway.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ m45<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(m45<DATA> m45) {
            super(0);
            this.this$0 = m45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getData] getData failed,cause: data model gateway is close, id:" + this.this$0.f7031a;
        }
    }

    /* compiled from: DataModelGateway.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ m45<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(m45<DATA> m45) {
            super(0);
            this.this$0 = m45;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDetail] getData failed,cause: data model gateway is close, id:" + this.this$0.f7031a;
        }
    }

    public m45(f45 f45, com.oplus.gallery.framework.abilities.data.model.a aVar, pb5 pb5) {
        Intrinsics.checkNotNullParameter(f45, "id");
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        this.f7031a = f45;
        this.b = aVar;
        this.c = pb5;
        l45 l45 = new l45(this);
        this.g = l45;
        aVar.registerContentChangedListener(l45);
    }

    @Override // com.oplus.aiunit.vision.c45
    public final int a(fue fue, int i, vsb vsb) {
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(vsb, "options");
        if (this.d.get()) {
            kg8.z("DataAbility.DataModelGateway", null, new c(this));
            return -1;
        }
        f(vsb);
        com.oplus.gallery.framework.abilities.data.model.a<DATA> aVar = this.b;
        aVar.reload();
        return aVar.getIndexOfItem(fue, i);
    }

    @Override // com.oplus.aiunit.vision.c45
    public final pzk<DATA> b(int i, int i2, vsb vsb) {
        IntRange intRange;
        Intrinsics.checkNotNullParameter(vsb, "options");
        if (this.d.get()) {
            kg8.z("DataAbility.DataModelGateway", null, new d(this));
            pzk<DATA> pzk = (pzk<DATA>) pzk.e;
            Intrinsics.checkNotNull(pzk, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.Snapshot<DATA of com.oplus.gallery.framework.dataability.impl.DataModelGateway>");
            return pzk;
        }
        f(vsb);
        com.oplus.gallery.framework.abilities.data.model.a<DATA> aVar = this.b;
        long reload = aVar.reload();
        int count = aVar.getCount();
        List<DATA> items = aVar.getItems(i, i2);
        if (t65.b(items)) {
            intRange = IntRange.Companion.getEMPTY();
        } else {
            intRange = new IntRange(i, (items.size() + i) - 1);
        }
        return new pzk<>(reload, count, intRange, items);
    }

    @Override // com.oplus.aiunit.vision.c45
    public final td5 c() {
        if (this.d.get()) {
            kg8.z("DataAbility.DataModelGateway", null, new e(this));
            return td5.d;
        }
        com.oplus.gallery.framework.abilities.data.model.a<DATA> aVar = this.b;
        return new td5(aVar.reload(), aVar.getCount(), aVar.getDetails());
    }

    @Override // com.oplus.aiunit.vision.c45
    public final void close() {
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.get()) {
            kg8.z("DataAbility.DataModelGateway", null, new a(this));
            return;
        }
        kg8.z("DataAbility.DataModelGateway", null, new b(this));
        this.b.unregisterContentChangedListener(this.g);
        atomicBoolean.set(true);
        this.f.clear();
    }

    @Override // com.oplus.aiunit.vision.c45
    public final void d(o55 o55) {
        Intrinsics.checkNotNullParameter(o55, "onContentChangedListener");
        kg8.z("DataAbility.DataModelGateway", null, new o45(this, o55));
        this.f.remove(o55);
    }

    public final void e(o55 o55) {
        Intrinsics.checkNotNullParameter(o55, "onContentChangedListener");
        kg8.z("DataAbility.DataModelGateway", null, new n45(this, o55));
        this.f.add(o55);
    }

    public final void f(vsb vsb) {
        boolean z;
        Object obj;
        boolean z2;
        if (!Intrinsics.areEqual(vsb, this.e)) {
            Iterator<T> it = vsb.f11398a.iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((l1l) obj).b == Dimension.DateTaken) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            l1l l1l = (l1l) obj;
            if (l1l != null) {
                if (l1l.f6586a != Order.ASC) {
                    z = false;
                }
                kg8.z("DataAbility.DataModelGateway", null, new p45(z, this));
                this.b.setPositiveOrder(z);
            }
        }
        this.e = vsb;
    }

    @Override // com.oplus.aiunit.vision.c45
    public final f45 getId() {
        return this.f7031a;
    }
}
