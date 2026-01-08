package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.bva;
import com.oplus.aiunit.vision.cva;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.lu7;
import com.oplus.aiunit.vision.vzl;
import com.oplus.aiunit.vision.yo3;
import com.oplus.aiunit.vision.zua;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceIntroductionDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nImageQualityEnhanceIntroductionDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceIntroductionDialogBuilder.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceIntroductionDialogBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes10.dex */
public final class ImageQualityEnhanceIntroductionDialogBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f14817a;
    public View b;
    public AlertDialog c;
    public boolean d = true;
    public Job e;
    public ValueAnimator f;

    /* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
    /* loaded from: classes10.dex */
    public static class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageQualityEnhanceIntroductionDialogBuilder(Context context, int i, int i2) {
        super(context, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14817a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.picture3d_editor_image_quality_enhance_introduction, (ViewGroup) null);
        COUIButton cOUIButton = (COUIButton) inflate.findViewById(R$id.btn_introduction_ok);
        Context context2 = cOUIButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        cOUIButton.setDrawableColor(vzl.b(context2));
        cOUIButton.setOnClickListener(new yo3(this, 3));
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) inflate.findViewById(R$id.effective_anim_view);
        effectiveAnimationView.setProgress(0.0f);
        effectiveAnimationView.addAnimatorUpdateListener(new zua(this, effectiveAnimationView, (ConstraintLayout) inflate.findViewById(R$id.image_quality_enhance_txt_layout), 0));
        effectiveAnimationView.addAnimatorListener(new b(this));
        effectiveAnimationView.postDelayed(new lu7(effectiveAnimationView, 4), 200);
        this.b = inflate;
    }

    public static final void a(ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder, ConstraintLayout constraintLayout, float f, boolean z) {
        boolean z2;
        imageQualityEnhanceIntroductionDialogBuilder.getClass();
        float alpha = constraintLayout.getAlpha();
        kg8.c("ImageQualityEnhanceIntroductionDialogBuilder", 3, new bva(alpha, f));
        if (alpha == f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.H("ImageQualityEnhanceIntroductionDialogBuilder", 3, new cva(f));
            return;
        }
        ValueAnimator valueAnimator = imageQualityEnhanceIntroductionDialogBuilder.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new COUIEaseInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(constraintLayout, f, alpha) { // from class: com.oplus.aiunit.vision.ava

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ View f2106a;
            public final /* synthetic */ float b;
            public final /* synthetic */ float c;

            {
                this.f2106a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i = ImageQualityEnhanceIntroductionDialogBuilder.g;
                View view = this.f2106a;
                Intrinsics.checkNotNullParameter(view, "$this_changeAlphaEffectAndVisible");
                Intrinsics.checkNotNullParameter(valueAnimator2, "animator");
                Object animatedValue = valueAnimator2.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                view.setAlpha(((1.0f - floatValue) * this.c) + (this.b * floatValue));
            }
        });
        ofFloat.addListener(new a(ofFloat, constraintLayout, z));
        ofFloat.start();
        imageQualityEnhanceIntroductionDialogBuilder.f = ofFloat;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        ViewGroup viewGroup;
        setView(this.b);
        AlertDialog show = super.show();
        Context context = this.f14817a;
        ViewGroup viewGroup2 = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.G(3, "ImageQualityEnhanceIntroductionDialogBuilder", "show: activity is destroyed");
            Intrinsics.checkNotNull(show);
            return show;
        }
        this.c = show;
        if (show != null) {
            show.setCanceledOnTouchOutside(false);
        }
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            lh2.f(alertDialog);
        }
        AlertDialog alertDialog2 = this.c;
        if (alertDialog2 != null) {
            viewGroup = (ViewGroup) alertDialog2.findViewById(com.support.dialog.R$id.customPanel);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), 0);
        }
        AlertDialog alertDialog3 = this.c;
        if (alertDialog3 != null) {
            viewGroup2 = (ViewGroup) alertDialog3.findViewById(com.support.dialog.R$id.custom);
        }
        if (viewGroup2 != null) {
            viewGroup2.setPaddingRelative(viewGroup2.getPaddingStart(), 0, viewGroup2.getPaddingEnd(), viewGroup2.getPaddingBottom());
        }
        Intrinsics.checkNotNull(show);
        return show;
    }
}
