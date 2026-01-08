package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class cff extends Lambda implements Function1<PlayerStateOnNetwork, Unit> {
    final /* synthetic */ PhotoConcisePlaybackSection this$0;

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PlayerStateOnNetwork $playUIState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlayerStateOnNetwork playerStateOnNetwork) {
            super(0);
            this.$playUIState = playerStateOnNetwork;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[playerStateOnNetworkForOnlineVideo] playUIState=" + this.$playUIState;
        }
    }

    /* compiled from: PhotoConcisePlaybackSection.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2774a;

        static {
            int[] iArr = new int[PlayerStateOnNetwork.values().length];
            try {
                iArr[PlayerStateOnNetwork.PAUSED_ON_MOBILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerStateOnNetwork.PAUSED_ON_NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2774a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cff(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        super(1);
        this.this$0 = photoConcisePlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlayerStateOnNetwork playerStateOnNetwork) {
        invoke(playerStateOnNetwork);
        return Unit.INSTANCE;
    }

    public final void invoke(PlayerStateOnNetwork playerStateOnNetwork) {
        int i;
        kg8.i("PhotoConcisePlaybackSection", new a(playerStateOnNetwork), 2);
        if (playerStateOnNetwork == null) {
            i = -1;
        } else {
            i = b.f2774a[playerStateOnNetwork.ordinal()];
        }
        if (i == 1) {
            PhotoConcisePlaybackSection photoConcisePlaybackSection = this.this$0;
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
            photoConcisePlaybackSection.h0(false);
        } else if (i != 2) {
            vch vch = this.this$0.j;
            if (vch != null) {
                vch.b();
            }
        } else {
            vch vch2 = this.this$0.j;
            if (vch2 != null) {
                vch2.b();
            }
            this.this$0.h0(false);
            if (this.this$0.b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                kim.g(R$string.common_network_disconnected);
            }
        }
    }
}
