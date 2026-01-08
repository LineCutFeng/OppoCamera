package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.breakframe.client.AiBreakFrameClient;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PopoutFetcher.kt */
@SourceDebugExtension({"SMAP\nPopoutFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopoutFetcher.kt\ncom/oplus/gallery/collagepage/viewmodel/popout/PopoutFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,966:1\n1#2:967\n*E\n"})
/* loaded from: classes8.dex */
public final class cih {

    /* renamed from: a  reason: collision with root package name */
    public final Function2<TemporaryFileCategory, File, Unit> f2807a;
    public final CoroutineScope b;
    public final AiBreakFrameClient c;
    public final uhh d;

    public cih(Application application, Function3 function3, Function2 function2, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function3, "onCreateTemporaryFile");
        Intrinsics.checkNotNullParameter(function2, "onReleaseTemporaryFile");
        Intrinsics.checkNotNullParameter(coroutineScope, "viewModelScope");
        this.f2807a = function2;
        this.b = coroutineScope;
        this.c = new AiBreakFrameClient(application, application.getPackageName());
        this.d = new uhh(application, function3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0156  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dih a(com.oplus.aiunit.vision.fih r22) {
        /*
        // Method dump skipped, instructions count: 357
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cih.a(com.oplus.aiunit.vision.fih):com.oplus.aiunit.vision.dih");
    }
}
