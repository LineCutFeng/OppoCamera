package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.wp4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransitionVM.kt */
@SourceDebugExtension({"SMAP\nTransitionVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionVM$notifyCollectExitAnimationParams$transitionParams$1\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,501:1\n28#2:502\n*S KotlinDebug\n*F\n+ 1 TransitionVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/TransitionVM$notifyCollectExitAnimationParams$transitionParams$1\n*L\n346#1:502\n*E\n"})
/* loaded from: classes10.dex */
public final class svm extends ea6 {
    public final BitmapDrawable d;
    public final rba e;
    public final tj1 f = new tj1(new xx0(0, 0, new Integer[]{Integer.valueOf(wp4.d.b), Integer.valueOf(wp4.d.f11805a)}, null, null, null, null, 0.0f, 0.0f, 0, 1019));
    public final v5m g;

    public svm(Bitmap bitmap, rvm rvm, rba rba, Rect rect, Ref.ObjectRef<Rect> objectRef) {
        Resources resources = rvm.d.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.d = new BitmapDrawable(resources, bitmap);
        this.e = rba;
        this.g = new v5m(new xx0(333, 0, new Rect[]{rect, objectRef.element}, null, this.c, null, null, 0.0f, 0.0f, 0, 1000));
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final tj1 a() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final Drawable b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final rba c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final v5m d() {
        return this.g;
    }
}
