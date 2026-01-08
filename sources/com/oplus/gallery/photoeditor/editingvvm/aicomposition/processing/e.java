package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.graphics.PointF;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.han;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView;
import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class e implements AiCompositionMaskView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f14727a;

    public e(b bVar) {
        this.f14727a = bVar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView.a
    public final void d(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        han.e(this.f14727a.f14723a.K(), "PreviewVM/LongPressState", new b.a(new PointF(motionEvent.getX(), motionEvent.getY())));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionMaskView.a
    public final void e() {
        han.e(this.f14727a.f14723a.K(), "PreviewVM/LongPressState", b.C0955b.f14983a);
    }
}
