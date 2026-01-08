package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.a;
import java.util.Objects;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class x0b implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11923a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x0b(Object obj, int i) {
        this.f11923a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f11923a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                gjc gjc = (gjc) obj2;
                gjc gjc2 = (gjc) obj;
                if (gjc.a() && !gjc2.a() && Objects.equals(gjc2.q, gjc.q)) {
                    gjc2.r = gjc.r;
                    gjc2.s = gjc.s;
                    gjc2.t = gjc.t;
                    gjc2.u = gjc.u;
                    gjc2.v = gjc.v;
                    gjc2.w = gjc.w;
                }
                if (gjc.f.equals(gjc2.I)) {
                    String str = gjc2.f;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    gjc.f = str;
                }
                if (gjc2.f.equals(gjc.I)) {
                    String str2 = gjc.f;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    gjc2.f = str2;
                    return;
                }
                return;
            default:
                ((IAudioVolumeController.a) obj).c(((a) obj2).i, IAudioVolumeController.AudioMode.AUDIO_MODE_INVALID);
                return;
        }
    }
}
