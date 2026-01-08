package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import com.oplus.gallery.videoeditorpage.widget.RuleScrollerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorTransformUIController.kt */
@SourceDebugExtension({"SMAP\nEditorTransformUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorTransformUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/transform/EditorTransformUIController$rotateRulerChangeListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
/* loaded from: classes11.dex */
public final class ru6 implements RuleScrollerView.a {

    /* renamed from: a  reason: collision with root package name */
    public int f9627a;
    public final /* synthetic */ EditorTransformUIController b;

    public ru6(EditorTransformUIController editorTransformUIController) {
        this.b = editorTransformUIController;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.a
    public final void a() {
        boolean z;
        EditorTransformUIController editorTransformUIController = this.b;
        RuleScrollerView l0 = editorTransformUIController.l0();
        AnimatorSet animatorSet = l0.h0;
        if ((animatorSet == null || !animatorSet.isRunning()) && !l0.t0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            RotateClipFrameView k0 = editorTransformUIController.k0();
            k0.getClass();
            RotateClipFrameView.u(k0, false, new r5j(k0), 1);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.a
    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        if (z) {
            EditorTransformUIController editorTransformUIController = this.b;
            EditorTransformVM m0 = editorTransformUIController.m0();
            double highPrecisionValue = (double) editorTransformUIController.l0().getHighPrecisionValue();
            if (!m0.E()) {
                kg8.H("EditorTransformVM", 3, new qv6(m0));
            } else {
                kg8.c("EditorTransformVM", 3, new rv6(highPrecisionValue));
                MutableLiveData<Double> mutableLiveData = m0.f;
                if (!Intrinsics.areEqual(mutableLiveData.getValue(), highPrecisionValue)) {
                    Double value = mutableLiveData.getValue();
                    if (value == null) {
                        value = Double.valueOf(0.0d);
                    }
                    float doubleValue = (float) (highPrecisionValue - value.doubleValue());
                    float f = m0.t;
                    rsh rsh = (rsh) m0.c;
                    rsh.getClass();
                    kg8.c("PreviewAnimControllerImpl", 3, new cth(doubleValue, f, false));
                    mx0 mx0 = rsh.d;
                    mx0.j(doubleValue, f);
                    mx0.e();
                    mutableLiveData.setValue(Double.valueOf(highPrecisionValue));
                }
            }
            Integer valueOf = Integer.valueOf(editorTransformUIController.l0().getScrollerIndex());
            if (valueOf.intValue() != this.f9627a) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                valueOf = null;
            }
            if (valueOf != null) {
                this.f9627a = valueOf.intValue();
                Context context = editorTransformUIController.c;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s686946095(...)");
                VibratorUtils.e(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
            RuleScrollerView l0 = editorTransformUIController.l0();
            AnimatorSet animatorSet = l0.h0;
            if ((animatorSet == null || !animatorSet.isRunning()) && !l0.t0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                RotateClipFrameView k0 = editorTransformUIController.k0();
                k0.getClass();
                RotateClipFrameView.u(k0, false, new r5j(k0), 1);
            } else if (editorTransformUIController.l0().t0) {
                editorTransformUIController.k0().y();
                editorTransformUIController.k0().z();
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.a
    public final void d() {
        EditorTransformVM m0 = this.b.m0();
        if (!m0.E()) {
            kg8.H("EditorTransformVM", 3, new uv6(m0));
        } else {
            m0.t = ((rsh) m0.c).d.b.f.getScale();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.RuleScrollerView.a
    public final boolean f() {
        return !Intrinsics.areEqual(this.b.m0().q.getValue(), Boolean.TRUE);
    }
}
