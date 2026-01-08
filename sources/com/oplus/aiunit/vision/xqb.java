package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.cutoutEffect.Sprite;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n99#2:138\n96#3:139\n98#4:140\n722#5,2:141\n724#5,5:144\n729#5:150\n1855#6:143\n1856#6:149\n*S KotlinDebug\n*F\n+ 1 LnSEffectImpl.kt\ncom/oplus/gallery/photo_page/ui/section/liftandshift/LnSEffectImpl\n*L\n723#1:143\n723#1:149\n*E\n"})
/* loaded from: classes9.dex */
public final class xqb implements Animator.AnimatorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f12228a;
    public final /* synthetic */ rqb b;

    public xqb(ArrayList arrayList, rqb rqb) {
        this.f12228a = arrayList;
        this.b = rqb;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Sprite sprite;
        kg8.e("LnSEffectImpl_Domestic", "[onLongPress] start fadeoutAnimator", null);
        for (Number number : this.f12228a) {
            int intValue = number.intValue();
            ArrayList<Sprite> arrayList = this.b.b;
            if (!(arrayList == null || (sprite = arrayList.get(intValue)) == null)) {
                sprite.f13285a = Sprite.a(0.0f);
                sprite.e();
            }
        }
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
