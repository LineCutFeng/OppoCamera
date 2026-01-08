package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance;

import android.animation.Animator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
/* loaded from: classes10.dex */
public final class b extends ImageQualityEnhanceIntroductionDialogBuilder.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageQualityEnhanceIntroductionDialogBuilder f14820a;

    /* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createView] onAnimationRepeat";
        }
    }

    public b(ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder) {
        this.f14820a = imageQualityEnhanceIntroductionDialogBuilder;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder.a, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.f14820a.d = true;
        kg8.c("ImageQualityEnhanceIntroductionDialogBuilder", 3, a.INSTANCE);
    }
}
