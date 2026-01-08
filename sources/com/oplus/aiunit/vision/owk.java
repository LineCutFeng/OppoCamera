package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.gwk;
import com.oplus.aiunit.vision.gy8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotGesture.kt */
@SourceDebugExtension({"SMAP\nSlotGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotGesture.kt\ncom/oplus/gallery/photopager/gesture/SlotGesture$gestureState$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1149:1\n1#2:1150\n*E\n"})
/* loaded from: classes10.dex */
public final class owk extends Lambda implements Function1<sz8, Unit> {
    final /* synthetic */ gwk this$0;

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ sz8 $changedState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sz8 sz8) {
            super(0);
            this.$changedState = sz8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onStateChanged] previous: " + this.$changedState.p + ", current: " + this.$changedState.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public owk(gwk gwk) {
        super(1);
        this.this$0 = gwk;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(sz8 sz8) {
        invoke(sz8);
        return Unit.INSTANCE;
    }

    public final void invoke(sz8 sz8) {
        Intrinsics.checkNotNullParameter(sz8, "changedState");
        gwk gwk = this.this$0;
        sz8.getClass();
        boolean booleanValue = ((Boolean) sz8.h.getValue(sz8, sz8.r[3])).booleanValue();
        if (booleanValue != gwk.c.k()) {
            gwk.j(new qwk(gwk, booleanValue));
        }
        if (!Intrinsics.areEqual(sz8.p, sz8.a())) {
            if (n85.f7485a.f5563a) {
                n85.e("SlotGesture", new a(sz8));
            }
            gy8 a2 = sz8.a();
            if (Intrinsics.areEqual(a2, gy8.h.h)) {
                gwk gwk2 = this.this$0;
                if (gwk2.s == null) {
                    gwk.d dVar = new gwk.d(gwk2.e.invoke().intValue(), gwk2.m, gwk2.c);
                    MotionEvent motionEvent = dVar.c;
                    if (motionEvent != null) {
                        motionEvent.recycle();
                    }
                    dVar.c = null;
                    MotionEvent motionEvent2 = dVar.d;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    dVar.d = null;
                    dVar.e(dVar.f4822a, dVar.b);
                    gwk2.s = dVar;
                    Unit unit = Unit.INSTANCE;
                }
            } else if (Intrinsics.areEqual(a2, gy8.g.h)) {
                gwk gwk3 = this.this$0;
                if (gwk3.t == null) {
                    gwk.c cVar = new gwk.c(gwk3.e.invoke().intValue(), gwk3.m, gwk3.c);
                    MotionEvent motionEvent3 = cVar.c;
                    if (motionEvent3 != null) {
                        motionEvent3.recycle();
                    }
                    cVar.c = null;
                    MotionEvent motionEvent4 = cVar.d;
                    if (motionEvent4 != null) {
                        motionEvent4.recycle();
                    }
                    cVar.d = null;
                    cVar.e(cVar.f4822a, cVar.b);
                    gwk3.t = cVar;
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                gwk.a aVar = this.this$0.s;
                if (aVar != null) {
                    aVar.a();
                }
                gwk gwk4 = this.this$0;
                gwk4.s = null;
                gwk.a aVar2 = gwk4.t;
                if (aVar2 != null) {
                    aVar2.a();
                }
                this.this$0.t = null;
            }
        }
    }
}
