package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.r1m;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlaybackContract.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class ybh implements Observer, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ubh f12485a;

    public ybh(ubh ubh) {
        this.f12485a = ubh;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f12485a, ubh.class, "updatePlaybackInfo", "updatePlaybackInfo(Lcom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PlaybackInfo;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType;
        r1m.d m;
        qch qch = (qch) obj;
        ubh ubh = this.f12485a;
        if (!ubh.j) {
            if (qch != null) {
                double d = qch.j;
                r1m.d m2 = ubh.m();
                if (m2 == null) {
                    kg8.P("PlaybackContract", null, dch.INSTANCE, 2);
                    return;
                }
                PhotoItemViewData photoItemViewData = m2.f;
                boolean z2 = true;
                if (photoItemViewData == null || !photoItemViewData.n()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    kg8.i("PlaybackContract", cch.INSTANCE, 2);
                    return;
                }
                ThumbLineAdapter.ThumbLineVideoVH k = ubh.k(m2.f9245a);
                if (k == null) {
                    kg8.P("PlaybackContract", null, new fch(m2), 2);
                    return;
                }
                if (ubh.k && (m = ubh.m()) != null) {
                    ubh.n(m);
                }
                r1m.d m3 = ubh.m();
                if (m3 == null || (presentationType = m3.e) == null || !presentationType.isDetail()) {
                    z2 = false;
                }
                ubh.o(k, d, false, z2);
                return;
            }
            kg8.i("PlaybackContract", ech.INSTANCE, 2);
        }
    }
}
