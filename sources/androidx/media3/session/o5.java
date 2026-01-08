package androidx.media3.session;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o5 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f204a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o5(Object obj, int i) {
        this.f204a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f204a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((MediaLibrarySessionImpl) obj).lambda$onGetItemOnHandler$8(runnable);
                return;
            default:
                ((Handler) obj).post(runnable);
                return;
        }
    }
}
