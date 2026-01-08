package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IDataChangeObserver.kt */
@SourceDebugExtension({"SMAP\nIDataChangeObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IDataChangeObserver.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DefaultDataChangeObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n1855#2,2:137\n*S KotlinDebug\n*F\n+ 1 IDataChangeObserver.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DefaultDataChangeObserver\n*L\n123#1:135,2\n125#1:137,2\n*E\n"})
/* loaded from: classes9.dex */
public final class v95 implements c8a, d8a {

    /* renamed from: a  reason: collision with root package name */
    public final String f11151a;
    public final CopyOnWriteArraySet<c8a> b = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<c8a> c = new CopyOnWriteArraySet<>();

    /* compiled from: IDataChangeObserver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ v95 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(v95 v95) {
            super(0);
            this.this$0 = v95;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder(), this.this$0.f11151a, ".onSingleChanged");
        }
    }

    /* compiled from: IDataChangeObserver.kt */
    @SourceDebugExtension({"SMAP\nIDataChangeObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IDataChangeObserver.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DefaultDataChangeObserver$onSingleChanged$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n*S KotlinDebug\n*F\n+ 1 IDataChangeObserver.kt\ncom/oplus/gallery/foundation/database/trigger/operator/DefaultDataChangeObserver$onSingleChanged$2\n*L\n131#1:135,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ w35 $diffValuesSnapshot;
        final /* synthetic */ v95 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v95 v95, w35 w35) {
            super(0);
            this.this$0 = v95;
            this.$diffValuesSnapshot = w35;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            CopyOnWriteArraySet<c8a> copyOnWriteArraySet = this.this$0.c;
            w35 w35 = this.$diffValuesSnapshot;
            for (c8a c8a : copyOnWriteArraySet) {
                c8a.a(w35);
            }
        }
    }

    /* compiled from: IDataChangeObserver.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $immediately;
        final /* synthetic */ c8a $observer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(c8a c8a, boolean z) {
            super(0);
            this.$observer = c8a;
            this.$immediately = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerObserver] observer:" + this.$observer + " immediately:" + this.$immediately;
        }
    }

    /* compiled from: IDataChangeObserver.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $immediately;
        final /* synthetic */ c8a $observer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c8a c8a, boolean z) {
            super(0);
            this.$observer = c8a;
            this.$immediately = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[unRegisterObserver] observer:" + this.$observer + " immediately:" + this.$immediately;
        }
    }

    public v95(String str) {
        Intrinsics.checkNotNullParameter(str, "logTag");
        this.f11151a = str;
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void a(w35 w35) {
        Intrinsics.checkNotNullParameter(w35, "diffValuesSnapshot");
        qi8.c(new a(this), new b(this, w35));
    }

    @Override // com.oplus.aiunit.vision.d8a
    public final void b(c8a c8a, boolean z) {
        Intrinsics.checkNotNullParameter(c8a, "observer");
        kg8.c(this.f11151a, 3, new d(c8a, z));
        if (z) {
            this.c.remove(c8a);
        } else {
            this.b.remove(c8a);
        }
    }

    @Override // com.oplus.aiunit.vision.d8a
    public final void c(c8a c8a, boolean z) {
        Intrinsics.checkNotNullParameter(c8a, "observer");
        kg8.c(this.f11151a, 3, new c(c8a, z));
        if (z) {
            this.c.add(c8a);
        } else {
            this.b.add(c8a);
        }
    }

    @Override // com.oplus.aiunit.vision.c8a
    public final void e(Map<OperationType, List<Pair<ContentValues, ContentValues>>> map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "diffDataMap");
        if (z) {
            Iterator<c8a> it = this.c.iterator();
            while (it.hasNext()) {
                c8a next = it.next();
                Intrinsics.checkNotNull(next);
                next.e(map, false);
            }
            return;
        }
        Iterator<c8a> it2 = this.b.iterator();
        while (it2.hasNext()) {
            c8a next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            next2.e(map, false);
        }
    }
}
