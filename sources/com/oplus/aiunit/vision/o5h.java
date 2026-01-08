package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.timelinepage.presentation.PickedDayPresentation;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayRemain2MyPhotoStrategy.kt */
/* loaded from: classes10.dex */
public final class o5h implements rna {

    /* renamed from: a  reason: collision with root package name */
    public final TimelineViewModel f7895a;

    public o5h(TimelineViewModel timelineViewModel) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "viewModel");
        this.f7895a = timelineViewModel;
    }

    @Override // com.oplus.aiunit.vision.rna
    public final Pair<Integer, Integer> a(int i, jt1<?> jt1, jt1<?> jt12) {
        int i2;
        String id;
        Intrinsics.checkNotNullParameter(jt1, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(jt12, TypedValues.TransitionType.S_TO);
        int a0 = ((b5h) ((PickedDayPresentation) jt1).i()).a0(i);
        vam p = jt1.p(a0);
        if (p == null || (id = p.getId()) == null) {
            i2 = -1;
        } else {
            i2 = this.f7895a.M(jt12.i.f4628a, id);
            zr2.e(bl2.a("syncPositionAndFindFocusIndex, index: ", a0, "->", i2, ", anchorPath="), id, "PickedDayRemain2MyPhotoStrategy", null);
        }
        return new Pair<>(Integer.valueOf(a0), Integer.valueOf(i2));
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
