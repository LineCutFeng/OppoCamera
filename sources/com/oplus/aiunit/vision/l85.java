package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import androidx.media3.common.DebugViewProvider;
import com.coui.appcompat.panel.COUIPanelDragListener;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.jle;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l85 implements DebugViewProvider, haa, bv4.b, COUIPanelDragListener {
    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.v4.invoke$lambda$0();
    }

    @Override // androidx.media3.common.DebugViewProvider
    public final SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
        return DebugViewProvider.a(i, i2);
    }

    @Override // com.coui.appcompat.panel.COUIPanelDragListener
    public final boolean onDragWhileEditing() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.bv4.b
    public final void b(Long l) {
    }
}
