package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SlidingShowPhotoPagerViewModel.kt */
@SourceDebugExtension({"SMAP\nSlidingShowPhotoPagerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingShowPhotoPagerViewModel.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowPhotoPagerViewModel\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,78:1\n28#2:79\n*S KotlinDebug\n*F\n+ 1 SlidingShowPhotoPagerViewModel.kt\ncom/oplus/gallery/slidingshow_page/viewmodel/SlidingShowPhotoPagerViewModel\n*L\n76#1:79\n*E\n"})
/* loaded from: classes10.dex */
public final class ouk extends ruk<qlc> {
    public final t5o g;
    public final Function1<Integer, qlc> h;
    public final GradientDrawable j;
    public final auk l;
    public final String i = "SlidingShowPhotoPagerViewModel";
    public final rxi k = new rxi(m6m.b(), 0, 0, null, null, null, 62);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ouk(CoroutineScope coroutineScope, iwh iwh, SlidingShowViewModel.b bVar) {
        super(coroutineScope);
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(bVar, "onGetMediaItem");
        this.g = iwh;
        this.h = bVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.j = gradientDrawable;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.l = new auk(context, bVar, new muk(this), new nuk(this));
    }

    @Override // com.oplus.aiunit.vision.ruk
    public final GradientDrawable c() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.ruk
    public final String d() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ruk
    public final qlc e(int i) {
        return this.h.invoke(Integer.valueOf(i));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.ruk
    public final BitmapDrawable g(qlc qlc) {
        Bitmap bitmap;
        dsa dsa;
        qlc qlc2 = qlc;
        Intrinsics.checkNotNullParameter(qlc2, "viewData");
        ecb b = kxa.b(this.g, qlc2, this.k, 0);
        Context context = null;
        if (b == null || (dsa = (dsa) b.e(gcb.f4527a)) == null) {
            bitmap = null;
        } else {
            bitmap = dsa.f;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.o(this.i, "loadDrawable bitmap is null or isRecycled", null);
            return null;
        }
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new BitmapDrawable(resources, bitmap);
    }
}
