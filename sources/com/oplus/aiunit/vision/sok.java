package com.oplus.aiunit.vision;

import android.util.Size;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.cdn;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.si7;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class sok implements ListenerSet.Event, PanelDialog.d, n2l.a, dbe, jbe, z9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10023a;

    public /* synthetic */ sok(Object obj) {
        this.f10023a = obj;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.d
    public final void a() {
        SelectionPanelDialog selectionPanelDialog = (SelectionPanelDialog) this.f10023a;
        int i = SelectionPanelDialog.C;
        Intrinsics.checkNotNullParameter(selectionPanelDialog, "this$0");
        if (selectionPanelDialog.B > 0) {
            selectionPanelDialog.backToFirstPanel();
            selectionPanelDialog.B--;
            return;
        }
        selectionPanelDialog.dismiss();
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        si7.a.a((si7) this.f10023a);
    }

    @Override // com.oplus.aiunit.vision.dbe
    public final void c() {
        TimelineView timelineView = (TimelineView) this.f10023a;
        KProperty<Object>[] kPropertyArr = TimelineView.i0;
        Intrinsics.checkNotNullParameter(timelineView, "this$0");
        timelineView.onScrollChanged(timelineView.getScrollX(), timelineView.getScrollY(), timelineView.getScrollX(), timelineView.getScrollY());
        timelineView.invalidate();
    }

    @Override // com.oplus.aiunit.vision.jbe
    public final void f(SizeChangeFrom sizeChangeFrom, int i, int i2) {
        cdn cdn = (cdn) this.f10023a;
        List<Integer> list = cdn.U;
        Intrinsics.checkNotNullParameter(cdn, "this$0");
        Intrinsics.checkNotNullParameter(sizeChangeFrom, TypedValues.TransitionType.S_FROM);
        cdn.C(i, i2);
        int i3 = cdn.a.f2744a[sizeChangeFrom.ordinal()];
        if (i3 == 1 || i3 == 2) {
            cdn.S = new Size(i, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.z9e
    public final void i(boolean z) {
        i02 i02 = (i02) this.f10023a;
        if (i02.o) {
            i02.e.E(z);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$34((SimpleBasePlayer.State) this.f10023a, (Player.Listener) obj);
    }
}
