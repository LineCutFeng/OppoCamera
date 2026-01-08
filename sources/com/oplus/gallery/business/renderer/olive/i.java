package com.oplus.gallery.business.renderer.olive;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function0<Unit> {
    final /* synthetic */ AVController $avController;
    final /* synthetic */ AVController.PlaybackState $playbackState;
    final /* synthetic */ b this$0;

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AVController $avController;
        final /* synthetic */ boolean $hasFocused;
        final /* synthetic */ AVController.PlaybackState $playbackState;
        final /* synthetic */ b.f $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, b.f fVar, AVController.PlaybackState playbackState, AVController aVController) {
            super(0);
            this.$hasFocused = z;
            this.$state = fVar;
            this.$playbackState = playbackState;
            this.$avController = aVController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOLivePlayerStateChanged] hasFocused = " + this.$hasFocused + ", operatorState = " + this.$state + ", playbackState = " + this.$playbackState + ", aVController = " + this.$avController.hashCode();
        }
    }

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13548a;

        static {
            int[] iArr = new int[AVController.PlaybackState.values().length];
            try {
                iArr[AVController.PlaybackState.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AVController.PlaybackState.PREPARED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13548a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(b bVar, AVController.PlaybackState playbackState, AVController aVController) {
        super(0);
        this.this$0 = bVar;
        this.$playbackState = playbackState;
        this.$avController = aVController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        b.f c = bVar.c();
        boolean d = this.this$0.b().d();
        kg8.i("OLiveStateOperator", new a(d, c, this.$playbackState, this.$avController), 2);
        AVController.PlaybackState playbackState = this.$playbackState;
        AVController.PlaybackState playbackState2 = AVController.PlaybackState.COMPLETED;
        if (playbackState.compareTo(playbackState2) >= 0) {
            this.this$0.c = Boolean.FALSE;
        }
        boolean z = true;
        if (c == b.f.OPERATION) {
            if (b.f13548a[this.$playbackState.ordinal()] == 1) {
                b.g(this.this$0, OLiveStateRequest.COVER_TO_VIDEO);
            } else {
                b.g(this.this$0, OLiveStateRequest.VIDEO_TO_COVER);
            }
        } else if (!d && c == b.f.RENDERER && this.this$0.d()) {
            if (b.f13548a[this.$playbackState.ordinal()] == 2) {
                b.g(this.this$0, OLiveStateRequest.COVER_TO_VIDEO);
            }
        }
        b.d b2 = this.this$0.b();
        if (this.$playbackState != playbackState2) {
            z = false;
        }
        b2.d = z;
    }
}
