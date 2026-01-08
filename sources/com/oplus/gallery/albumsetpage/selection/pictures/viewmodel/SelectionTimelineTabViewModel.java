package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.rkd;
import com.oplus.aiunit.vision.sla;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionTimelineTabViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionTimelineTabViewModel;", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimeNodeViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class SelectionTimelineTabViewModel extends TimeNodeViewModel {
    public final String a0 = "SelectionTimelineTab";
    public final rkd b0 = new rkd();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionTimelineTabViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimeNodeViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.a0;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel
    public sla<fue> getSelectionModel() {
        return this.b0;
    }
}
