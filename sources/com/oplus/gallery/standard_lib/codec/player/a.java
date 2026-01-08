package com.oplus.gallery.standard_lib.codec.player;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper;
import com.oplus.gallery.standard_lib.codec.player.adapter.b;
import com.oplus.gallery.standard_lib.codec.player.adapter.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ AVPlayer this$0;

    /* compiled from: AVPlayer.kt */
    /* renamed from: com.oplus.gallery.standard_lib.codec.player.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public /* synthetic */ class C1017a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15543a;

        static {
            int[] iArr = new int[PlayerAdapter.PlayerVendor.values().length];
            try {
                iArr[PlayerAdapter.PlayerVendor.TBL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerAdapter.PlayerVendor.SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerAdapter.PlayerVendor.MEDIA3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15543a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(AVPlayer aVPlayer) {
        super(0);
        this.this$0 = aVPlayer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PlayerAdapter playerAdapter;
        AVPlayer aVPlayer = this.this$0;
        int i = C1017a.f15543a[aVPlayer.b.ordinal()];
        if (i == 1) {
            AVPlayer aVPlayer2 = this.this$0;
            playerAdapter = new i(aVPlayer2.f15532a, aVPlayer2.c, aVPlayer2.d);
        } else if (i == 2) {
            playerAdapter = new b();
        } else if (i != 3) {
            AVPlayer aVPlayer3 = this.this$0;
            playerAdapter = new i(aVPlayer3.f15532a, aVPlayer3.c, aVPlayer3.d);
        } else {
            playerAdapter = new SessionPlayerWrapper(this.this$0.f15532a);
        }
        aVPlayer.f = playerAdapter;
        AVPlayer aVPlayer4 = this.this$0;
        aVPlayer4.f.e(aVPlayer4);
        this.this$0.z(AVController.PlaybackState.IDLE);
    }
}
