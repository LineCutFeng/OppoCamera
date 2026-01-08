package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.gallery.framework.abilities.hardware.hdr.d;
import com.oplus.gallery.framework.abilities.hardware.hdr.e;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 BlendBitmapAnimation.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/BlendBitmapAnimation\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n140#3,3:139\n98#4:142\n97#5:143\n*E\n"})
/* loaded from: classes9.dex */
public final class f62 implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f4004a;

    public f62(d dVar) {
        this.f4004a = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f4004a;
        d.b bVar = dVar.e;
        if (bVar != null) {
            bVar.onAnimationEnd();
        }
        dVar.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new e(dVar, null), 2, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
