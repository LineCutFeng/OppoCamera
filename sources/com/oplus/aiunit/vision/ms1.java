package com.oplus.aiunit.vision;

import com.oplus.sharealbum.net.ApiResponse;
import java.net.UnknownHostException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseObserver.kt */
/* loaded from: classes11.dex */
public abstract class ms1<T> implements vsd<ApiResponse<T>> {
    public abstract void a(int i, String str);

    public abstract void b(T t);

    @Override // com.oplus.aiunit.vision.vsd
    public final void onError(Throwable th) {
        int i;
        Intrinsics.checkNotNullParameter(th, "e");
        if (th instanceof UnknownHostException) {
            i = -99999;
        } else {
            i = -1;
        }
        a(i, th.getMessage());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.ms1<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.vsd
    public final void onNext(Object obj) {
        ApiResponse apiResponse = (ApiResponse) obj;
        Intrinsics.checkNotNullParameter(apiResponse, "t");
        if (apiResponse.isSuccess()) {
            b(apiResponse.getData());
        } else {
            a(apiResponse.getCode(), apiResponse.getErrMsg());
        }
    }

    @Override // com.oplus.aiunit.vision.vsd
    public final void onSubscribe(mm5 mm5) {
        Intrinsics.checkNotNullParameter(mm5, "d");
    }

    @Override // com.oplus.aiunit.vision.vsd
    public final void onComplete() {
    }
}
