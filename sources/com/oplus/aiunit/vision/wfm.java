package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineView.kt */
/* loaded from: classes8.dex */
public final class wfm extends Lambda implements Function1<Pair<? extends String, ? extends mi5>, Unit> {
    final /* synthetic */ TimelineView this$0;

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mi5 $diffResult;
        final /* synthetic */ String $type;
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, mi5 mi5, TimelineView timelineView) {
            super(0);
            this.$type = str;
            this.$diffResult = mi5;
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dataChangeLiveData.observe. type=" + this.$type + " diffResult=" + this.$diffResult + ", switching=" + this.this$0.o.c() + ", cur=" + this.this$0.n.d.i.f4628a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wfm(TimelineView timelineView) {
        super(1);
        this.this$0 = timelineView;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends mi5> pair) {
        invoke((Pair<String, mi5>) pair);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(kotlin.Pair<java.lang.String, com.oplus.aiunit.vision.mi5> r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.component2()
            com.oplus.aiunit.vision.mi5 r7 = (com.oplus.aiunit.vision.mi5) r7
            com.oplus.aiunit.vision.wfm$a r1 = new com.oplus.aiunit.vision.wfm$a
            com.oplus.gallery.business_lib.timeline.view.TimelineView r2 = r6.this$0
            r1.<init>(r0, r7, r2)
            r2 = 3
            java.lang.String r3 = "TIMELINE.TimelineView"
            com.oplus.aiunit.vision.kg8.c(r3, r2, r1)
            com.oplus.gallery.business_lib.timeline.view.TimelineView r1 = r6.this$0
            com.oplus.gallery.business_lib.timeline.presentation.b r2 = r1.o
            boolean r2 = r2.c()
            if (r2 != 0) goto L_0x0050
            com.oplus.aiunit.vision.cph r2 = r1.n
            com.oplus.aiunit.vision.jt1<?> r4 = r2.d
            com.oplus.aiunit.vision.glb r4 = r4.i
            java.lang.String r4 = r4.f4628a
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L_0x0050
            int r4 = r1.getWidth()
            int r5 = r1.getPaddingStart()
            int r4 = r4 - r5
            int r5 = r1.getPaddingEnd()
            int r4 = r4 - r5
            com.oplus.aiunit.vision.jt1<?> r2 = r2.d
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r2 = r2.i()
            int r2 = r2.h
            if (r4 != r2) goto L_0x0050
            boolean r1 = r1.s
            if (r1 != 0) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r1 = 0
            goto L_0x0051
        L_0x0050:
            r1 = 1
        L_0x0051:
            if (r1 == 0) goto L_0x0058
            if (r7 == 0) goto L_0x0058
            r7.a()
        L_0x0058:
            com.oplus.gallery.business_lib.timeline.view.TimelineView r6 = r6.this$0
            com.oplus.aiunit.vision.cph r6 = r6.n
            com.oplus.aiunit.vision.jt1 r6 = r6.f(r0)
            if (r6 == 0) goto L_0x0065
            r6.u(r7)
        L_0x0065:
            if (r7 == 0) goto L_0x0076
            boolean r6 = r7.b()
            if (r6 != 0) goto L_0x0076
            r6 = 0
            java.lang.String r0 = "dataChangeLiveData.observe. diffResult not consumed."
            com.oplus.aiunit.vision.kg8.K(r3, r0, r6)
            r7.a()
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wfm.invoke(kotlin.Pair):void");
    }
}
