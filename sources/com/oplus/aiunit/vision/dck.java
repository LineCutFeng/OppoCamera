package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumCreateUserCase.kt */
/* loaded from: classes11.dex */
public final class dck extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ eck f3197a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dck(eck eck, Looper looper) {
        super(looper);
        this.f3197a = eck;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        if (!this.f3197a.b) {
            this.f3197a.b = true;
            Function1<ApiResponse<SharedAlbumResponse>, Unit> function1 = this.f3197a.f3636a;
            ApiResponse<SharedAlbumResponse> apiResponse = new ApiResponse<>();
            apiResponse.setCode(-888);
            apiResponse.setErrMsg("request is time out");
            function1.invoke(apiResponse);
        }
    }
}
