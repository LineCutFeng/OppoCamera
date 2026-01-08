package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j6i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5779a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j6i(Object obj, int i) {
        this.f5779a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f5779a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                l6i l6i = (l6i) obj;
                Intrinsics.checkNotNullParameter(l6i, "this$0");
                d3a<l6i> d3a = l6i.j;
                if (d3a != null) {
                    d3a.a(l6i);
                    return;
                }
                return;
            default:
                LocalAudioFragment localAudioFragment = (LocalAudioFragment) obj;
                int i3 = LocalAudioFragment.z;
                Intrinsics.checkNotNullParameter(localAudioFragment, "this$0");
                if (!e8k.g()) {
                    localAudioFragment.W1().b();
                    return;
                }
                return;
        }
    }
}
