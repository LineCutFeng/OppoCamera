package androidx.media3.session;

import androidx.media3.common.Timeline;
import androidx.media3.session.MediaSessionLegacyStub;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub.ControllerLegacyCbForBroadcast f257a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ List c;
    public final /* synthetic */ List d;
    public final /* synthetic */ Timeline e;

    public /* synthetic */ t7(MediaSessionLegacyStub.ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast, AtomicInteger atomicInteger, List list, ArrayList arrayList, Timeline timeline) {
        this.f257a = controllerLegacyCbForBroadcast;
        this.b = atomicInteger;
        this.c = list;
        this.d = arrayList;
        this.e = timeline;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f257a.lambda$updateQueue$0(this.b, this.c, this.d, this.e);
    }
}
