package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.sharepage.R$drawable;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class fak extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        String str;
        Drawable drawable;
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(bool);
        boolean booleanValue = bool.booleanValue();
        TextView textView = shareViewBinding.i;
        if (textView != null) {
            textView.setEnabled(booleanValue);
            if (!booleanValue) {
                str = "";
            } else {
                str = textView.getContext().getString(R$string.base_share_option_title);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            boolean z = true;
            textView.setVisibility(str.length() > 0 ? 0 : 8);
            textView.setText(str);
            if (textView.getVisibility() != 0) {
                z = false;
            }
            if (z) {
                if (textView.isEnabled()) {
                    Resources resources = textView.getResources();
                    int i = R$drawable.main_resover_security_share_arrow;
                    Context context = textView.getContext();
                    drawable = resources.getDrawable(i, context != null ? context.getTheme() : null);
                } else {
                    drawable = null;
                }
                boolean e = ResourceUtils.e(textView.getContext());
                Drawable drawable2 = e ? drawable : null;
                if (e) {
                    drawable = null;
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
            }
        }
    }
}
