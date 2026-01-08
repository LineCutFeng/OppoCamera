package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class u2b implements InputConnectionCompat.OnCommitContentListener, ListenerSet.Event, fel.a, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10627a;

    public /* synthetic */ u2b(Object obj) {
        this.f10627a = obj;
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Context context = (Context) this.f10627a;
        int i = mwe.f7357a;
        Intrinsics.checkNotNullParameter(context, "$context");
        new a7l.a((Object) context, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("onPause: ", (String) this.f10627a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.h((SimpleBasePlayer.State) this.f10627a, (Player.Listener) obj);
    }

    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
    public final boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
        return InputConnectionCompat.a((View) this.f10627a, inputContentInfoCompat, i, bundle);
    }
}
