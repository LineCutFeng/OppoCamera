package com.oplus.aiunit.vision;

import android.net.Uri;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dgm implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineViewModel f3263a;

    public /* synthetic */ dgm(TimelineViewModel timelineViewModel) {
        this.f3263a = timelineViewModel;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        TimelineViewModel.b bVar = TimelineViewModel.U;
        TimelineViewModel timelineViewModel = this.f3263a;
        Intrinsics.checkNotNullParameter(timelineViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Job unused = BuildersKt__Builders_commonKt.launch$default(timelineViewModel, Dispatchers.getIO().plus(new CoroutineName(vdo.a(new StringBuilder(), timelineViewModel.f13675a, ".contentChangedListener"))), null, new TimelineViewModel.g(timelineViewModel, aVar, null), 2, null);
    }
}
