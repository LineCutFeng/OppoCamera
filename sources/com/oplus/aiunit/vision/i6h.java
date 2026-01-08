package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.Calendar;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* compiled from: PickedMonthTitle2PickedDayStrategy.kt */
/* loaded from: classes10.dex */
public final class i6h implements rna {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineViewModel f5371a;

    public i6h(TimelineViewModel timelineViewModel) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        this.f5371a = timelineViewModel;
    }

    @Override // com.oplus.aiunit.vision.rna
    public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
        long j;
        IntRange intRange;
        long j2;
        int i2;
        Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
        vam e = jt1.n().e(i);
        if (e == null) {
            return new Pair<>(-1, -1);
        }
        long j3 = 0;
        ExtraMap extraMap = e.f;
        if (extraMap != null) {
            j = extraMap.getLong("dateTakenInMs", 0);
        } else {
            j = 0;
        }
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        String date = instance.getTime().toString();
        Intrinsics.checkNotNullExpressionValue(date, "toString(...)");
        instance.set(instance.get(1), instance.get(2) + 1, 1, 0, 0, 0);
        instance.setTimeInMillis(instance.getTimeInMillis() - ((long) 3600000));
        kg8.e("TIMELINE.PickedMonthTitle2PickedDayStrategy", "getLastDayTimeInSameMonth. inputTime=" + date + ", outputTime=" + instance.getTime(), null);
        gam f = jt12.n().f(instance.getTimeInMillis());
        if (f == null || (intRange = f.e) == null) {
            return new Pair<>(-1, -1);
        }
        String str = jt12.i.f4628a;
        int last = intRange.getLast();
        TimelineViewModel timelineViewModel = this.f5371a;
        qlc N = timelineViewModel.N(last, str);
        if (N != null) {
            j2 = N.q();
        } else {
            j2 = 0;
        }
        qlc N2 = timelineViewModel.N(intRange.getFirst(), jt12.i.f4628a);
        if (N2 != null) {
            j3 = N2.q();
        }
        if (MathKt.getSign(j2 - j3) > 0) {
            i2 = intRange.getLast();
        } else {
            i2 = intRange.getFirst();
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.oplus.aiunit.vision.rna
    public final void b(jt1<?> jt1, int i, jt1<?> jt12, int i2) {
        Intrinsics.checkNotNullParameter(jt1, "fromPresentation");
        Intrinsics.checkNotNullParameter(jt12, "toPresentation");
        if (i2 > -1) {
            jt12.i().R(i2);
        }
    }
}
