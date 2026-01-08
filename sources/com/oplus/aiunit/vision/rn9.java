package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rn9 implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f9546a;

    public /* synthetic */ rn9(b bVar) {
        this.f9546a = bVar;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        Boolean l6;
        b bVar = this.f9546a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        h7a h7a = bVar.b;
        if (!(h7a == null || (l6 = h7a.l6("video_auto_play", true)) == null)) {
            bVar.d = l6.booleanValue();
            synchronized (bVar) {
                Collection<IAudioVolumeController> values = bVar.g.values();
                Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                for (IAudioVolumeController iAudioVolumeController : values) {
                    if (bVar.d) {
                        iAudioVolumeController.b();
                    } else {
                        iAudioVolumeController.a();
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
