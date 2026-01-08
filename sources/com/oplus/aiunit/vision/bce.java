package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.er4;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OneTouchShareGuideDialog.kt */
@SourceDebugExtension({"SMAP\nOneTouchShareGuideDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareGuideDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/OneTouchShareGuideDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt\n*L\n1#1,115:1\n1#2:116\n122#3,14:117\n*S KotlinDebug\n*F\n+ 1 OneTouchShareGuideDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/OneTouchShareGuideDialog\n*L\n101#1:117,14\n*E\n"})
/* loaded from: classes10.dex */
public final class bce {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2308a;
    public er4 b;

    public bce(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f2308a = fragmentActivity;
    }

    public final void a() {
        EffectiveAnimationView effectiveAnimationView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        SuitableSizeTextView suitableSizeTextView;
        int i;
        boolean z;
        er4 er4 = this.b;
        if (er4 != null) {
            if (er4.f()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                er4 = null;
            }
            if (er4 != null) {
                er4.b();
            }
        }
        er4 er42 = this.b;
        Context context = this.f2308a;
        if (er42 == null) {
            View inflate = LayoutInflater.from(context).inflate(R$layout.one_touch_share_guide_dialog, (ViewGroup) null);
            er4.a aVar = new er4.a(context);
            aVar.q(inflate);
            aVar.p(R$string.common_ok, null);
            aVar.f(false);
            aVar.c = new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.zbe
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    EffectiveAnimationView effectiveAnimationView2;
                    bce bce = bce.this;
                    Intrinsics.checkNotNullParameter(bce, "this$0");
                    er4 er43 = bce.b;
                    if (er43 != null && (effectiveAnimationView2 = (EffectiveAnimationView) er43.c(R$id.anim_view)) != null) {
                        effectiveAnimationView2.cancelAnimation();
                    }
                }
            };
            aVar.d().setSupportDynamicMarginTop(true);
            this.b = aVar.a();
        }
        er4 er43 = this.b;
        if (er43 != null) {
            effectiveAnimationView = (EffectiveAnimationView) er43.c(R$id.anim_view);
        } else {
            effectiveAnimationView = null;
        }
        boolean e = bq4.e("is_use_fold_ptc_nfc_anim", false, 6);
        if (effectiveAnimationView != null) {
            if (e) {
                i = R$raw.one_touch_share_guide_fold;
            } else {
                i = R$raw.one_touch_share_guide;
            }
            effectiveAnimationView.setAnimation(i);
        }
        er4 er44 = this.b;
        if (er44 != null) {
            er44.k();
        }
        er4 er45 = this.b;
        if (er45 != null) {
            viewGroup = (ViewGroup) er45.c(com.support.dialog.R$id.customPanel);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), viewGroup.getPaddingTop(), viewGroup.getPaddingEnd(), 0);
        }
        er4 er46 = this.b;
        if (er46 != null) {
            viewGroup2 = (ViewGroup) er46.c(com.support.dialog.R$id.custom);
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.setPaddingRelative(viewGroup2.getPaddingStart(), 0, viewGroup2.getPaddingEnd(), viewGroup2.getPaddingBottom());
        }
        String string = context.getString(R$string.base_one_touch_share_guide_desc_link);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R$string.base_one_touch_share_guide_desc, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int i2 = StringsKt__StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null);
        int length = string.length() + i2;
        er4 er47 = this.b;
        if (er47 != null) {
            suitableSizeTextView = (SuitableSizeTextView) er47.c(R$id.stv_desc);
        } else {
            suitableSizeTextView = null;
        }
        if (suitableSizeTextView != null) {
            int i3 = R$color.base_span_text_color;
            if (i2 < 0 || length < 0 || i2 > length) {
                kg8.e("TextView", cfi.a("setNoLineClickableSpan: start:", i2, ",end:", length), null);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
            spannableStringBuilder.setSpan(new ace(suitableSizeTextView.getContext().getColorStateList(i3), this), i2, length, 17);
            suitableSizeTextView.setText(spannableStringBuilder);
            suitableSizeTextView.setMovementMethod(new yjd());
            suitableSizeTextView.setHighlightColor(0);
        }
    }
}
