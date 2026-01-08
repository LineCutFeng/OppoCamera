package com.oplus.aiunit.vision;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SongPlayer.kt */
/* loaded from: classes11.dex */
public final class y0l extends Lambda implements Function0<AudioFocusRequest> {
    final /* synthetic */ a1l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y0l(a1l a1l) {
        super(0);
        this.this$0 = a1l;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(a1l a1l, int i) {
        Intrinsics.checkNotNullParameter(a1l, "this$0");
        kg8.b("SongPlayer", 3, "[onAudioFocusChange], focusChange= " + i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        a1l.b = z;
        if ((i == -2 || i == -1) && a1l.b()) {
            a1l.c();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final AudioFocusRequest invoke() {
        return new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.oplus.aiunit.vision.x0l
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                y0l.invoke$lambda$0(a1l.this, i);
            }
        }).build();
    }
}
