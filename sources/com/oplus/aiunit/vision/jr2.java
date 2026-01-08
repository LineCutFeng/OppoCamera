package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotSelectionManager.kt */
/* loaded from: classes8.dex */
public final class jr2 extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
    final /* synthetic */ mr2 this$0;

    /* compiled from: CShotSelectionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ mr2 this$0;

        /* compiled from: CShotSelectionManager.kt */
        /* renamed from: com.oplus.aiunit.vision.jr2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0277a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $resultSuccess;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0277a(boolean z) {
                super(0);
                this.$resultSuccess = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[activeInfoLiveData] content change, updateSelectedItems resultSuccess: " + this.$resultSuccess;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mr2 mr2) {
            super(1);
            this.this$0 = mr2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                this.this$0.c();
            }
            kg8.i("CShotSelectionManager", new C0277a(z), 2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jr2(mr2 mr2) {
        super(1);
        this.this$0 = mr2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        if (com.oplus.aiunit.vision.mhc.e(r3) == true) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb>.a r3) {
        /*
            r2 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer<TData> r3 = r3.b
            if (r3 == 0) goto L_0x0011
            boolean r3 = com.oplus.aiunit.vision.mhc.e(r3)
            r0 = 1
            if (r3 != r0) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            if (r0 != 0) goto L_0x004e
            com.oplus.aiunit.vision.mr2 r3 = r2.this$0
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r3 = r3.f7293a
            com.oplus.gallery.framework.abilities.data.model.a<com.oplus.aiunit.vision.qlc> r3 = r3.n
            if (r3 == 0) goto L_0x0029
            java.util.List r3 = r3.getAllPath()
            if (r3 == 0) goto L_0x0029
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = kotlin.collections.CollectionsKt.toSet(r3)
            goto L_0x002a
        L_0x0029:
            r3 = 0
        L_0x002a:
            com.oplus.aiunit.vision.mr2 r2 = r2.this$0
            com.oplus.aiunit.vision.qla<com.oplus.aiunit.vision.fue> r0 = r2.g
            if (r0 == 0) goto L_0x004e
            com.oplus.aiunit.vision.jr2$a r1 = new com.oplus.aiunit.vision.jr2$a
            r1.<init>(r2)
            if (r3 != 0) goto L_0x0038
            goto L_0x004e
        L_0x0038:
            java.util.LinkedHashSet r2 = r0.getSelectedItems()
            java.util.Set r2 = kotlin.collections.SetsKt.minus(r2, r3)
            boolean r2 = r0.b(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.invoke(r2)
            r2.booleanValue()
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jr2.invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a):void");
    }
}
