package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.tablayout.COUITab;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class eok implements ListenerSet.Event, PhotoPresentGuideDialogBuilder.a, nd6.a, COUITabLayoutMediator.OnConfigureTabCallback, zd6.e, bkl, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3785a;

    public /* synthetic */ eok(Object obj, int i) {
        this.f3785a = obj;
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return UncheckedFilterInputStream.s((UncheckedFilterInputStream) this.f3785a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$48((SimpleBasePlayer.State) this.f3785a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        TransformCapsuleStateView transformCapsuleStateView = (TransformCapsuleStateView) this.f3785a;
        int i = TransformCapsuleStateView.x;
        Intrinsics.checkNotNullParameter(transformCapsuleStateView, "this$0");
        transformCapsuleStateView.w.postValue(TransformCapsuleStateView.CapsuleTransformState.VISIBLE);
    }

    @Override // com.coui.appcompat.tablayout.COUITabLayoutMediator.OnConfigureTabCallback
    public final void onConfigureTab(COUITab cOUITab, int i) {
        DiySizePanelFragment diySizePanelFragment = (DiySizePanelFragment) this.f3785a;
        int i2 = DiySizePanelFragment.o;
        Intrinsics.checkNotNullParameter(diySizePanelFragment, "this$0");
        Intrinsics.checkNotNullParameter(cOUITab, "tab");
        String[] strArr = diySizePanelFragment.f;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabNames");
            strArr = null;
        }
        cOUITab.setText(strArr[i]);
    }
}
