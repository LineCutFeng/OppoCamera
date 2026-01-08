package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLivePlaybackControl.kt */
/* loaded from: classes8.dex */
public final class qpd implements AVController.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ppd f9096a;

    public qpd(ppd ppd) {
        this.f9096a = ppd;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void a(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        ppd ppd = this.f9096a;
        boolean areEqual = Intrinsics.areEqual(ppd.f8599a, aVController);
        String str2 = ppd.c;
        if (!areEqual) {
            kg8.e(str2, "[onError] received move out AVController", null);
        } else if (!ppd.d) {
            kg8.e(str2, "[onError] avController not active", null);
        } else {
            AVController.c cVar = ppd.b;
            if (cVar != null) {
                cVar.a(aVController, i, i2, str);
            }
            zr2.e(bl2.a("[onError] what=", i, ", extra=", i2, ", details="), str, str2, null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void b(AVController aVController, AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(playbackState, "state");
        ppd ppd = this.f9096a;
        boolean areEqual = Intrinsics.areEqual(ppd.f8599a, aVController);
        String str = ppd.c;
        if (!areEqual) {
            kg8.e(str, "[onPlaybackStateChanged] received moved out AVController", null);
        } else if (!ppd.d) {
            kg8.e(str, "[onPlaybackStateChanged] avController not active", null);
        } else {
            kg8.e(str, "[onPlaybackStateChanged] state=" + playbackState + ", avController = " + aVController, null);
            AVController.c cVar = ppd.b;
            if (cVar != null) {
                cVar.b(aVController, playbackState);
            }
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void c(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        ppd ppd = this.f9096a;
        boolean areEqual = Intrinsics.areEqual(ppd.f8599a, aVController);
        String str2 = ppd.c;
        if (!areEqual) {
            kg8.e(str2, "[onInfo] received move out AVController", null);
        } else if (!ppd.d) {
            kg8.e(str2, "[onInfo] avController not active", null);
        } else {
            AVController.c cVar = ppd.b;
            if (cVar != null) {
                cVar.c(aVController, i, i2, str);
            }
        }
    }
}
