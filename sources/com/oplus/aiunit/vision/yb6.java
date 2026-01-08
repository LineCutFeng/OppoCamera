package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoBaseState.kt */
/* loaded from: classes10.dex */
public abstract class yb6 extends zd6 {
    public c50 p;
    public g50 q;
    public p40 r;
    public Function0<Unit> s;
    public final Lazy t = LazyKt.lazy(new a(this));

    /* compiled from: EditorAiIDPhotoBaseState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ yb6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yb6 yb6) {
            super(0);
            this.this$0 = yb6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            View findViewById = this.this$0.f.findViewById(R$id.picture3d_ai_id_photo_tips);
            if (findViewById instanceof ImageView) {
                return (ImageView) findViewById;
            }
            return null;
        }
    }

    public yb6(String str, q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super(str, q8h, viewGroup, photoEditorView);
    }

    public final void T() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        ImageView imageView = (ImageView) this.t.getValue();
        RelativeLayout.LayoutParams layoutParams2 = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            Context context = this.e;
            Resources resources = context.getResources();
            vrf.b bVar = vrf.l;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            bVar.getClass();
            if (vrf.b.c(context)) {
                i = R$dimen.picture3d_editor_aiidphoto_tips_margin_right_landscape;
            } else {
                i = R$dimen.picture3d_editor_aiidphoto_tips_margin_right;
            }
            layoutParams2.rightMargin = resources.getDimensionPixelOffset(i);
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public void n(View view) {
        super.n(view);
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public void o() {
        super.o();
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
