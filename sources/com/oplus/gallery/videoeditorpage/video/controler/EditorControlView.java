package com.oplus.gallery.videoeditorpage.video.controler;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.do6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.is6;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.p87;
import com.oplus.aiunit.vision.rgj;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.vy0;
import com.oplus.aiunit.vision.yf6;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import java.lang.ref.WeakReference;

@Deprecated(since = "该类为视频编辑1.0的控制视图，2.0已废弃，应当逐步迁移出该类所使用的方法，建议统一迁移至EditorStateManager")
/* loaded from: classes11.dex */
public class EditorControlView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public a f15861a;
    public ch6 b;
    public jge c;
    public final is6 d;
    public do6 e;
    public p87 f;
    public ValueAnimator g;

    /* loaded from: classes11.dex */
    public interface a {
    }

    public EditorControlView(Context context) {
        this(context, null);
    }

    public final void a(ee6 ee6, boolean z, boolean z2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_overlap_container_size);
            int i = 0;
            if (ee6 != null) {
                T t = ee6.f3646a;
                if (t != 0) {
                    dimensionPixelSize = t.f15709a;
                } else {
                    dimensionPixelSize = 0;
                }
                i = rgj.b(ee6.p0());
            }
            int i2 = i + dimensionPixelSize;
            sum.a("onLayoutChange,newHeight:", i2, "EditorControlView", null);
            if (z2) {
                int i3 = layoutParams.height;
                ValueAnimator valueAnimator = this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofObject = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(i3), Integer.valueOf(i2));
                this.g = ofObject;
                ofObject.addUpdateListener(new yf6(this, layoutParams));
                this.g.setDuration((long) 100);
                this.g.start();
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (z) {
                dimensionPixelSize = i2;
            }
            layoutParams2.height = dimensionPixelSize;
            setLayoutParams(layoutParams);
        }
    }

    public final void b(long j, boolean z) {
        do6 do6 = this.e;
        if (do6 != null) {
            do6.g(j, z);
        }
    }

    public ch6 getEditorEngine() {
        return this.b;
    }

    public is6 getEditorStateManager() {
        return this.d;
    }

    public p87 getEnginePlayingTimeManager() {
        return this.f;
    }

    public jge getOperationSaveHelper() {
        return this.c;
    }

    @Nullable
    public do6 getPlayerManager() {
        return this.e;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        do6 do6 = this.e;
        if (do6 != null) {
            do6.e();
        }
        this.e = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setEditorEngine(ch6 ch6) {
        this.b = ch6;
        do6 do6 = this.e;
        if (do6 != null) {
            do6.e();
        }
        this.e = new do6(new WeakReference(getContext()), new WeakReference(this.b), new WeakReference(this.d));
    }

    public void setEnginePlayingTimeManager(p87 p87) {
        this.f = p87;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setOnPipListener(a aVar) {
        this.f15861a = aVar;
    }

    public void setOperationSaveHelper(jge jge) {
        this.c = jge;
    }

    public void setPipRectVisible(int i) {
        EditorPreviewView editorPreviewView;
        a aVar = this.f15861a;
        if (aVar != null && (editorPreviewView = ((EditorActivity) aVar).H) != null) {
            editorPreviewView.setPipDrawRectVisible(i);
        }
    }

    public EditorControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditorControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        is6 is6 = new is6(context);
        this.d = is6;
        is6.g = new vy0();
    }
}
