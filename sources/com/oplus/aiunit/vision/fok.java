package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.extensions.core.util.function.Predicate;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumPanelDialog;
import com.oplus.gallery.photoeditor.editingvvm.aihd.animation.AihdEffectView;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.vfxsdk.magicediteffect.VFXTextureView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class fok implements ListenerSet.Event, Predicate, PanelDialog.d, fel.a, VFXTextureView.e, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4226a;

    public /* synthetic */ fok(Object obj) {
        this.f4226a = obj;
    }

    @Override // com.oplus.gallery.standard_lib.ui.panel.PanelDialog.d
    public final void a() {
        SelectionAlbumPanelDialog selectionAlbumPanelDialog = (SelectionAlbumPanelDialog) this.f4226a;
        int i = SelectionAlbumPanelDialog.C;
        Intrinsics.checkNotNullParameter(selectionAlbumPanelDialog, "this$0");
        if (selectionAlbumPanelDialog.B > 0) {
            selectionAlbumPanelDialog.backToFirstPanel();
            selectionAlbumPanelDialog.B--;
            return;
        }
        selectionAlbumPanelDialog.A = true;
        selectionAlbumPanelDialog.dismiss();
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Context context = (Context) this.f4226a;
        int i = mwe.f7357a;
        Intrinsics.checkNotNullParameter(context, "$context");
        new a7l.a((Object) context, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView.e
    public final void f() {
        AihdEffectView aihdEffectView = (AihdEffectView) this.f4226a;
        int i = AihdEffectView.f;
        Intrinsics.checkNotNullParameter(aihdEffectView, "this$0");
        kg8.e("AihdEffectView", "[init] onRepairEffectFinish", null);
        aihdEffectView.getClass();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.f4226a).toString();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$49((SimpleBasePlayer.State) this.f4226a, (Player.Listener) obj);
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateSplitPairRule$lambda$3((SplitPairRule) this.f4226a, (Pair) obj);
    }
}
