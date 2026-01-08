package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.google.android.material.search.SearchView;
import com.oplus.gallery.foundation.ui.tiny.TinyCheckBoxItemView;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudOpenDevicesEmptyErrorPreference;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class enj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3775a;
    public final /* synthetic */ Object b;

    public /* synthetic */ enj(Object obj, int i) {
        this.f3775a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3775a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((SearchView) obj).lambda$setUpClearButton$2(view);
                return;
            case 1:
                TinyCheckBoxItemView tinyCheckBoxItemView = (TinyCheckBoxItemView) obj;
                int i2 = TinyCheckBoxItemView.e;
                Intrinsics.checkNotNullParameter(tinyCheckBoxItemView, "this$0");
                COUICheckBox cOUICheckBox = tinyCheckBoxItemView.b;
                if (cOUICheckBox != null) {
                    int state = cOUICheckBox.getState();
                    if (state == 0) {
                        cOUICheckBox.setState(2);
                        return;
                    } else if (state == 2) {
                        cOUICheckBox.setState(0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                CloudOpenDevicesEmptyErrorPreference cloudOpenDevicesEmptyErrorPreference = (CloudOpenDevicesEmptyErrorPreference) obj;
                Intrinsics.checkNotNullParameter(cloudOpenDevicesEmptyErrorPreference, "this$0");
                Function2<? super View, ? super CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean, Unit> function2 = cloudOpenDevicesEmptyErrorPreference.c;
                if (function2 != null) {
                    function2.invoke(view, cloudOpenDevicesEmptyErrorPreference.b);
                    return;
                }
                return;
            case 3:
                lz2 lz2 = (lz2) obj;
                Intrinsics.checkNotNullParameter(lz2, "this$0");
                lz2.c.invoke();
                return;
            default:
                EditorSpeederUIController editorSpeederUIController = (EditorSpeederUIController) obj;
                Intrinsics.checkNotNullParameter(editorSpeederUIController, "this$0");
                editorSpeederUIController.q0().I(false);
                return;
        }
    }
}
