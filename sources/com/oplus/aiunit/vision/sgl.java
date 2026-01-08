package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.aiunit.vision.qfb;
import com.oplus.aiunit.vision.xgi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SuggestionCacheHandler.kt */
/* loaded from: classes9.dex */
public final class sgl extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final qfb f9922a;
    public final xgi b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sgl(qfb qfb, xgi xgi, Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        Intrinsics.checkNotNullParameter(xgi, "searchRecommendCacheManager");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.f9922a = qfb;
        this.b = xgi;
    }

    public final void a(int i) {
        sum.a("[updateCache] taskMask:", i, "Search.SuggestionCacheHandler", null);
        qfb qfb = this.f9922a;
        Job job = qfb.e;
        y41 y41 = y41.f12395a;
        if (job == null || !(!job.isCancelled())) {
            qfb.e = ew4.c(y41, Dispatchers.getIO(), CoroutineStart.DEFAULT, new qfb.b(qfb, qfb.d, i), new vd8(i) { // from class: com.oplus.aiunit.vision.pfb
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    qfb qfb2 = qfb.this;
                    int i2 = this.b;
                    Intrinsics.checkNotNullParameter(qfb2, "this$0");
                    qfb2.d.m = true;
                    qfb2.a();
                    qfb2.f8969a.getContentResolver().notifyChange(amj.j, null);
                    qfb2.f8969a.getContentResolver().notifyChange(amj.o, null);
                    qfb2.e = null;
                    kg8.e("Search.KeywordCacheManager", "[updateCache] KeywordCacheUpdateTask taskMask = " + i2 + " future done", null);
                }
            });
        } else {
            kg8.K("Search.KeywordCacheManager", "[updateCache] keywordCachingTask is already running", null);
        }
        xgi xgi = this.b;
        Job job2 = xgi.e;
        if (job2 == null || !(!job2.isCancelled())) {
            long currentTimeMillis = System.currentTimeMillis();
            xgi.e = ew4.c(y41, Dispatchers.getIO(), CoroutineStart.DEFAULT, new xgi.a(i, xgi.d, xgi.b, xgi.c), new vd8(currentTimeMillis) { // from class: com.oplus.aiunit.vision.wgi
                public final /* synthetic */ long b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    xgi xgi2 = xgi.this;
                    Intrinsics.checkNotNullParameter(xgi2, "this$0");
                    xgi2.e = null;
                    xgi2.f12112a.getContentResolver().notifyChange(amj.k, null);
                    StringBuilder sb = new StringBuilder("[updateCache] SearchRecommendTask costTime:");
                    kg8 kg8 = kg8.f6299a;
                    sb.append(System.currentTimeMillis() - this.b);
                    kg8.e("Search.RecommendCacheManager", sb.toString(), null);
                }
            });
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.what;
        if (i == 1) {
            a(8);
        } else if (i == 2) {
            a(2);
        } else if (i == 3) {
            a(-1);
        } else if (i == 4) {
            a(32);
        } else if (i != 5) {
            a(-1);
        } else {
            a(4);
        }
    }
}
