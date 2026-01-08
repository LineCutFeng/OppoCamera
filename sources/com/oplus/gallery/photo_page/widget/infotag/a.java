package com.oplus.gallery.photo_page.widget.infotag;

import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTagView.kt */
@SourceDebugExtension({"SMAP\nPhotoTagView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagView.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagView$applyTheme$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n1#2:324\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoTagView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(PhotoTagView photoTagView) {
        super(0);
        this.this$0 = photoTagView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        int color = this.this$0.getContext().getColor(this.this$0.getTheme().f3058a);
        int color2 = this.this$0.getContext().getColor(this.this$0.getTheme().c);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(color);
        gradientDrawable.setStroke(1, color2);
        Rect rect = ogj.f8043a;
        gradientDrawable.setCornerRadius(ogj.i * 4.0f);
        this.this$0.setBackground(gradientDrawable);
        PhotoTagView photoTagView = this.this$0;
        PhotoTagView.b bVar = photoTagView.e;
        if (bVar != null) {
            photoTagView.setContent(bVar);
        }
        this.this$0.getTextView().setTextColor(this.this$0.getContext().getColor(this.this$0.getTheme().b));
        PhotoTagView photoTagView2 = this.this$0;
        dzg dzg = photoTagView2.f;
        if (dzg != null) {
            photoTagView2.setStartDrawable(dzg);
        }
        PhotoTagView photoTagView3 = this.this$0;
        dzg dzg2 = photoTagView3.g;
        if (dzg2 == null) {
            return null;
        }
        photoTagView3.setEndDrawable(dzg2);
        return Unit.INSTANCE;
    }
}
