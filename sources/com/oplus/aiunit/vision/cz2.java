package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.os.Messenger;
import android.text.TextUtils;
import android.view.Display;
import android.widget.ImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.graphics.lowlatency.CanvasFrontBufferedRenderer;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.z8j;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.concisephotopage.ui.section.masktips.PhotoConciseMaskTipsSection;
import com.oplus.gallery.concisephotopage.ui.section.masktips.activity.ConciseMaskTipsActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextView;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoMenuAdapter;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import com.oplus.gallery.timelinepage.childview.TimelineEmptyView;
import com.oplus.gallery.timelinepage.childview.TimelineFrameLayout;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.gallery.timelinepage.header.TimelineHeaderLayout;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.widget.EditorPipEditRectView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class cz2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3053a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz2(Object obj, int i) {
        this.f3053a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        h6i h6i;
        boolean z;
        boolean z2;
        Display display;
        PhotoReactiveFoldViewModel.FoldStatus foldStatus = null;
        String str = null;
        switch (this.f3053a) {
            case 0:
                CanvasFrontBufferedRenderer.releaseInternal$lambda$22((Function0) this.b);
                return;
            case 1:
                RecyclerViewFastScroller.a((RecyclerViewFastScroller) this.b);
                return;
            case 2:
                z8j.c.a.a((z8j) this.b);
                return;
            case 3:
                ay5 ay5 = (ay5) this.b;
                Intrinsics.checkNotNullParameter(ay5, "this$0");
                if (!ay5.f2141a.isDetached()) {
                    Fragment fragment = ay5.f2141a;
                    if (!fragment.isDetached()) {
                        FragmentActivity activity = fragment.getActivity();
                        if (activity == null || activity.isDestroyed()) {
                            objArr = null;
                        } else {
                            objArr = 1;
                        }
                        if (objArr != null && !activity.isFinishing()) {
                            h6i h6i2 = ay5.f;
                            if (h6i2 == null) {
                                h6i.a aVar = new h6i.a(activity, true);
                                COUIThemeOverlay.getInstance().applyThemeOverlays(aVar.c());
                                aVar.e(false);
                                aVar.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new xx5(ay5, 0));
                                aVar.j(ay5.b);
                                aVar.h(new zx5(ay5));
                                aVar.g(new yx5(ay5, 0));
                                aVar.e = ay5.g;
                                h6i k = aVar.a();
                                k.k();
                                ay5.f = k;
                            } else if ((!h6i2.f()) && (h6i = ay5.f) != null) {
                                h6i.k();
                            }
                        }
                    }
                    ay5.d = System.currentTimeMillis();
                    return;
                }
                return;
            case 4:
                PhotoConciseMaskTipsSection photoConciseMaskTipsSection = (PhotoConciseMaskTipsSection) this.b;
                boolean z3 = photoConciseMaskTipsSection.i;
                String str2 = photoConciseMaskTipsSection.k;
                if (z3) {
                    kg8.i(str2, kef.INSTANCE, 2);
                    return;
                }
                PhotoReactiveFoldViewModel.b value = photoConciseMaskTipsSection.f.d.getValue();
                if (value != null) {
                    foldStatus = value.b;
                }
                if (foldStatus != null) {
                    z = foldStatus.isClosed();
                } else {
                    z = true;
                }
                if (z) {
                    kg8.i(str2, lef.INSTANCE, 2);
                    return;
                }
                PhotoReactiveFoldViewModel.a value2 = photoConciseMaskTipsSection.f.e.getValue();
                if (value2 != null) {
                    z2 = value2.a();
                } else {
                    z2 = true;
                }
                if (z2) {
                    kg8.i(str2, mef.INSTANCE, 2);
                    return;
                }
                FragmentActivity activity2 = ((PhotoFragment) photoConciseMaskTipsSection.f13946a.w1()).getActivity();
                if (activity2 == null) {
                    kg8.i(str2, new oef(photoConciseMaskTipsSection), 2);
                    return;
                }
                PhotoReactiveFoldViewModel.a value3 = photoConciseMaskTipsSection.f.e.getValue();
                if (value3 == null || (display = value3.b) == null) {
                    kg8.i(str2, pef.INSTANCE, 2);
                    return;
                }
                Messenger messenger = new Messenger(photoConciseMaskTipsSection.g);
                kg8.i(str2, new nef(messenger), 2);
                Intent intent = new Intent(activity2, ConciseMaskTipsActivity.class);
                intent.addFlags(268435456);
                intent.addFlags(134217728);
                intent.putExtra("remoteMessenger", messenger);
                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                makeBasic.setLaunchDisplayId(display.getDisplayId());
                activity2.startActivity(intent, makeBasic.toBundle());
                photoConciseMaskTipsSection.i = true;
                return;
            case 5:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) this.b;
                int i = PhotoCastingDeviceListDialog.e.b;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.y.start();
                return;
            case 6:
                itf.a((c) this.b);
                return;
            case 7:
                CaptionTextView captionTextView = (CaptionTextView) this.b;
                int i2 = CaptionTextView.t;
                Intrinsics.checkNotNullParameter(captionTextView, "this$0");
                CaptionTextView.t(captionTextView, false, 3);
                return;
            case 8:
                bj6 bj6 = (bj6) this.b;
                Intrinsics.checkNotNullParameter(bj6, "this$0");
                EditorLinearListView editorLinearListView = bj6.o;
                if (editorLinearListView != null) {
                    editorLinearListView.setEnabled(true);
                }
                ImageButton imageButton = bj6.E;
                if (imageButton != null) {
                    imageButton.setEnabled(true);
                }
                GroupPhotoMenuAdapter groupPhotoMenuAdapter = bj6.O;
                if (groupPhotoMenuAdapter != null) {
                    groupPhotoMenuAdapter.W(true);
                }
                bj6.W0(bj6.U);
                return;
            case 9:
                ((BaseActivity) this.b).b0();
                return;
            case 10:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) this.b;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                TimelineEmptyView timelineEmptyView = timelineTabFragment.l1;
                if (timelineEmptyView != null) {
                    timelineEmptyView.e(timelineTabFragment.P1);
                }
                if (!(timelineTabFragment.P1 instanceof r67)) {
                    SyncStateInfo syncStateInfo = timelineTabFragment.P1;
                    if (syncStateInfo != null) {
                        str = syncStateInfo.f13551a;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        TimelineFrameLayout timelineFrameLayout = timelineTabFragment.i1;
                        if (timelineFrameLayout != null) {
                            TimelineFrameLayout.w(timelineFrameLayout, true, false, 6);
                        }
                        TimelineHeaderLayout timelineHeaderLayout = timelineTabFragment.j1;
                        if (timelineHeaderLayout != null) {
                            SyncStateInfo syncStateInfo2 = timelineTabFragment.P1;
                            TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = timelineHeaderLayout.f15597a;
                            if (timeLineHeaderCloudSyncTipsContainer != null) {
                                timeLineHeaderCloudSyncTipsContainer.k(syncStateInfo2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                TimelineFrameLayout timelineFrameLayout2 = timelineTabFragment.i1;
                if (timelineFrameLayout2 != null) {
                    TimelineFrameLayout.w(timelineFrameLayout2, false, false, 6);
                    return;
                }
                return;
            default:
                EditorPreviewView.a aVar2 = (EditorPreviewView.a) ((EditorPipEditRectView) this.b).n;
                aVar2.getClass();
                boolean z4 = EditorPreviewView.A;
                EditorPreviewView editorPreviewView = EditorPreviewView.this;
                EditorPipEditRectView editorPipEditRectView = editorPreviewView.f;
                if (editorPipEditRectView != null) {
                    editorPipEditRectView.B = null;
                    editorPipEditRectView.l = null;
                    editorPipEditRectView.w = null;
                    editorPipEditRectView.invalidate();
                }
                editorPreviewView.r = null;
                editorPreviewView.v = null;
                PointF pointF = editorPreviewView.u;
                pointF.x = -1.0f;
                pointF.y = -1.0f;
                return;
        }
    }
}
