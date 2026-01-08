package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.filllight.callback.CloudFillLightCallback;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import com.oplus.aiunit.vision.xw1;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class qf3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8963a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qf3(int i, Object obj, Object obj2, Object obj3) {
        this.f8963a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8963a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                CloudFillLightClient.a((CloudFillLightClient) obj3, (CloudFillLightRequest) obj2, (CloudFillLightCallback) obj);
                return;
            case 1:
                Context context = (Context) obj3;
                SyncStateInfoCreator.c.b bVar = (SyncStateInfoCreator.c.b) obj2;
                SyncStateInfoCreator.c cVar = (SyncStateInfoCreator.c) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                Intrinsics.checkNotNullParameter(cVar, "this$1");
                Activity activity = (Activity) context;
                if (yt4.a(activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.c.b.C0813b(context));
                    return;
                }
                do3.k(activity, true, CloudSyncOpenEntrance.MAIN_TIP, false, SyncStateInfoCreator.c.b.C0814c.INSTANCE, 24);
                SyncStateInfoCreator.f(bVar.f13552a, cVar.f13551a, null, false);
                return;
            default:
                ConcurrentHashMap<String, xw1.b> concurrentHashMap = xw1.g;
                ((n5m) obj3).c(new z5m(obj2, (Bitmap) obj));
                return;
        }
    }
}
