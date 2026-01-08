package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class s5i implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f9768a;

    public s5i(b bVar) {
        this.f9768a = bVar;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        han.e(this.f9768a.f14723a.K(), "OperatingVM/Action", new qde(R$id.editor_id_text_action_cancel));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        boolean z;
        a aVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        b bVar = this.f9768a;
        a aVar2 = bVar.e;
        if (aVar2 != null) {
            aVar2.h();
        }
        if (bi8.f2380a) {
            z = ((Boolean) ci8.u1.getValue()).booleanValue();
        } else {
            z = true;
        }
        if (z) {
            aVar = new a();
        } else {
            aVar = null;
        }
        bVar.e = aVar;
        han.e(bVar.f14723a.K(), "AiCompositionVM/AlgoRetry", Unit.INSTANCE);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
