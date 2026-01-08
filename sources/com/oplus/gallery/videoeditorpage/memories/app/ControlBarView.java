package com.oplus.gallery.videoeditorpage.memories.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.ae6;
import com.oplus.aiunit.vision.au6;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpa;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.mo6;
import com.oplus.aiunit.vision.te6;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;

/* loaded from: classes11.dex */
public class ControlBarView extends FrameLayout implements te6.b {

    /* renamed from: a  reason: collision with root package name */
    public ae6 f15645a;
    public mo6 b;
    public a c;
    public kpa d;
    public gao e;
    public AppUiResponder.b f;
    public int g;
    public ViewGroup h;
    public View i;

    /* loaded from: classes11.dex */
    public interface a {
        void onCancelClick(View view);
    }

    public ControlBarView(Context context) {
        this(context, null);
    }

    public final void a(ae6 ae6) {
        boolean z;
        boolean z2;
        if (ae6 != null) {
            ae6 ae62 = this.f15645a;
            boolean z3 = true;
            if (ae62 != null) {
                if (ae62.equals(ae6)) {
                    kg8.d("ControlBarView", "changeState same state mCurrentState = " + this.f15645a + ", state = " + ae6);
                    return;
                }
                kg8.d("ControlBarView", "changeState hide mCurrentState = " + this.f15645a + ", state = " + ae6);
                this.f15645a.d.h(true);
                this.f15645a.s();
            }
            ae6 ae63 = this.f15645a;
            if (ae63 != null) {
                ae63.getClass();
                if (ae63 instanceof au6) {
                    z = true;
                    this.f15645a = ae6;
                    boolean z4 = ae6 instanceof au6;
                    if (kw6.t(getAppUiConfig()) || (!z && !z4)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (kw6.t(getAppUiConfig()) || !z) {
                        z3 = false;
                    }
                    ae6.D(z2, z3);
                    ae6.d.u = this;
                }
            }
            z = false;
            this.f15645a = ae6;
            boolean z4 = ae6 instanceof au6;
            if (kw6.t(getAppUiConfig())) {
            }
            z2 = false;
            if (kw6.t(getAppUiConfig())) {
            }
            z3 = false;
            ae6.D(z2, z3);
            ae6.d.u = this;
        }
    }

    public final boolean b() {
        kg8.e("ControlBarView", "isPreviewState mCurrentState = " + this.f15645a + ", mFirstEnterState = " + this.b, null);
        ae6 ae6 = this.f15645a;
        if (ae6 == null || !ae6.equals(this.b)) {
            return false;
        }
        return true;
    }

    public AppUiResponder.b getAppUiConfig() {
        return this.f;
    }

    public ae6 getCurrentEditor() {
        return this.f15645a;
    }

    public ViewGroup getEditorVideoView() {
        return this.h;
    }

    public kpa getEngineManager() {
        return this.d;
    }

    public View getTimeSeekBar() {
        return this.i;
    }

    public int getToolBarContainerPadding() {
        return this.g;
    }

    public gao getZoomWindowManager() {
        return this.e;
    }

    public void setActionDoneEnable(boolean z) {
        ae6 ae6 = this.f15645a;
        if (ae6 != null) {
            ae6.C(z);
        }
    }

    public void setCancelDoneClickListener(a aVar) {
        this.c = aVar;
    }

    public void setEditorVideoView(ViewGroup viewGroup) {
        this.h = viewGroup;
    }

    public void setEngineManager(kpa kpa) {
        this.d = kpa;
    }

    public void setTimeSeekBar(View view) {
        this.i = view;
    }

    public void setToolBarContainerPadding(int i) {
        this.g = i;
    }

    public void setZoomWindowManager(gao gao) {
        this.e = gao;
    }

    public ControlBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControlBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.g = 0;
    }
}
