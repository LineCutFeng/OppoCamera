package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.gallery.videoeditorpage.memories.business.time.TimeSetPickerView;
import com.oplus.gallery.videoeditorpage.memories.ui.LocalNumberPicker;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class jok implements ListenerSet.Event, LocalNumberPicker.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5981a;

    public /* synthetic */ jok(Object obj) {
        this.f5981a = obj;
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.ui.LocalNumberPicker.a
    public final void a(int i) {
        TimeSetPickerView timeSetPickerView = (TimeSetPickerView) this.f5981a;
        int i2 = TimeSetPickerView.k;
        kg8.e("TimeSetPickerView", yge.a(new StringBuilder("onTouchEnd mCurrentSecond = "), timeSetPickerView.h, ", value = ", i), null);
        timeSetPickerView.a();
        timeSetPickerView.h = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$52((SimpleBasePlayer.State) this.f5981a, (Player.Listener) obj);
    }
}
