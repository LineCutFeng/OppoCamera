package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.widget.TextView;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharepage.R$plurals;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class jak extends Lambda implements Function1<jsj, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jsj jsj) {
        invoke(jsj);
        return Unit.INSTANCE;
    }

    public final void invoke(jsj jsj) {
        String str;
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(jsj);
        shareViewBinding.getClass();
        int i = jsj.f6027a;
        TextView textView = shareViewBinding.h;
        if (textView != null) {
            if (i == 0) {
                Resources resources = textView.getResources();
                if (resources != null) {
                    str = resources.getString(R$string.base_title_select_image);
                    textView.setText(str);
                }
                str = null;
                textView.setText(str);
            }
            int i2 = jsj.b;
            int i3 = jsj.c;
            if (i > 0 && i2 == 0 && i3 > 0) {
                Resources resources2 = textView.getResources();
                if (resources2 != null) {
                    str = resources2.getQuantityString(R$plurals.share_select_photo, i, Integer.valueOf(i));
                    textView.setText(str);
                }
                str = null;
                textView.setText(str);
            } else if (i <= 0 || i2 <= 0 || i3 != 0) {
                Resources resources3 = textView.getResources();
                if (resources3 != null) {
                    str = resources3.getQuantityString(R$plurals.share_select_other, i, Integer.valueOf(i));
                    textView.setText(str);
                }
                str = null;
                textView.setText(str);
            } else {
                Resources resources4 = textView.getResources();
                if (resources4 != null) {
                    str = resources4.getQuantityString(R$plurals.share_select_video, i, Integer.valueOf(i));
                    textView.setText(str);
                }
                str = null;
                textView.setText(str);
            }
        }
    }
}
