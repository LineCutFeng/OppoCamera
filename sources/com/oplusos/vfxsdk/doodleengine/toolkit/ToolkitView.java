package com.oplusos.vfxsdk.doodleengine.toolkit;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Outline;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.cpm;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.z2n;
import com.oplus.aiunit.vision.zmn;
import com.oplusos.vfxsdk.doodleengine.R$attr;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ToolkitView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B!\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001cJ\u0006\u0010\u0006\u001a\u00020\u0005J\u001e\u0010\f\u001a\u00020\u000b2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tJ\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/ToolkitView;", "Landroid/widget/FrameLayout;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lcom/oplus/aiunit/vision/qy0;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$d;", "", "getMoveParam", "Ljava/util/ArrayList;", "Landroid/graphics/Rect;", "Lkotlin/collections/ArrayList;", "rects", "", "setExclusionRects", "Landroid/util/AttributeSet;", "attrs", "setAttrsValues", "", "isDebug", "Z", "()Z", "setDebug", "(Z)V", "Landroid/content/Context;", "context", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nToolkitView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToolkitView.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/ToolkitView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1361:1\n43#2:1362\n95#2,14:1363\n1747#3,3:1377\n*S KotlinDebug\n*F\n+ 1 ToolkitView.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/ToolkitView\n*L\n327#1:1362\n327#1:1363,14\n1026#1:1377,3\n*E\n"})
/* loaded from: classes4.dex */
public final class ToolkitView extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener, qy0, Toolkit.d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f16270a;
    public int b;
    public final float[] c;
    public AnimatorSet d;

    /* compiled from: ToolkitView.kt */
    /* loaded from: classes4.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ToolkitView f16271a;

        public a(ToolkitView toolkitView) {
            this.f16271a = toolkitView;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (outline != null) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) zmn.a(2.0f, this.f16271a));
            }
        }
    }

    /* compiled from: ToolkitView.kt */
    /* loaded from: classes4.dex */
    public static final class b extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ToolkitView f16272a;

        public b(ToolkitView toolkitView) {
            this.f16272a = toolkitView;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            ToolkitView toolkitView = this.f16272a;
            float[] fArr = toolkitView.c;
            toolkitView.getClass();
            outline.setRoundRect((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3], 0.0f);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ToolkitView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 7;
        VelocityTracker.obtain();
        this.c = new float[4];
        new b(this);
        new a(this);
        this.d = new AnimatorSet();
        ValueAnimator.ofInt(0, 1000);
        ValueAnimator.ofInt(0, 1000);
        ValueAnimator.ofInt(0, 1000);
        new COUIEaseInterpolator();
        setAttrsValues(attributeSet);
        new ArrayList();
    }

    private final void setAttrsValues(AttributeSet attributeSet) {
        if (attributeSet == null) {
            Log.d("PAINT:ToolkitView", "Don't set custom attribute");
            return;
        }
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (attributeSet.getAttributeNameResource(i) == R$attr.enableSlideInAnim) {
                this.f16270a = attributeSet.getAttributeBooleanValue(i, false);
            }
        }
        al2.a(new StringBuilder("config: enableSlideInAnim: "), this.f16270a, "PAINT:ToolkitView");
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
    public final void a(float f, AbsPenView absPenView, AbsPenView absPenView2, boolean z) {
        Intrinsics.checkNotNullParameter(absPenView, "checkedView");
        Intrinsics.checkNotNull(null);
        throw null;
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
    public final void b(boolean z) {
        Log.d("PAINT:ToolkitView", "toolkit auto-fold change to " + z);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
    public final boolean c() {
        if (this.d.isRunning()) {
            return false;
        }
        Intrinsics.checkNotNull(null);
        throw null;
    }

    public final int getMoveParam() {
        return getContext().getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0).getInt("move_zone", 7);
    }

    @Override // com.oplus.aiunit.vision.qy0
    public final void onAnimationUpdate(jn1 jn1) {
        cpm cpm;
        Intrinsics.checkNotNullParameter(jn1, "behavior");
        z2n z2n = jn1.h;
        if (z2n != null) {
            cpm = z2n.h;
        } else {
            cpm = null;
        }
        Intrinsics.checkNotNullExpressionValue(cpm, "behavior.transform");
        Intrinsics.checkNotNull(null);
        throw null;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        int i = this.b;
        SharedPreferences.Editor edit = getContext().getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0).edit();
        edit.putInt("move_zone", i);
        edit.apply();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        getContext().getResources().getDimension(R$dimen.de_toolkit_shadow_padding);
        Intrinsics.checkNotNull(null);
        throw null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return super.onTouchEvent(motionEvent);
    }

    public final void setExclusionRects(ArrayList<Rect> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "rects");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ToolkitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public ToolkitView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setDebug(boolean z) {
    }
}
