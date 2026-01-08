package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MoveToAnimHelper.kt */
@SourceDebugExtension({"SMAP\nMoveToAnimHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToAnimHelper.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/MoveToAnimHelper\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,153:1\n95#2,14:154\n95#2,14:168\n*S KotlinDebug\n*F\n+ 1 MoveToAnimHelper.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/MoveToAnimHelper\n*L\n77#1:154,14\n125#1:168,14\n*E\n"})
/* loaded from: classes8.dex */
public final class k9d {
    public static final PathInterpolator g = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator h = new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final View f6235a;
    public final View b;
    public boolean c;
    public final float[] d = new float[2];
    public AnimatorSet e;
    public AnimatorSet f;

    public k9d(AppCompatImageView appCompatImageView, View view) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "fromView");
        Intrinsics.checkNotNullParameter(view, "toView");
        this.f6235a = appCompatImageView;
        this.b = view;
    }
}
