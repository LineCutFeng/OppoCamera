package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import com.oplus.aiunit.vision.sxk;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntProgression;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public abstract class vxk {
    public static final sxk[] c = {sxk.c.b, sxk.b.b, sxk.f.b, sxk.e.b, sxk.a.b, sxk.d.b};

    /* renamed from: a  reason: collision with root package name */
    public final ved<sxk> f11458a;
    public sxk b;

    /* compiled from: StateMachine.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<sxk, CharSequence> {
        final /* synthetic */ vxk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vxk vxk) {
            super(1);
            this.this$0 = vxk;
        }

        public final CharSequence invoke(sxk sxk) {
            Intrinsics.checkNotNullParameter(sxk, "it");
            return this.this$0.d(sxk) ? "■" : "□";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.aiunit.vision.ved<com.oplus.aiunit.vision.sxk> */
    /* JADX WARN: Multi-variable type inference failed */
    public vxk() {
        Object[] copyOf = Arrays.copyOf(c, 6);
        Intrinsics.checkNotNullParameter(copyOf, "states");
        ved<sxk> ved = new ved<>();
        for (Object obj : copyOf) {
            ved.b(obj, false);
        }
        this.f11458a = ved;
        this.b = b();
        ved.b(sxk.c.b, true);
    }

    public final sxk b() {
        IntProgression fromClosedRange = IntProgression.Companion.fromClosedRange(5, 0, -1);
        int first = fromClosedRange.getFirst();
        int last = fromClosedRange.getLast();
        int step = fromClosedRange.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                sxk sxk = c[first];
                if (!d(sxk)) {
                    if (first == last) {
                        break;
                    }
                    first += step;
                } else {
                    return sxk;
                }
            }
        }
        n85.f("SlotStateMachine", "Something wrong here, at least IDLE is ON", null);
        return sxk.c.b;
    }

    public final sxk c() {
        sxk[] sxkArr = c;
        for (int i = 0; i < 6; i++) {
            sxk sxk = sxkArr[i];
            sxk b = sxk.b(1);
            Intrinsics.checkNotNullParameter(b, "<this>");
            if (true ^ this.f11458a.a(b)) {
                return sxk;
            }
            if (Intrinsics.areEqual(sxk, ArraysKt.last(sxkArr))) {
                return (sxk) ArraysKt.last(sxkArr);
            }
        }
        n85.f("SlotStateMachine", "Something wrong here, at least IDLE is ON", null);
        return sxk.c.b;
    }

    public final boolean d(sxk sxk) {
        Intrinsics.checkNotNullParameter(sxk, "<this>");
        return this.f11458a.a(sxk);
    }

    public final void e(sxk sxk) {
        Intrinsics.checkNotNullParameter(sxk, "transferTo");
        r4o r4o = (r4o) this;
        Intrinsics.checkNotNullParameter(sxk, "transferTo");
        r4o.i.offer(new r4o.e(sxk));
        r4o.h();
    }

    public String toString() {
        return gc7.a("SlotStateMachine(actualState: ", ArraysKt___ArraysKt.joinToString$default(c, "-", "[", "]", 0, (CharSequence) null, new a(this), 24, (Object) null), ')');
    }
}
