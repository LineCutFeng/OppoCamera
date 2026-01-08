package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.photoeditor.widget.PrimaryAndSubTitleView;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 PrimaryAndSubTitleView.kt\ncom/oplus/gallery/photoeditor/widget/PrimaryAndSubTitleView\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n288#5,3:141\n*E\n"})
/* loaded from: classes10.dex */
public final class vvh implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PrimaryAndSubTitleView f11439a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public vvh(PrimaryAndSubTitleView primaryAndSubTitleView, String str, String str2, String str3, String str4) {
        this.f11439a = primaryAndSubTitleView;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        PrimaryAndSubTitleView primaryAndSubTitleView = this.f11439a;
        primaryAndSubTitleView.f15156a.setText(this.b);
        primaryAndSubTitleView.b(this.c, this.d, this.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
