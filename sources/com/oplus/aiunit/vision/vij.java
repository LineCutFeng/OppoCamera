package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.RectF;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.animation.AnimatableView;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.pictureeditorpage.app.text.DoodleTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vij implements AnimatableView.Listener, haa, GestureRecognizerView.a, EditableDrawable.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11281a;

    public /* synthetic */ vij(Object obj) {
        this.f11281a = obj;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.a
    public final void a() {
        fo6 fo6 = (fo6) this.f11281a;
        Intrinsics.checkNotNullParameter(fo6, "this$0");
        PhotoEditorView photoEditorView = fo6.p.c;
        if (photoEditorView != null) {
            photoEditorView.t();
        }
    }

    public final void b() {
        PhotoLnSSection photoLnSSection = (PhotoLnSSection) this.f11281a;
        int i = PhotoLnSSection.F;
        Intrinsics.checkNotNullParameter(photoLnSSection, "this$0");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(photoLnSSection), tfj.i(Dispatchers.INSTANCE), null, new sxf(photoLnSSection, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.f5.invoke$lambda$0((jle) this.f11281a);
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable.a
    public final RectF f() {
        boolean z = DoodleTextView.C;
        cy8 cy8 = ((DoodleTextView) this.f11281a).c;
        if (cy8 != null) {
            return cy8.q();
        }
        return null;
    }

    @Override // com.google.android.material.animation.AnimatableView.Listener
    public final void onAnimationEnd() {
        ((Animator) this.f11281a).start();
    }
}
