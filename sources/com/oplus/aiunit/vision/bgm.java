package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bgm implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimelineViewModel f2361a;

    public /* synthetic */ bgm(TimelineViewModel timelineViewModel) {
        this.f2361a = timelineViewModel;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        boolean z;
        TimelineViewModel.b bVar = TimelineViewModel.U;
        TimelineViewModel timelineViewModel = this.f2361a;
        Intrinsics.checkNotNullParameter(timelineViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "configId");
        if (Intrinsics.areEqual("photo_view_present_type", str)) {
            kg8.c(timelineViewModel.getTag(), 3, TimelineViewModel.b0.INSTANCE);
            PhotoPresentType photoPresentType = PhotoPresentType.IMMERSE;
            if (bq4.f("photo_view_present_type", photoPresentType.value()) == photoPresentType.value()) {
                z = true;
            } else {
                z = false;
            }
            timelineViewModel.g.postValue(Boolean.valueOf(z));
            rcm.j.set(Boolean.valueOf(z));
        }
    }
}
