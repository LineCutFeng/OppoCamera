package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class id1 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5449a;
    public final /* synthetic */ Object b;

    public /* synthetic */ id1(Object obj, int i) {
        this.f5449a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f5449a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((IAudioVolumeController.a) obj).d((IAudioVolumeController.AudioMode) obj2);
                return;
            default:
                ((StringBuilder) obj2).append((CharSequence) obj);
                return;
        }
    }
}
