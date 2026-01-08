package com.oplus.aiunit.vision;

import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.cardview.COUICardView;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoGuidePagerAdapter;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ef8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3659a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ef8(Object obj, int i) {
        this.f3659a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3659a;
        Object obj = this.b;
        switch (i) {
            case 0:
                GLFrontBufferedRenderer.e((GLFrontBufferedRenderer) obj);
                return;
            case 1:
                CloudIOScheduler.i((CloudIOScheduler) obj);
                return;
            case 2:
                EditorLinearListView editorLinearListView = (EditorLinearListView) obj;
                if (editorLinearListView.g) {
                    editorLinearListView.setPositionInCenter(editorLinearListView.r);
                    return;
                } else {
                    editorLinearListView.scrollToPosition(editorLinearListView.r);
                    return;
                }
            case 3:
                pu5.a((qu5) obj);
                return;
            case 4:
                BestTakeChoosePopView bestTakeChoosePopView = (BestTakeChoosePopView) obj;
                int i2 = BestTakeChoosePopView.F;
                Intrinsics.checkNotNullParameter(bestTakeChoosePopView, "this$0");
                bestTakeChoosePopView.setVisibility(0);
                COUICardView cOUICardView = bestTakeChoosePopView.f;
                if (cOUICardView != null) {
                    cOUICardView.setAlpha(0.0f);
                    cOUICardView.setScaleX(0.9f);
                    cOUICardView.setScaleY(0.9f);
                    cOUICardView.setPivotX(((float) cOUICardView.getWidth()) / 2.0f);
                    cOUICardView.setPivotY(((float) cOUICardView.getHeight()) / 2.0f);
                    kg8.c("BestTakeChoosePopView", 3, new p12(cOUICardView));
                    bestTakeChoosePopView.C = new COUISpringAnimation(cOUICardView, COUIDynamicAnimation.SCALE_X);
                    bestTakeChoosePopView.D = new COUISpringAnimation(cOUICardView, COUIDynamicAnimation.SCALE_Y);
                    COUISpringForce finalPosition = new COUISpringForce().setBounce(0.3f).setResponse(0.3f).setFinalPosition(1.0f);
                    COUISpringAnimation cOUISpringAnimation = bestTakeChoosePopView.C;
                    if (cOUISpringAnimation != null) {
                        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                        cOUISpringAnimation.setSpring(finalPosition);
                    }
                    COUISpringAnimation cOUISpringAnimation2 = bestTakeChoosePopView.D;
                    if (cOUISpringAnimation2 != null) {
                        cOUISpringAnimation2.setMinimumVisibleChange(0.002f);
                        cOUISpringAnimation2.setSpring(finalPosition);
                    }
                    bestTakeChoosePopView.B = new COUISpringAnimation(cOUICardView, COUIDynamicAnimation.ALPHA);
                    COUISpringForce finalPosition2 = new COUISpringForce().setBounce(0.0f).setResponse(0.1f).setFinalPosition(1.0f);
                    COUISpringAnimation cOUISpringAnimation3 = bestTakeChoosePopView.B;
                    if (cOUISpringAnimation3 != null) {
                        cOUISpringAnimation3.setMinimumVisibleChange(0.00390625f);
                        cOUISpringAnimation3.setSpring(finalPosition2);
                    }
                    COUISpringAnimation cOUISpringAnimation4 = bestTakeChoosePopView.C;
                    if (cOUISpringAnimation4 != null) {
                        cOUISpringAnimation4.start();
                    }
                    COUISpringAnimation cOUISpringAnimation5 = bestTakeChoosePopView.D;
                    if (cOUISpringAnimation5 != null) {
                        cOUISpringAnimation5.start();
                    }
                    COUISpringAnimation cOUISpringAnimation6 = bestTakeChoosePopView.B;
                    if (cOUISpringAnimation6 != null) {
                        cOUISpringAnimation6.start();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                x40 x40 = (x40) obj;
                Intrinsics.checkNotNullParameter(x40, "this$0");
                g50.c(x40.c, x40.b);
                return;
            case 6:
                zg6 zg6 = (zg6) obj;
                zg6.getClass();
                zg6.K0(new cue(PasserbyState.DETECT_SUCCESS, null, null, null, true));
                return;
            case 7:
                int i3 = GroupPhotoGuidePagerAdapter.ViewHolder.b;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 8:
                SendMediaFragment sendMediaFragment = (SendMediaFragment) obj;
                int i4 = SendMediaFragment.j0;
                Intrinsics.checkNotNullParameter(sendMediaFragment, "this$0");
                sendMediaFragment.V = System.currentTimeMillis();
                ShareGalleryAdapter shareGalleryAdapter = sendMediaFragment.F;
                if (shareGalleryAdapter != null) {
                    shareGalleryAdapter.B();
                }
                kg8.i("SendMediaFragment", SendMediaFragment.g.INSTANCE, 2);
                return;
            default:
                SuperTextView superTextView = (SuperTextView) obj;
                int i5 = SuperTextView.V;
                Intrinsics.checkNotNullParameter(superTextView, "this$0");
                superTextView.f(false);
                superTextView.t.getContentView().setVisibility(0);
                superTextView.u.getContentView().setVisibility(0);
                return;
        }
    }
}
