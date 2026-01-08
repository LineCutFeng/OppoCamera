package com.oplus.gallery.framework.abilities.hardware.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HardwareAudioVolumeImpl.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/hardware/audio/HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2", "Landroid/content/BroadcastReceiver;", "hardwareability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHardwareAudioVolumeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareAudioVolumeImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/audio/HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1855#2,2:253\n*S KotlinDebug\n*F\n+ 1 HardwareAudioVolumeImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/audio/HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2\n*L\n208#1:253,2\n*E\n"})
/* loaded from: classes9.dex */
public final class HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f14141a;

    public HardwareAudioVolumeImpl$registerReceiverIfNecessary$1$1$1$2(b bVar) {
        this.f14141a = bVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            kg8.o("HardwareAudioVolumeImpl", "registerReceiver onReceive intent is null", null);
        } else if (context == null) {
            kg8.o("HardwareAudioVolumeImpl", "registerReceiver onReceive context is null", null);
        } else {
            Iterator<b.a> it = this.f14141a.i.iterator();
            while (it.hasNext()) {
                it.next().a(intent);
            }
        }
    }
}
