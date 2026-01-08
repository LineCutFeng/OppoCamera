package com.oplusos.vfxsdk.doodleengine.stylus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StylusManager.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplusos/vfxsdk/doodleengine/stylus/StylusManager$registerVolumeChangeListener$1", "Landroid/content/BroadcastReceiver;", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class StylusManager$registerVolumeChangeListener$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StylusManager f16258a;

    public StylusManager$registerVolumeChangeListener$1(StylusManager stylusManager) {
        this.f16258a = stylusManager;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "android.media.VOLUME_CHANGED_ACTION") && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
            int i = StylusManager.D;
            this.f16258a.b();
        }
    }
}
