package com.oplus.aiunit.vision;

import android.os.DeadObjectException;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.feedbacka;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kt7 implements feedbacka.feedbackb, COUISegmentButtonLayout.OnSelectedSegmentChangeListener, x4m, haa, yda, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6462a;

    public /* synthetic */ kt7(Object obj) {
        this.f6462a = obj;
    }

    @Override // com.oplus.aiunit.vision.x4m
    public final List a() {
        String str;
        a aVar;
        TimelineViewModel timelineViewModel = (TimelineViewModel) this.f6462a;
        TimelineViewModel.b bVar = TimelineViewModel.U;
        Intrinsics.checkNotNullParameter(timelineViewModel, "this$0");
        e eVar = timelineViewModel.p;
        if (eVar == null || (aVar = eVar.e) == null || (str = aVar.f13679a.f12011a) == null) {
            str = "";
        }
        return CollectionsKt.listOf(str);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.r2.invoke$lambda$0((jle) this.f6462a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "insert DeadObjectException:" + ((DeadObjectException) this.f6462a);
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        String[] strArr = ekc.f3727a;
        kg8.I("MediaExpandParser", "isPortraitBlurPhoto crash file =" + que.b.a((String) this.f6462a));
    }

    @Override // com.customer.feedback.sdk.feedbacka.feedbackb
    public final void onResult(boolean z, String str, Object obj) {
        FeedbackHelper.Companion.uploadFeedbackToFms$lambda$7((FeedbackHelper.DataCallBack) this.f6462a, z, str, (String) obj);
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
    public final void onSelectedSegmentChange(int i, int i2, float f) {
        MapTravelTabFragment mapTravelTabFragment = (MapTravelTabFragment) this.f6462a;
        int i3 = MapTravelTabFragment.C0;
        Intrinsics.checkNotNullParameter(mapTravelTabFragment, "this$0");
        kg8.c("MapTravelTabFragment", 3, new h8c(i, i2, f));
        if (i == -1) {
            kg8.H("MapTravelTabFragment", 3, new i8c(i));
            return;
        }
        ViewPager2 viewPager2 = mapTravelTabFragment.h0;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i2);
        }
    }
}
