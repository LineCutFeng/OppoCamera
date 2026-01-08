package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class e1d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3510a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e1d(Object obj, int i) {
        this.f3510a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f3510a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g1d g1d = (g1d) obj;
                Intrinsics.checkNotNullParameter(g1d, "this$0");
                dialogInterface.dismiss();
                vid.g(true);
                a3a.a<D> aVar = g1d.f10877a;
                if (aVar != 0) {
                    aVar.a(g1d.b, g1d.d);
                    return;
                }
                return;
            default:
                EditorRingtoneUIController editorRingtoneUIController = (EditorRingtoneUIController) obj;
                Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
                editorRingtoneUIController.o0().f15787a.o();
                return;
        }
    }
}
