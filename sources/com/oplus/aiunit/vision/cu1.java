package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.cu1;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.DefaultDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.all.ReloadAllDiffCallback;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseReloadAllTask.kt */
@SourceDebugExtension({"SMAP\nBaseReloadAllTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseReloadAllTask.kt\ncom/oplus/gallery/business_lib/viewmodel/base/all/BaseReloadAllTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1855#2:183\n1856#2:185\n1#3:184\n*S KotlinDebug\n*F\n+ 1 BaseReloadAllTask.kt\ncom/oplus/gallery/business_lib/viewmodel/base/all/BaseReloadAllTask\n*L\n86#1:183\n86#1:185\n*E\n"})
/* loaded from: classes8.dex */
public abstract class cu1<Data, ViewData, TASK extends cu1<Data, ViewData, TASK>> extends AbsLoadTask<Unit> {
    public final com.oplus.gallery.framework.abilities.data.model.a<Data> j;
    public final bu1<Data, ViewData> k;
    public final boolean l;
    public final jpi<Data, ViewData, TASK> m;
    public int n;
    public final Lazy o = LazyKt.lazy(new d(this));

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateDiff, new Data,not need to calculate diff";
        }
    }

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<obb<Data>> $newItemInfoList;
        final /* synthetic */ List<obb<Data>> $oldItemInfoList;
        final /* synthetic */ cu1<Data, ViewData, TASK> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.obb<Data>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cu1<Data, ViewData, TASK> cu1, List<? extends obb<Data>> list, List<obb<Data>> list2) {
            super(0);
            this.this$0 = cu1;
            this.$oldItemInfoList = list;
            this.$newItemInfoList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("calculateDiff,needDiff=");
            sb.append(this.this$0.l);
            sb.append(" oldSize: ");
            nd5.a(this.$oldItemInfoList, sb, ", newSize: ");
            return dic.a(this.$newItemInfoList, sb);
        }
    }

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends po1<BaseDiffUpdateEventCallback> {

        /* renamed from: a  reason: collision with root package name */
        public final DefaultDiffUpdateEventCallback f2987a = new DefaultDiffUpdateEventCallback();

        @Override // com.oplus.aiunit.vision.po1
        public final BaseDiffUpdateEventCallback c() {
            return this.f2987a;
        }
    }

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ cu1<Data, ViewData, TASK> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cu1<Data, ViewData, TASK> cu1) {
            super(0);
            this.this$0 = cu1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.q() + FileHighlighter.PARAMS_DIVIDER + this.this$0.j.getName();
        }
    }

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0 {
        final /* synthetic */ cu1<Data, ViewData, TASK> this$0;

        /* compiled from: BaseReloadAllTask.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onRunning, start";
            }
        }

        /* compiled from: BaseReloadAllTask.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "run fail:";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cu1<Data, ViewData, TASK> cu1) {
            super(0);
            this.this$0 = cu1;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.vision.cu1<Data, ViewData, TASK> */
        /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: com.oplus.aiunit.vision.jpi<Data, ViewData, TASK extends com.oplus.aiunit.vision.cu1<Data, ViewData, TASK>> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            Object obj;
            cu1<Data, ViewData, TASK> cu1 = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                kg8.c(cu1.q(), 3, a.INSTANCE);
                jpi<Data, ViewData, TASK> jpi = cu1.m;
                if (jpi != 0) {
                    Intrinsics.checkNotNull(cu1, "null cannot be cast to non-null type TASK of com.oplus.gallery.business_lib.viewmodel.base.all.BaseReloadAllTask.onRunning.<no name provided>.invoke$lambda$0");
                    jpi.onReloadStart(cu1);
                }
                qi8.b(cu1.q() + ".onReloading", new du1(cu1));
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            cu1<Data, ViewData, TASK> cu12 = this.this$0;
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 == null) {
                return null;
            }
            kg8.m(cu12.q(), 3, r0, b.INSTANCE);
            return null;
        }
    }

    public cu1(com.oplus.gallery.framework.abilities.data.model.a<Data> aVar, bu1<Data, ViewData> bu1, boolean z, jpi<Data, ViewData, TASK> jpi) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(bu1, "reloadInfo");
        this.j = aVar;
        this.k = bu1;
        this.l = z;
        this.m = jpi;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return (String) this.o.getValue();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(Unit unit) {
        super.g(unit);
        bu1<Data, ViewData> bu1 = this.k;
        jpi<Data, ViewData, TASK> jpi = this.m;
        if (jpi != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type TASK of com.oplus.gallery.business_lib.viewmodel.base.all.BaseReloadAllTask");
            jpi.onReloadFinish(this, bu1, p());
        }
        bu1.b().clear();
        ((List) bu1.h.getValue()).clear();
    }

    public abstract obb<Data> o(obb<Data> obb, int i, Data data, long j);

    public po1<BaseDiffUpdateEventCallback> p() {
        if (!this.l) {
            return null;
        }
        bu1<Data, ViewData> bu1 = this.k;
        bu1.getClass();
        ArrayList arrayList = new ArrayList(bu1.b());
        if (!arrayList.isEmpty() || this.n == 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = bu1.b.iterator();
            while (it.hasNext()) {
                obb obb = (obb) it.next();
                if (obb != null) {
                    arrayList2.add(obb);
                }
            }
            kg8.c(q(), 3, new b(this, arrayList, arrayList2));
            c cVar = new c();
            cVar.a(new ReloadAllDiffCallback(arrayList, arrayList2));
            return cVar;
        }
        kg8.c(q(), 3, a.INSTANCE);
        return null;
    }

    public abstract String q();

    public void r(List<? extends Data> list) {
        Intrinsics.checkNotNullParameter(list, "itemList");
    }

    /* renamed from: t */
    public Unit h() {
        return (Unit) qi8.b(q() + ".run", new e(this));
    }
}
