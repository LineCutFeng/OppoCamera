package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.rco;
import com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class qnk implements ListenerSet.Event, n2l.a, MusicTrimFragment.f, bkl, g8b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9077a;

    public /* synthetic */ qnk(Object obj) {
        this.f9077a = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        xf9 xf9 = (xf9) this.f9077a;
        Intrinsics.checkNotNullParameter(xf9, "this$0");
        xf9.d();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return sn4.a("intent getStringExtra exception:", (Exception) this.f9077a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$36((SimpleBasePlayer.State) this.f9077a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.g8b.a
    public final void onClick(int i) {
        z7b z7b = (z7b) this.f9077a;
        if (i == -2) {
            if (z7b != null) {
                z7b.onClickDownloadAndInstallNegativeButton();
            }
            ((rco.a) ceo.f2766a).c();
        } else if (i == -1) {
            if (z7b != null) {
                z7b.onClickDownloadAndInstallPositiveButton();
            }
            ((rco.a) ceo.f2766a).d();
        }
    }
}
