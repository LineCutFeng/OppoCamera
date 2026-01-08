package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.google.android.material.chip.ChipGroup;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewControl.kt */
/* loaded from: classes8.dex */
public final class dmn {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f3337a;
    public final FrameLayout b;
    public final RoundFrameLayout c;
    public final EffectiveAnimationView d;
    public final TextView e;
    public final ImageView f;
    public final COUIAnimateTextView g;
    public final ImageView h;
    public final Button i;
    public final View j;
    public final TextView k;
    public final LinearLayout l;
    public final ChipGroup m;

    public dmn(ConstraintLayout constraintLayout, FrameLayout frameLayout, RoundFrameLayout roundFrameLayout, EffectiveAnimationView effectiveAnimationView, TextView textView, ImageView imageView, COUIAnimateTextView cOUIAnimateTextView, ImageView imageView2, Button button, View view, TextView textView2, LinearLayout linearLayout, ChipGroup chipGroup) {
        Intrinsics.checkNotNullParameter(constraintLayout, "mRootView");
        Intrinsics.checkNotNullParameter(frameLayout, "mAnimationControls");
        Intrinsics.checkNotNullParameter(roundFrameLayout, "bgOne");
        Intrinsics.checkNotNullParameter(effectiveAnimationView, "mLogoIv");
        Intrinsics.checkNotNullParameter(textView, "mTitleTv");
        Intrinsics.checkNotNullParameter(imageView, "mStopIv");
        Intrinsics.checkNotNullParameter(cOUIAnimateTextView, "mRichTv");
        Intrinsics.checkNotNullParameter(imageView2, "mRichExpand");
        Intrinsics.checkNotNullParameter(button, "mBtOperate");
        Intrinsics.checkNotNullParameter(view, "mFlHolder");
        Intrinsics.checkNotNullParameter(textView2, "mDisclaimerTv");
        Intrinsics.checkNotNullParameter(linearLayout, "mResultRv");
        Intrinsics.checkNotNullParameter(chipGroup, "mSuggestChipGroup");
        this.f3337a = constraintLayout;
        this.b = frameLayout;
        this.c = roundFrameLayout;
        this.d = effectiveAnimationView;
        this.e = textView;
        this.f = imageView;
        this.g = cOUIAnimateTextView;
        this.h = imageView2;
        this.i = button;
        this.j = view;
        this.k = textView2;
        this.l = linearLayout;
        this.m = chipGroup;
    }
}
