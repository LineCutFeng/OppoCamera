package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HardwareAudioVolumeImpl.kt */
/* loaded from: classes9.dex */
public final class sn9 extends smb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f10003a;

    public sn9(b bVar) {
        this.f10003a = bVar;
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        b bVar = this.f10003a;
        if (!bVar.d) {
            Set<Map.Entry<String, IAudioVolumeController>> entrySet = bVar.g.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
            for (Map.Entry<String, IAudioVolumeController> entry : entrySet) {
                IAudioVolumeController value = entry.getValue();
                if (value.j() <= 0) {
                    value.b();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void h() {
        b bVar = this.f10003a;
        if (bVar.d) {
            Set<Map.Entry<String, IAudioVolumeController>> set = null;
            kg8.e("HardwareAudioVolumeImpl", "[lifecycleListenerAdapter] isShouldAutoPlay onBackground reset all audio controller", null);
            HashMap<String, IAudioVolumeController> hashMap = bVar.g;
            if (hashMap != null) {
                set = hashMap.entrySet();
            }
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IAudioVolumeController iAudioVolumeController = (IAudioVolumeController) ((Map.Entry) it.next()).getValue();
                    iAudioVolumeController.b();
                    iAudioVolumeController.f();
                    iAudioVolumeController.i();
                }
            }
        }
    }
}
