package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.source.MediaLoadData;
import com.oplus.tbl.exoplayer2.source.MediaSourceEventListener;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class b5l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2223a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b5l(int i, Object obj, Object obj2, Object obj3) {
        this.f2223a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX INFO: finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2223a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj3;
                CountDownLatch countDownLatch = (CountDownLatch) obj2;
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(function0, "$block");
                Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
                Intrinsics.checkNotNullParameter(str, "$tag");
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        function0.invoke();
                    } catch (SQLiteException e) {
                        yzb.c("MetaInfoLookUpTable", e.getMessage(), e);
                    }
                    countDownLatch.countDown();
                    yzb.a("MetaInfoLookUpTable", str + " cost = " + (System.currentTimeMillis() - currentTimeMillis));
                    return;
                } catch (Throwable th) {
                    countDownLatch.countDown();
                    throw th;
                }
            case 1:
                ((AudioRendererEventListener.EventDispatcher) obj3).lambda$inputFormatChanged$2((Format) obj2, (DecoderReuseEvaluation) obj);
                return;
            default:
                ((MediaSourceEventListener.EventDispatcher) obj3).lambda$downstreamFormatChanged$5((MediaSourceEventListener) obj2, (MediaLoadData) obj);
                return;
        }
    }
}
