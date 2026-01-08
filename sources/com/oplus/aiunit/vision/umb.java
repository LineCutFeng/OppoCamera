package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LiftAndShift.kt */
/* loaded from: classes9.dex */
public final class umb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wmb f10882a;

    public umb(vca vca) {
        Intrinsics.checkNotNullParameter(vca, "lnSCallBack");
        this.f10882a = new wmb(vca);
    }

    public final opb a(LnSDetectStatus lnSDetectStatus, Size size, List<prb> list) {
        Intrinsics.checkNotNullParameter(lnSDetectStatus, "lnSDetectStatus");
        return this.f10882a.d(lnSDetectStatus, size, list);
    }
}
