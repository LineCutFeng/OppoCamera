package com.oplus.aiunit.vision;

import android.hardware.SyncFence;
import androidx.graphics.surface.SurfaceControlV33;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import org.apache.commons.codec.language.bm.PhoneticEngine;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ikl implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5535a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ikl(Object obj, int i) {
        this.f5535a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f5535a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                SurfaceControlV33.Transaction.setBuffer$lambda$0((Function1) obj2, (SyncFence) obj);
                return;
            case 1:
                PhoneticEngine.c((Map) obj2, (Rule.Phoneme) obj);
                return;
            default:
                FileAlterationObserver.e((FileAlterationObserver) obj2, (FileEntry) obj);
                return;
        }
    }
}
