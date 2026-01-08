package com.oplus.aiunit.vision;

import android.widget.LinearLayout;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainResultAdapter.kt */
/* loaded from: classes8.dex */
public final class q3c {

    /* renamed from: a  reason: collision with root package name */
    public final AIAskViewModel f8798a;
    public LinearLayout b;
    public List<? extends Reference> c = CollectionsKt.emptyList();

    public q3c(AIAskViewModel aIAskViewModel) {
        Intrinsics.checkNotNullParameter(aIAskViewModel, "mViewModel");
        this.f8798a = aIAskViewModel;
    }
}
