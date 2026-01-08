package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.concurrent.FutureTask;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultExecutor.kt */
@SourceDebugExtension({"SMAP\nDefaultExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultExecutor.kt\ncom/oplus/gallery/foundation/gallerypaging/DefaultExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
/* loaded from: classes9.dex */
public final class fa5 implements xha {
    public static Uri a() {
        return Uri.parse("content://com.oplus.gallery.database.provider.cache/albumTable");
    }

    @Override // com.oplus.aiunit.vision.xha
    public FutureTask execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        FutureTask futureTask = new FutureTask(runnable, Unit.INSTANCE);
        futureTask.run();
        return futureTask;
    }
}
