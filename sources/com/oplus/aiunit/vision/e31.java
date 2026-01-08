package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.coloros.gallery3d.app.manager.AppModule;
import com.heytap.cloudkit.libsync.cloudswitch.report.CloudSwitchReportManager;
import com.heytap.cloudkit.libsync.space.CloudInfoQueryUtil;
import com.oplus.aiunit.vision.jq5;
import com.oplus.cast.service.sdk.IHeyCastService;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.Event;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView;
import com.oplus.gallery.timelinepage.TimelineModule;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortUIController;
import com.oplus.gallery.videoeditorpage.video.business.sort.SortMenuDataAdapter;
import com.oplus.gallery.videoeditorpage.widget.HorizontalListView;
import com.oplus.linker.api.DisplayDevice;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3523a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e31(Object obj, int i) {
        this.f3523a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oy9 oy9;
        DisplayDevice displayDevice;
        String str;
        String str2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        int i3 = this.f3523a;
        boolean z4 = true;
        Object obj = this.b;
        switch (i3) {
            case 0:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                wid.f11707a.b(new q41(appModule));
                return;
            case 1:
                CloudSwitchReportManager.b((CloudSwitchReportManager) obj);
                return;
            case 2:
                CloudInfoQueryUtil.a((r6a) obj);
                return;
            case 3:
                hy9 hy9 = (hy9) obj;
                IntRange intRange = hy9.O;
                Intrinsics.checkNotNullParameter(hy9, "this$0");
                kg8.e("HeyOafCast", "startOContent connectedDevice=" + hy9.c, null);
                t5a t5a = hy9.c;
                if (t5a instanceof oy9) {
                    oy9 = (oy9) t5a;
                } else {
                    oy9 = null;
                }
                if (oy9 != null && (displayDevice = oy9.f8273a) != null) {
                    o73 o73 = new o73();
                    o73.f7918a = displayDevice.getName();
                    o73.b = displayDevice.getmIpAddress();
                    o73.c = displayDevice.getmIpAddress();
                    o73.d = displayDevice.getmIpPort();
                    try {
                        Result.Companion companion = Result.Companion;
                        String str3 = displayDevice.getmDeviceId();
                        Intrinsics.checkNotNullExpressionValue(str3, "getmDeviceId(...)");
                        o73.j = Integer.parseInt(str3);
                        Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    y5a y5a = hy9.g;
                    if (y5a != null) {
                        str = y5a.a(0);
                    } else {
                        str = null;
                    }
                    if (str == null || (!t0d.j(str) && !t0d.n(str))) {
                        z4 = false;
                    }
                    if (t0d.n(str)) {
                        str2 = "video";
                    } else {
                        str2 = "image";
                    }
                    StringBuilder sb = new StringBuilder("startOContent DisplayDevice=");
                    sb.append(displayDevice);
                    sb.append(" CastDevice=");
                    sb.append(o73);
                    sb.append(" mediaTypeValid=");
                    sb.append(z4);
                    sb.append(" sceneType=");
                    sb.append(str2);
                    sb.append(" canSynergyOperate=");
                    k3c.a(sb, hy9.A, "HeyOafCast", null);
                    if (!z4 || !hy9.A) {
                        kg8.e("HeyOafCast", "startOContent res is null", null);
                        t5a t5a2 = hy9.c;
                        if (t5a2 != null) {
                            hy9.a(4, t5a2, 2);
                        }
                        StringBuilder a2 = ddo.a("mediaTypeValid=", z4, " canSynergyOperate=");
                        a2.append(hy9.A);
                        String sb2 = a2.toString();
                        Intrinsics.checkNotNullParameter(sb2, "errorMsg");
                        ynm.c(kom.b, "2006022003", "2006022", null, false, new l83("2", sb2), 12);
                        return;
                    }
                    hy9.y = 5;
                    Bundle bundle = hy9.o;
                    ox9 ox9 = hy9.p;
                    ox9.getClass();
                    Log.d("CastClientManager", "startOContent ");
                    IHeyCastService iHeyCastService = ox9.l;
                    if (iHeyCastService == null) {
                        Log.e("CastClientManager", "startOContent mService == null");
                    } else {
                        try {
                            iHeyCastService.startOContent(fq4.a(o73), str2, bundle);
                        } catch (RemoteException e) {
                            Log.e("CastClientManager", "e:" + e.getLocalizedMessage());
                        }
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new j83("manual_change_to_o_content_count_key", null), 3, null);
                    return;
                }
                return;
            case 4:
                PhotoPlaybackSection photoPlaybackSection = (PhotoPlaybackSection) obj;
                int i4 = PhotoPlaybackSection.B;
                Intrinsics.checkNotNullParameter(photoPlaybackSection, "this$0");
                PhotoPageManagementViewModel.PageTransitionState value = photoPlaybackSection.D().S().C.getValue();
                if (value == null || !value.isExiting()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && photoPlaybackSection.b.getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                    View view = photoPlaybackSection.i;
                    if (view == null) {
                        kg8.i("PhotoPlaybackSection", PhotoPlaybackSection.g.INSTANCE, 2);
                        return;
                    }
                    g31 g31 = photoPlaybackSection.s;
                    view.removeCallbacks(g31);
                    View view2 = photoPlaybackSection.i;
                    if (view2 != null) {
                        view2.post(g31);
                    }
                    PhotoFragment photoFragment = (PhotoFragment) photoPlaybackSection.f13946a.w1();
                    photoFragment.getClass();
                    photoFragment.y(0);
                    boolean o1 = photoFragment.o1();
                    boolean W = photoFragment.W();
                    if (!o1 || !W) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        i = photoFragment.O0(true);
                    } else {
                        i = 0;
                    }
                    if (z2) {
                        i2 = photoFragment.k1(true);
                    } else {
                        i2 = 0;
                    }
                    ViewGroup viewGroup = photoPlaybackSection.h;
                    if (viewGroup == null || i != viewGroup.getPaddingLeft()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        ViewGroup viewGroup2 = photoPlaybackSection.h;
                        if (viewGroup2 == null || i2 != viewGroup2.getPaddingRight()) {
                            z4 = false;
                        }
                        if (z4) {
                            return;
                        }
                    }
                    ViewGroup viewGroup3 = photoPlaybackSection.h;
                    if (viewGroup3 != null) {
                        viewGroup3.setPadding(i, viewGroup3.getPaddingTop(), i2, viewGroup3.getPaddingBottom());
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ba7 ba7 = (ba7) obj;
                Intrinsics.checkNotNullParameter(ba7, "this$0");
                ba7.d();
                return;
            case 6:
                RangeBarView rangeBarView = (RangeBarView) obj;
                int i5 = RangeBarView.z;
                Intrinsics.checkNotNullParameter(rangeBarView, "this$0");
                rangeBarView.b(Event.ANIM_TO_NORMAL);
                return;
            case 7:
                qt6 qt6 = (qt6) obj;
                Intrinsics.checkNotNullParameter(qt6, "this$0");
                mq5 mq5 = qt6.E;
                if (mq5 != null) {
                    View A0 = qt6.A0();
                    kq5 kq5 = mq5.c;
                    if (kq5 != null) {
                        kq5.g = A0;
                        vnb vnb = ((jq5.a) kq5.h.getValue()).f5998a;
                        if (vnb != null) {
                            an1.n(vnb);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                TimelineModule timelineModule = (TimelineModule) obj;
                Intrinsics.checkNotNullParameter(timelineModule, "this$0");
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new jcm(timelineModule, null), 2, null);
                return;
            default:
                EditorSortUIController editorSortUIController = (EditorSortUIController) obj;
                SortMenuDataAdapter sortMenuDataAdapter = (SortMenuDataAdapter) editorSortUIController.t.getAdapter();
                if (sortMenuDataAdapter == null) {
                    kg8.G(3, "EditorSortUIController", "[calculateMenuInCenter] mHorizontalListView.post: adapter is null");
                    return;
                }
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    ArrayList<Integer> arrayList = sortMenuDataAdapter.g;
                    if (i6 < arrayList.size()) {
                        i7 += arrayList.get(i6).intValue();
                        i6++;
                    } else {
                        int decorationOffset = editorSortUIController.t.getDecorationOffset() + i7;
                        int width = editorSortUIController.t.getWidth();
                        if (decorationOffset < width) {
                            int i8 = (width - decorationOffset) / 2;
                            HorizontalListView horizontalListView = editorSortUIController.t;
                            horizontalListView.setPadding(i8, horizontalListView.getPaddingTop(), i8, editorSortUIController.t.getPaddingBottom());
                        }
                        editorSortUIController.t.setVisibility(0);
                        return;
                    }
                }
        }
    }
}
