package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class i00 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init. record reused. ";
        }
    }

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init. execute composition algo. ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i00(sz szVar) {
        super(1);
        this.this$0 = szVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(boolean r15) {
        /*
            r14 = this;
            com.oplus.aiunit.vision.sz r15 = r14.this$0
            r15.getClass()
            java.lang.String r0 = "feature_is_support_project_save"
            r1 = 0
            r2 = 4
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
            r2 = 0
            if (r0 != 0) goto L_0x0011
            goto L_0x0031
        L_0x0011:
            com.oplus.aiunit.vision.xpa r15 = r15.c
            if (r15 == 0) goto L_0x0029
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$e r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.e.f14100a
            r0.getClass()
            java.lang.String r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.e.b
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "OperatingVM/FindRecordUntilNonParametric"
            java.lang.Object r15 = com.oplus.aiunit.vision.han.d(r15, r3, r0)
            com.oplus.aiunit.vision.yde r15 = (com.oplus.aiunit.vision.yde) r15
            goto L_0x002a
        L_0x0029:
            r15 = r2
        L_0x002a:
            boolean r0 = r15 instanceof com.oplus.aiunit.vision.sy
            if (r0 == 0) goto L_0x0031
            com.oplus.aiunit.vision.sy r15 = (com.oplus.aiunit.vision.sy) r15
            goto L_0x0032
        L_0x0031:
            r15 = r2
        L_0x0032:
            java.lang.String r0 = "AiCompositionVM"
            r3 = 3
            if (r15 == 0) goto L_0x0082
            com.oplus.aiunit.vision.i00$a r1 = com.oplus.aiunit.vision.i00.a.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r0, r3, r1)
            r0 = 1
            com.oplus.aiunit.vision.rz.f9698a = r0
            com.oplus.aiunit.vision.sz r14 = r14.this$0
            com.oplus.aiunit.vision.px r0 = r14.l
            r0.getClass()
            java.lang.String r1 = "record"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            java.lang.String r1 = "startListener"
            com.oplus.aiunit.vision.sz$p r4 = r14.h
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "sourceBitmapListener"
            com.oplus.aiunit.vision.sz$o r5 = r14.j
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = "doneListener"
            com.oplus.aiunit.vision.sz$f r14 = r14.k
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            com.oplus.aiunit.vision.ky r1 = new com.oplus.aiunit.vision.ky
            r1.<init>(r15)
            java.lang.String r6 = "AiCompositionProxy"
            com.oplus.aiunit.vision.kg8.c(r6, r3, r1)
            r6 = 1000(0x3e8, double:4.94E-321)
            r0.u = r6
            r4.invoke()
            r0.x = r14
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r8 = r0.f8725a
            r9 = 0
            r10 = 0
            com.oplus.aiunit.vision.ly r11 = new com.oplus.aiunit.vision.ly
            r11.<init>(r0, r5, r15, r2)
            r12 = 3
            r13 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
            goto L_0x008e
        L_0x0082:
            com.oplus.aiunit.vision.i00$b r15 = com.oplus.aiunit.vision.i00.b.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r0, r3, r15)
            com.oplus.aiunit.vision.rz.f9698a = r1
            com.oplus.aiunit.vision.sz r14 = r14.this$0
            com.oplus.aiunit.vision.sz.o(r14)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i00.invoke(boolean):void");
    }
}
