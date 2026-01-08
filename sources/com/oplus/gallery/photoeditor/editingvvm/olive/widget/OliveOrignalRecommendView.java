package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t0e;
import com.oplus.aiunit.vision.u0e;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveOrignalRecommendView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveOrignalRecommendView;", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveRecommendView;", "Lcom/coui/appcompat/animation/COUIEaseInterpolator;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getEaseInterpolator", "()Lcom/coui/appcompat/animation/COUIEaseInterpolator;", "easeInterpolator", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOliveOrignalRecommendView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveOrignalRecommendView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveOrignalRecommendView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,121:1\n95#2,14:122\n95#2,14:136\n*S KotlinDebug\n*F\n+ 1 OliveOrignalRecommendView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OliveOrignalRecommendView\n*L\n98#1:122,14\n106#1:136,14\n*E\n"})
/* loaded from: classes10.dex */
public final class OliveOrignalRecommendView extends OLiveRecommendView {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14916a;
    public final ObjectAnimator b;
    public final ObjectAnimator c;

    /* compiled from: OliveOrignalRecommendView.kt */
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
    public OliveOrignalRecommendView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final COUIEaseInterpolator getEaseInterpolator() {
        return (COUIEaseInterpolator) this.f14916a.getValue();
    }

    @Override // com.oplus.aiunit.vision.dga
    public final void hide() {
        kg8.e("OliveOrignalRecommendView", "hide isAnimate = true", null);
        ObjectAnimator objectAnimator = this.c;
        Intrinsics.checkNotNull(objectAnimator);
        objectAnimator.addListener(new t0e(this));
        objectAnimator.start();
    }

    @Override // com.oplus.aiunit.vision.dga
    public final void show() {
        kg8.e("OliveOrignalRecommendView", "show isAnimate = true", null);
        ObjectAnimator objectAnimator = this.b;
        Intrinsics.checkNotNull(objectAnimator);
        objectAnimator.addListener(new u0e(this));
        objectAnimator.start();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveOrignalRecommendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OliveOrignalRecommendView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OliveOrignalRecommendView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView$a r2 = com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView.a.INSTANCE
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r1.f14916a = r2
            android.util.Property r2 = android.view.View.ALPHA
            r3 = 2
            float[] r4 = new float[r3]
            r4 = {x004e: FILL_ARRAY_DATA  , data: [1065353216, 1056964608} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r1, r2, r4)
            r4 = 180(0xb4, double:8.9E-322)
            r2.setDuration(r4)
            com.coui.appcompat.animation.COUIEaseInterpolator r0 = r1.getEaseInterpolator()
            r2.setInterpolator(r0)
            r1.b = r2
            android.util.Property r2 = android.view.View.ALPHA
            float[] r3 = new float[r3]
            r3 = {x0056: FILL_ARRAY_DATA  , data: [1056964608, 0} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r1, r2, r3)
            r2.setDuration(r4)
            com.coui.appcompat.animation.COUIEaseInterpolator r3 = r1.getEaseInterpolator()
            r2.setInterpolator(r3)
            r1.c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveOrignalRecommendView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
