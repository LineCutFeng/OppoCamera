package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataSessionImpl.kt */
@SourceDebugExtension({"SMAP\nDataSessionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSessionImpl.kt\ncom/oplus/gallery/framework/dataability/impl/DataSessionImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,131:1\n215#2,2:132\n*S KotlinDebug\n*F\n+ 1 DataSessionImpl.kt\ncom/oplus/gallery/framework/dataability/impl/DataSessionImpl\n*L\n44#1:132,2\n*E\n"})
/* loaded from: classes9.dex */
public final class p55<DATA> implements n55<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final c45<DATA> f8346a;
    public final pga b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final o55 e;

    /* compiled from: DataSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ p55<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(p55<DATA> p55) {
            super(0);
            this.this$0 = p55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] data session close, dataKey:" + this.this$0.getId();
        }
    }

    /* compiled from: DataSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ p55<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(p55<DATA> p55) {
            super(0);
            this.this$0 = p55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]share session is close! should not close is again, id:" + this.this$0.getId();
        }
    }

    /* compiled from: DataSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ p55<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(p55<DATA> p55) {
            super(0);
            this.this$0 = p55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findIndex] find index failed, cause:data session is closed, dataKey:" + this.this$0.getId();
        }
    }

    /* compiled from: DataSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ p55<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(p55<DATA> p55) {
            super(0);
            this.this$0 = p55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getData] get data failed cause:data session is closed, dataKey:" + this.this$0.getId();
        }
    }

    /* compiled from: DataSessionImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ p55<DATA> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(p55<DATA> p55) {
            super(0);
            this.this$0 = p55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getDetail] get detail failed , cause:data session is closed, dataKey:" + this.this$0.getId();
        }
    }

    public p55(m45 m45) {
        Intrinsics.checkNotNullParameter(m45, "dataGateWay");
        this.f8346a = m45;
        this.b = m45.c;
        o55 o55 = new o55(this, 0);
        this.e = o55;
        m45.e(o55);
    }

    @Override // com.oplus.aiunit.vision.n55
    public final int a(fue fue, int i, vsb vsb) {
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(vsb, "options");
        if (!isClosed()) {
            return this.f8346a.a(fue, i, vsb);
        }
        kg8.z("DataAbility.DataSessionImpl", null, new c(this));
        return -1;
    }

    @Override // com.oplus.aiunit.vision.n55
    public final pzk<DATA> b(int i, int i2, vsb vsb) {
        Intrinsics.checkNotNullParameter(vsb, "options");
        if (!isClosed()) {
            return this.f8346a.b(i, i2, vsb);
        }
        kg8.z("DataAbility.DataSessionImpl", null, new d(this));
        pzk<DATA> pzk = (pzk<DATA>) pzk.e;
        Intrinsics.checkNotNull(pzk, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.Snapshot<DATA of com.oplus.gallery.framework.dataability.impl.DataSessionImpl>");
        return pzk;
    }

    @Override // com.oplus.aiunit.vision.n55
    public final td5 c() {
        if (!isClosed()) {
            return this.f8346a.c();
        }
        kg8.z("DataAbility.DataSessionImpl", null, new e(this));
        return td5.d;
    }

    @Override // com.oplus.aiunit.vision.n55
    public final pga d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.n55
    public final void e(glf glf) {
        Intrinsics.checkNotNullParameter(glf, "onContentChangedListener");
        if (isClosed()) {
            kg8.z("DataAbility.DataSessionImpl", null, new q55(this));
            return;
        }
        kg8.z("DataAbility.DataSessionImpl", null, new r55(this, glf));
        this.d.put(glf, 0);
    }

    @Override // com.oplus.aiunit.vision.n55
    public final void f(glf glf) {
        Intrinsics.checkNotNullParameter(glf, "onContentChangedListener");
        if (isClosed()) {
            kg8.z("DataAbility.DataSessionImpl", null, new s55(this));
            return;
        }
        kg8.z("DataAbility.DataSessionImpl", null, new t55(this, glf));
        this.d.remove(glf);
    }

    public final void g() {
        kg8.z("DataAbility.DataSessionImpl", null, new a(this));
        if (isClosed()) {
            kg8.z("DataAbility.DataSessionImpl", null, new b(this));
            return;
        }
        this.c.set(true);
        c45<DATA> c45 = this.f8346a;
        c45.d(this.e);
        c45.close();
        this.d.clear();
    }

    @Override // com.oplus.aiunit.vision.n55
    public final f45 getId() {
        return this.f8346a.getId();
    }

    @Override // com.oplus.aiunit.vision.n55
    public final boolean isClosed() {
        return this.c.get();
    }
}
