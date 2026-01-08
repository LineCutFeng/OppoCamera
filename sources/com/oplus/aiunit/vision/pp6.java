package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class pp6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorRingtoneUIController f8596a;

    public /* synthetic */ pp6(EditorRingtoneUIController editorRingtoneUIController) {
        this.f8596a = editorRingtoneUIController;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        EditorRingtoneUIController editorRingtoneUIController = this.f8596a;
        Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
        kg8.c("EditorRingtoneUIController", 3, new aq6(editorRingtoneUIController, i3, i));
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            view.post(new x4i(editorRingtoneUIController, 10));
        }
    }
}
