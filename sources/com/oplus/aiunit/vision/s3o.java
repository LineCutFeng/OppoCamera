package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.area.WindowAreaControllerImpl;
import androidx.window.area.WindowAreaSessionCallback;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.core.protocol.AIObserver;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.gxc;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.foundation.ui.rotateclip.RotateClipFrameView;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuidePagerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s3o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9752a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s3o(Object obj, int i) {
        this.f9752a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9752a;
        Object obj = this.b;
        switch (i) {
            case 0:
                WindowAreaControllerImpl.transferActivityToWindowArea$lambda$1((WindowAreaSessionCallback) obj);
                return;
            case 1:
                AIProtocol.subscribe$lambda$6((AIObserver) obj);
                return;
            case 2:
                xf0.b((AlbumRecycleView) obj);
                return;
            case 3:
                oj ojVar = (oj) obj;
                int i2 = oj.i;
                Intrinsics.checkNotNullParameter(ojVar, "this$0");
                Function1<? super Integer, Unit> function1 = ojVar.f7124a;
                if (function1 != null) {
                    function1.invoke(1);
                    return;
                }
                return;
            case 4:
                w9d w9d = (w9d) obj;
                Intrinsics.checkNotNullParameter(w9d, "this$0");
                gxc.m(w9d, "result_error_get_service_null", null, new gxc.c("failed_external_dependencies_unsatisfied", "safeBoxService = null"), false, 10);
                return;
            case 5:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                Intrinsics.checkNotNullParameter(valueAnimator, "$this_apply");
                valueAnimator.cancel();
                return;
            case 6:
                r1m r1m = (r1m) obj;
                COUISpringInterpolator cOUISpringInterpolator = r1m.u;
                if (!r1m.z()) {
                    kg8.i("ThumbLineContract", k3m.INSTANCE, 2);
                    return;
                } else if (!r1m.G()) {
                    kg8.i("ThumbLineContract", l3m.INSTANCE, 2);
                    return;
                } else {
                    int t = r1m.t();
                    if (t == -1) {
                        kg8.i("ThumbLineContract", m3m.INSTANCE, 2);
                        return;
                    }
                    RecyclerView.ViewHolder findViewHolderForLayoutPosition = r1m.c.f5749a.findViewHolderForLayoutPosition(t);
                    if (findViewHolderForLayoutPosition == null) {
                        kg8.i("ThumbLineContract", new p3m(t), 2);
                        return;
                    }
                    r1m.s = false;
                    if (findViewHolderForLayoutPosition.itemView.isAccessibilityFocused()) {
                        kg8.i("ThumbLineContract", new n3m(t), 2);
                        return;
                    }
                    kg8.i("ThumbLineContract", new o3m(t), 2);
                    findViewHolderForLayoutPosition.itemView.performAccessibilityAction(64, null);
                    return;
                }
            case 7:
                int i3 = AIGraffitiGuidePagerAdapter.ViewHolder.c;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 8:
                EliminateSection eliminateSection = (EliminateSection) obj;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                eliminateSection.M0();
                return;
            case 9:
                DiySizeContentFragment.d.invoke$lambda$0((DiySizeContentFragment) obj);
                return;
            case 10:
                lt5 lt5 = (lt5) obj;
                Intrinsics.checkNotNullParameter(lt5, "$listener");
                lt5.b(new c5i(ProcessResultCode.FAIL_DOWNLOAD_MISSING_INFO));
                return;
            case 11:
                oq6 oq6 = (oq6) obj;
                RotateClipFrameView rotateClipFrameView = oq6.R;
                if (rotateClipFrameView != null) {
                    oq6.k.c(rotateClipFrameView.getRestoreState());
                    return;
                }
                return;
            case 12:
                ((MusicTrimFragment) obj).w.invalidateViews();
                return;
            case 13:
                int i4 = EditorActivity.p0;
                ((EditorActivity) obj).j0();
                return;
            default:
                ((TrackLayout) obj).n.setVisibility(0);
                return;
        }
    }
}
