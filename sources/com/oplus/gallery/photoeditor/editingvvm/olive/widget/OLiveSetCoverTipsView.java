package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveSetCoverTipsView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R*\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSetCoverTipsView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setContentViewOnClickListener", "", "value", com.baidu.mapauto.auth.net.a.b, "Ljava/lang/String;", "getContentTitle", "()Ljava/lang/String;", "setContentTitle", "(Ljava/lang/String;)V", "contentTitle", "Lcom/coui/appcompat/animation/COUIEaseInterpolator;", "c", "Lkotlin/Lazy;", "getEaseInterpolator", "()Lcom/coui/appcompat/animation/COUIEaseInterpolator;", "easeInterpolator", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveSetCoverTipsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveSetCoverTipsView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSetCoverTipsView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,281:1\n95#2,14:282\n95#2,14:296\n329#3,4:310\n*S KotlinDebug\n*F\n+ 1 OLiveSetCoverTipsView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveSetCoverTipsView\n*L\n199#1:282,14\n213#1:296,14\n267#1:310,4\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveSetCoverTipsView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public String f14903a;
    public final TextView b;
    public final Lazy c;
    public final ObjectAnimator d;
    public final ObjectAnimator e;
    public final ObjectAnimator f;
    public final ObjectAnimator g;
    public final ObjectAnimator h;
    public final ObjectAnimator i;

    /* compiled from: OLiveSetCoverTipsView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<COUIEaseInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIEaseInterpolator invoke() {
            return new COUIEaseInterpolator();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSetCoverTipsView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final COUIEaseInterpolator getEaseInterpolator() {
        return (COUIEaseInterpolator) this.c.getValue();
    }

    public final String getContentTitle() {
        return this.f14903a;
    }

    public final void setContentTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (!Intrinsics.areEqual(this.f14903a, str)) {
            this.f14903a = str;
            this.b.setText(str);
        }
    }

    public final void setContentViewOnClickListener(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSetCoverTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveSetCoverTipsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveSetCoverTipsView(android.content.Context r5, android.util.AttributeSet r6, int r7, int r8) {
        /*
            r4 = this;
            r0 = r8 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r6 = r1
        L_0x0006:
            r8 = r8 & 4
            r0 = 0
            if (r8 == 0) goto L_0x000c
            r7 = r0
        L_0x000c:
            java.lang.String r8 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r8)
            r4.<init>(r5, r6, r7, r0)
            java.lang.String r6 = ""
            r4.f14903a = r6
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView$a r6 = com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView.a.INSTANCE
            kotlin.Lazy r6 = kotlin.LazyKt.lazy(r6)
            r4.c = r6
            android.util.Property r6 = android.view.View.ALPHA
            r7 = 2
            float[] r8 = new float[r7]
            r8 = {x00d4: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r8)
            r2 = 200(0xc8, double:9.9E-322)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r8 = r4.getEaseInterpolator()
            r6.setInterpolator(r8)
            r4.d = r6
            android.util.Property r6 = android.view.View.ALPHA
            float[] r8 = new float[r7]
            r8 = {x00dc: FILL_ARRAY_DATA  , data: [1065353216, 0} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r8)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r8 = r4.getEaseInterpolator()
            r6.setInterpolator(r8)
            r4.e = r6
            android.util.Property r6 = android.view.View.SCALE_X
            float[] r8 = new float[r7]
            r8 = {x00e4: FILL_ARRAY_DATA  , data: [1063675494, 1065353216} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r8)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r8 = r4.getEaseInterpolator()
            r6.setInterpolator(r8)
            r4.f = r6
            android.util.Property r6 = android.view.View.SCALE_X
            float[] r8 = new float[r7]
            r8 = {x00ec: FILL_ARRAY_DATA  , data: [1065353216, 1063675494} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r8)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r8 = r4.getEaseInterpolator()
            r6.setInterpolator(r8)
            r4.g = r6
            android.util.Property r6 = android.view.View.SCALE_Y
            float[] r8 = new float[r7]
            r8 = {x00f4: FILL_ARRAY_DATA  , data: [1063675494, 1065353216} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r8)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r8 = r4.getEaseInterpolator()
            r6.setInterpolator(r8)
            r4.h = r6
            android.util.Property r6 = android.view.View.SCALE_Y
            float[] r7 = new float[r7]
            r7 = {x00fc: FILL_ARRAY_DATA  , data: [1065353216, 1063675494} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r4, r6, r7)
            r6.setDuration(r2)
            com.coui.appcompat.animation.COUIEaseInterpolator r7 = r4.getEaseInterpolator()
            r6.setInterpolator(r7)
            r4.i = r6
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r6 = com.oplus.gallery.photoeditor.R$layout.olive_edit_tips_view
            r7 = 1
            android.view.View r5 = r5.inflate(r6, r4, r7)
            int r6 = com.oplus.gallery.photoeditor.R$id.tips_view_title
            android.view.View r5 = r5.findViewById(r6)
            r6 = r5
            android.widget.TextView r6 = (android.widget.TextView) r6
            com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper r8 = new com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper
            r8.<init>(r6, r0)
            com.oplus.aiunit.vision.bt7.a(r1, r6, r8)
            java.lang.String r8 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r8)
            r4.b = r6
            r4.setOrientation(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
