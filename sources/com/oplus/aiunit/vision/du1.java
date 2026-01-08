package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadAllTask.kt */
/* loaded from: classes8.dex */
public final class du1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ cu1<Object, Object, cu1<Object, Object, Object>> this$0;

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ cu1<Object, Object, cu1<Object, Object, Object>> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cu1<Object, Object, cu1<Object, Object, Object>> cu1) {
            super(0);
            this.this$0 = cu1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loading. should not reload, skip. " + this.this$0.j;
        }
    }

    /* compiled from: BaseReloadAllTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ cu1<Object, Object, cu1<Object, Object, Object>> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cu1<Object, Object, cu1<Object, Object, Object>> cu1) {
            super(0);
            this.this$0 = cu1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loading, total=" + this.this$0.k.d + ",needDiff=" + this.this$0.l + ",reloadInfo=" + this.this$0.k + FileHighlighter.PARAMS_DIVIDER + this.this$0.j;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public du1(cu1<Object, Object, cu1<Object, Object, Object>> cu1) {
        super(0);
        this.this$0 = cu1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        List<Object> list;
        int i;
        int i2;
        long reload = this.this$0.j.reload();
        cu1<Object, Object, cu1<Object, Object, Object>> cu1 = this.this$0;
        bu1<Object, Object> bu1 = cu1.k;
        cu1.n = bu1.d;
        bu1.d = cu1.j.getCount();
        cu1<Object, Object, cu1<Object, Object, Object>> cu12 = this.this$0;
        bu1<Object, Object> bu12 = cu12.k;
        int i3 = 3;
        if (!(bu12.f2521a != reload)) {
            kg8.c(cu12.q(), 3, new a(this.this$0));
            return;
        }
        bu12.f2521a = reload;
        List<? extends Object> items = cu12.j.getItems(0, bu12.d);
        kg8.c(this.this$0.q(), 3, new b(this.this$0));
        cu1<Object, Object, cu1<Object, Object, Object>> cu13 = this.this$0;
        cu13.r(items);
        bu1<Object, Object> bu13 = cu13.k;
        bu13.b().clear();
        List<obb<Object>> list2 = bu13.b;
        for (obb<Object> obb : list2) {
            if (obb != null) {
                bu13.b().add(obb);
            }
        }
        Lazy lazy = bu13.h;
        ((List) lazy.getValue()).clear();
        List<Object> list3 = bu13.c;
        for (Object obj : list3) {
            if (obj != null) {
                ((List) lazy.getValue()).add(obj);
            }
        }
        list2.clear();
        list3.clear();
        int size = items.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = null;
            obb<Object> obb2 = (i4 < 0 || i4 >= bu13.b().size()) ? null : bu13.b().get(i4);
            Object obj3 = items.get(i4);
            if (!(obb2 != null && obb2.d == reload) || obb2.f7968a != i4) {
                if (obb2 != null) {
                    obb2.d = reload;
                }
                i = i4;
                list = list3;
                i2 = size;
                obb<Object> o = cu13.o(obb2, i4, obj3, reload);
                list2.add(o);
                jpi<Object, Object, cu1<Object, Object, Object>> jpi = cu13.m;
                if (jpi != null) {
                    obj2 = jpi.onReloadViewData((i < 0 || i >= ((List) lazy.getValue()).size()) ? null : ((List) lazy.getValue()).get(i), i, o != null ? o.b : null);
                }
                list.add(obj2);
            } else {
                list2.add(obb2);
                if (i4 >= 0 && i4 < ((List) lazy.getValue()).size()) {
                    obj2 = ((List) lazy.getValue()).get(i4);
                }
                list3.add(obj2);
                kg8.c("BaseReloadAllTask", i3, new eu1(i4, obb2));
                i = i4;
                list = list3;
                i2 = size;
            }
            i4 = i + 1;
            size = i2;
            list3 = list;
            i3 = 3;
        }
    }
}
