package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.oq6;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import kotlin.jvm.functions.Function0;

/* compiled from: EditorRotateClipUIController.java */
/* loaded from: classes10.dex */
public final class lq6 implements RuleScrollerView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oq6 f6874a;

    public lq6(oq6 oq6) {
        this.f6874a = oq6;
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        float f;
        if (z) {
            this.f6874a.C0(i);
            float highPrecisionValue = this.f6874a.n.getHighPrecisionValue();
            oq6 oq6 = this.f6874a;
            float f2 = highPrecisionValue - oq6.T;
            oq6.T = highPrecisionValue;
            oq6.a aVar = oq6.S;
            aVar.getClass();
            kg8.e("EditorRotateClipUIController", "onRotateDegreeChanged " + f2, null);
            cy8 A0 = oq6.this.A0();
            synchronized (aVar) {
                f = aVar.f8166a;
            }
            if (A0 != null) {
                synchronized (A0) {
                    kg8.f("GestureAnimator", null, new Function0(f2, f) { // from class: com.oplus.aiunit.vision.px8
                        public final /* synthetic */ float b;
                        public final /* synthetic */ float c;

                        {
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float degree;
                            cy8 cy8 = cy8.this;
                            float f3 = this.b;
                            float f4 = this.c;
                            cy8.getClass();
                            Object[] objArr = new Object[3];
                            objArr[0] = Float.valueOf(f3);
                            synchronized (cy8) {
                                degree = cy8.j.getDegree();
                            }
                            objArr[1] = Float.valueOf(degree);
                            objArr[2] = Float.valueOf(f4);
                            return String.format("[rotateWithResize] delta degree is %f°, degree is %f°, reference scale is %f", objArr);
                        }
                    });
                    synchronized (A0) {
                        A0.K.l = false;
                        A0.G(f2, A0.q.centerX(), A0.q.centerY());
                    }
                }
                float x = f / A0.x();
                if (x > 1.0f) {
                    x = 1.0f;
                }
                A0.H(x);
                A0.L();
            }
            oq6.this.E0();
            int scrollerIndex = this.f6874a.n.getScrollerIndex();
            oq6 oq62 = this.f6874a;
            if (scrollerIndex != oq62.U) {
                oq62.U = scrollerIndex;
                VibratorUtils.e(oq62.c, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void d() {
        oq6 oq6 = this.f6874a;
        oq6.T = oq6.n.getHighPrecisionValue();
        oq6.a aVar = this.f6874a.S;
        aVar.getClass();
        kg8.e("EditorRotateClipUIController", "onRotateDegreeStart", null);
        cy8 A0 = oq6.this.A0();
        if (A0 != null) {
            synchronized (aVar) {
                if (aVar.b) {
                    aVar.f8166a = A0.x();
                    aVar.b = false;
                }
            }
            RectF clipFrameRect = oq6.this.R.getClipFrameRect();
            A0.P(clipFrameRect.left, clipFrameRect.top, clipFrameRect.right, clipFrameRect.bottom);
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        oq6 oq6 = this.f6874a;
        oq6.z0();
        return !oq6.A0().A();
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void S(int i) {
    }
}
