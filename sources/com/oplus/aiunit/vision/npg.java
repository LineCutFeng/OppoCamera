package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackControlManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackControlManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackControlManager.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackControlManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes8.dex */
public final class npg {

    /* renamed from: a  reason: collision with root package name */
    public final mbf f7701a;
    public final x2g b;
    public final Lazy c;
    public PlaybackControlType d = PlaybackControlType.LOCAL_PLAYBACK;
    public nia e;

    /* compiled from: PhotoPlaybackControlManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7702a;

        static {
            int[] iArr = new int[PlaybackControlType.values().length];
            try {
                iArr[PlaybackControlType.CASTING_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackControlType.LOCAL_PLAYBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackControlType.OLIVEPHOTO_PLAYBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7702a = iArr;
        }
    }

    public npg(urg urg, PhotoPlaybackViewModel.a aVar, vrg vrg, wrg wrg, xrg xrg, yrg yrg) {
        Intrinsics.checkNotNullParameter(urg, "audioControllerGetter");
        Intrinsics.checkNotNullParameter(aVar, "playerEventListener");
        Intrinsics.checkNotNullParameter(vrg, "playbackInfoChangedListener");
        Intrinsics.checkNotNullParameter(wrg, "mediaSourceStateGetter");
        Intrinsics.checkNotNullParameter(xrg, "isAllowPlay");
        Intrinsics.checkNotNullParameter(yrg, "isInDetailsModeGetter");
        AVController.a.C1016a aVar2 = AVController.a.f15530a;
        this.f7701a = new mbf(aVar, urg, vrg, wrg);
        x2g x2g = new x2g(aVar2, aVar, urg, vrg, wrg, xrg, yrg);
        x2g.i = true;
        this.b = x2g;
        this.c = LazyKt.lazy(new opg(aVar));
        this.e = x2g;
    }

    public final nia a(PlaybackControlType playbackControlType) {
        Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
        int i = a.f7702a[playbackControlType.ordinal()];
        if (i == 1) {
            return this.f7701a;
        }
        if (i == 2) {
            return this.b;
        }
        if (i == 3) {
            return (nia) this.c.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void b(PlaybackControlType playbackControlType) {
        Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
        this.d = playbackControlType;
        nia a2 = a(playbackControlType);
        kg8.e("PhotoPlaybackControlManager", "switchPlayer, old=" + this.e + " new=" + a2, null);
        if (!Intrinsics.areEqual(this.e, a2)) {
            this.e.l(false);
            this.e = a2;
            a2.l(true);
        }
    }
}
