package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.did;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* compiled from: NetworkExecutor.kt */
/* loaded from: classes9.dex */
public final class fid extends hhd<pyi<Object>> {
    public final /* synthetic */ Context d;
    public final /* synthetic */ x41<Object> e;
    public final /* synthetic */ NetworkRequest<Object, Object> f;

    public fid(Context context, x41<Object> x41, NetworkRequest<Object, Object> networkRequest) {
        this.d = context;
        this.e = x41;
        this.f = networkRequest;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [com.oplus.aiunit.vision.pyi, T] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.aiunit.vision.pyi, T] */
    /* JADX WARN: Type inference failed for: r4v16, types: [com.oplus.aiunit.vision.pyi, T] */
    /* JADX WARN: Type inference failed for: r4v18, types: [com.oplus.aiunit.vision.pyi, T] */
    @Override // com.oplus.aiunit.vision.hhd
    public final pyi b() {
        Object obj;
        Integer num;
        Object obj2 = LongBgTaskQuotaManager.f13303a;
        Context context = this.d;
        LongBgTaskQuotaManager.a(context, "NetworkExecutor.enqueue->NetTask.doTask");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        x41<Object> x41 = this.e;
        NetworkRequest<Object, Object> networkRequest = this.f;
        try {
            Result.Companion companion = Result.Companion;
            lom trafficStrategy = networkRequest.getTrafficStrategy();
            if (trafficStrategy == null) {
                did.f3289a.getClass();
                objectRef.element = did.a(networkRequest);
            } else if (!trafficStrategy.b()) {
                did.f3289a.getClass();
                objectRef.element = did.c(context, networkRequest);
            } else {
                did.f3289a.getClass();
                objectRef.element = did.a(networkRequest);
                x41 = new did.a(x41, new eid(networkRequest, objectRef, trafficStrategy, context));
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("NetworkExecutor", "doTask, failed! error=", r4);
            objectRef.element = pyi.d(-1, r4.getMessage());
        }
        StringBuilder sb = new StringBuilder("doTask, responseBean.code=");
        pyi pyi = (pyi) objectRef.element;
        if (pyi != null) {
            num = Integer.valueOf(pyi.a());
        } else {
            num = null;
        }
        sb.append(num);
        kg8.e("NetworkExecutor", sb.toString(), null);
        bx2<Object> callbackConvert = networkRequest.getCallbackConvert();
        if (callbackConvert != null) {
            callbackConvert.a((pyi) objectRef.element, x41);
        }
        LongBgTaskQuotaManager.d(context, "NetworkExecutor.enqueue->NetTask.doTask");
        return (pyi) objectRef.element;
    }
}
