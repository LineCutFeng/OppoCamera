package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.framework.abilities.hardware.audio.a;
import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class w0b implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11511a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w0b(Object obj, int i) {
        this.f11511a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f11511a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((List) obj2).forEach(new x0b((gjc) obj, 0));
                return;
            case 1:
                ((IAudioVolumeController.a) obj).c(((a) obj2).i, IAudioVolumeController.AudioMode.AUDIO_MODE_INVALID);
                return;
            default:
                IOStream.U((IOConsumer) obj2, obj);
                return;
        }
    }
}
