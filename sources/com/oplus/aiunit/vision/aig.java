package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
/* loaded from: classes7.dex */
public final class aig extends lyg {
    public static boolean j;
    public final PhotoViewModel c;
    public boolean e;
    public boolean f;
    public boolean g;
    public final MutableLiveData<PlayerStateOnNetwork> d = new MutableLiveData<>();
    public final Lazy h = LazyKt.lazy(new a(this));
    public final Lazy i = LazyKt.lazy(new b(this));

    /* compiled from: PhotoOnlinePlayerViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ aig this$0;

        /* compiled from: PhotoOnlinePlayerViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.aig$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0092a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final C0092a INSTANCE = new C0092a();

            public C0092a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                Boolean bool = null;
                Boolean valueOf = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : Boolean.valueOf(photoItemViewData2.m());
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    bool = Boolean.valueOf(photoItemViewData.m());
                }
                return Boolean.valueOf(Intrinsics.areEqual(valueOf, bool));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(aig aig) {
            super(0);
            this.this$0 = aig;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(this.this$0.c.H().f, C0092a.INSTANCE);
        }
    }

    /* compiled from: PhotoOnlinePlayerViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<NetworkMonitor.b> {
        final /* synthetic */ aig this$0;

        /* compiled from: PhotoOnlinePlayerViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onNetworkChanged]: on wifi";
            }
        }

        /* compiled from: PhotoOnlinePlayerViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.aig$b$b  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0093b extends Lambda implements Function0<String> {
            public static final C0093b INSTANCE = new C0093b();

            public C0093b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onNetworkChanged]: on mobile";
            }
        }

        /* compiled from: PhotoOnlinePlayerViewModel.kt */
        /* loaded from: classes7.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onNetworkChanged]: no network";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(aig aig) {
            super(0);
            this.this$0 = aig;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(aig aig, NetworkMonitor.ConnectType connectType, boolean z) {
            Intrinsics.checkNotNullParameter(aig, "this$0");
            Intrinsics.checkNotNullParameter(connectType, "<anonymous parameter 0>");
            if (NetworkMonitor.d()) {
                kg8.i("PhotoOnlinePlayerViewModel", a.INSTANCE, 2);
                bd2.f(aig.d, aig.i(aig, true));
            } else if (NetworkMonitor.b()) {
                kg8.i("PhotoOnlinePlayerViewModel", C0093b.INSTANCE, 2);
                if (aig.j) {
                    bd2.f(aig.d, aig.i(aig, false));
                    return;
                }
                aig.h(aig);
                bd2.f(aig.d, PlayerStateOnNetwork.PAUSED_ON_MOBILE);
            } else {
                kg8.i("PhotoOnlinePlayerViewModel", c.INSTANCE, 2);
                aig.h(aig);
                bd2.f(aig.d, PlayerStateOnNetwork.PAUSED_ON_NO_NETWORK);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final NetworkMonitor.b invoke() {
            return new fig(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aig(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.c = photoViewModel;
    }

    public static final void h(aig aig) {
        boolean z;
        boolean q = aig.j().q();
        if (aig.e || q || aig.f) {
            z = true;
        } else {
            z = false;
        }
        aig.e = z;
        if (q) {
            aig.j().w();
        }
        kg8.i("PhotoOnlinePlayerViewModel", new big(aig, q), 2);
    }

    public static final PlayerStateOnNetwork i(aig aig, boolean z) {
        PlayerStateOnNetwork playerStateOnNetwork;
        if (aig.e && aig.g) {
            aig.j().x(null);
            if (z) {
                playerStateOnNetwork = PlayerStateOnNetwork.PLAYING_ON_WIFI;
            } else {
                playerStateOnNetwork = PlayerStateOnNetwork.PLAYING_ON_MOBILE;
            }
        } else if (aig.j().q()) {
            playerStateOnNetwork = PlayerStateOnNetwork.KEEP_PLAYING;
        } else {
            playerStateOnNetwork = PlayerStateOnNetwork.KEEP_PAUSED;
        }
        kg8.i("PhotoOnlinePlayerViewModel", new cig(aig, playerStateOnNetwork), 2);
        if (aig.g) {
            aig.e = false;
        }
        return playerStateOnNetwork;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new iig(this, null), 2, null);
    }

    public final PhotoPlaybackViewModel j() {
        return this.c.U();
    }

    public final boolean m() {
        if ((!vid.d() || !NetworkMonitor.d) && n()) {
            return false;
        }
        if (!NetworkMonitor.b() || !n()) {
            return true;
        }
        return j;
    }

    public final boolean n() {
        PhotoItemViewData f = e7j.f(this.c.H());
        if (f == null || !f.m()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r0 == false) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o() {
        /*
            r3 = this;
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r0 = r3.j()
            boolean r0 = r0.p()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0023
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r0 = r3.j()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.qch> r0 = r0.h
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.qch r0 = (com.oplus.aiunit.vision.qch) r0
            if (r0 == 0) goto L_0x0020
            boolean r0 = r0.q
            if (r0 != r1) goto L_0x0020
            r0 = r1
            goto L_0x0021
        L_0x0020:
            r0 = r2
        L_0x0021:
            if (r0 != 0) goto L_0x002a
        L_0x0023:
            boolean r3 = r3.n()
            if (r3 == 0) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aig.o():boolean");
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        NetworkMonitor.f((NetworkMonitor.b) this.i.getValue());
    }

    public final boolean p() {
        if ((!vid.d() || !NetworkMonitor.d || (NetworkMonitor.b() && !j)) && n()) {
            return true;
        }
        return false;
    }
}
