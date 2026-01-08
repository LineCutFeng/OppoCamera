package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurButtonWrapperView.kt */
/* loaded from: classes8.dex */
public final class m72 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BlurButtonWrapperView f7070a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;

    /* compiled from: BlurButtonWrapperView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Button view width or height is 0, blur may not works ,  currently using the optional custom width and height parameters, you may need to check whether they are set.";
        }
    }

    public m72(BlurButtonWrapperView blurButtonWrapperView, float f, float f2) {
        this.f7070a = blurButtonWrapperView;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        BlurButtonWrapperView blurButtonWrapperView = this.f7070a;
        if (blurButtonWrapperView.getButtonView().getWidth() == 0 || blurButtonWrapperView.getButtonView().getHeight() == 0) {
            kg8.H("BlurButtonWrapperView", 3, a.INSTANCE);
            blurButtonWrapperView.getBlurLayerView().setLayoutParams(new FrameLayout.LayoutParams((int) this.b, (int) this.c));
        } else {
            blurButtonWrapperView.getBlurLayerView().setLayoutParams(new FrameLayout.LayoutParams(blurButtonWrapperView.getButtonView().getWidth(), blurButtonWrapperView.getButtonView().getHeight()));
        }
        blurButtonWrapperView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
