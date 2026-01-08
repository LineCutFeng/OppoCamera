package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.ocloudsync.http.data.CloudKitResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudNetApi.kt */
/* loaded from: classes9.dex */
public final class in3 implements x41<CloudKitResponse> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f5559a;

    public in3(Map<String, String> map) {
        this.f5559a = map;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        kg8.o("CloudNetApi", "onFailed, code=" + i + ", msg=" + str + ' ', null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.x41
    public final void onSuccess(CloudKitResponse cloudKitResponse) {
        boolean z;
        CloudKitResponse cloudKitResponse2 = cloudKitResponse;
        Context context = null;
        kg8.e("CloudNetApi", "onSuccess, response=" + cloudKitResponse2, null);
        if (cloudKitResponse2 == null || cloudKitResponse2.getCode() != 200) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            String obj = this.f5559a.toString();
            String str = tr3.f10479a;
            r8j.l(context2, str, "key_last_push_init_params", obj);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            r8j.l(context, str, "key_shared_album_push_schr", cloudKitResponse2.getSchr());
        }
    }
}
