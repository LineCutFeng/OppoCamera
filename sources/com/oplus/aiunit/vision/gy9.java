package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.j0c;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyHttpDnskitHelper.kt */
/* loaded from: classes6.dex */
public final class gy9 implements j0c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r8a f4842a;

    public gy9(r8a r8a) {
        this.f4842a = r8a;
    }

    @Override // com.oplus.aiunit.vision.j0c.a
    public final boolean a(String str, String str2, Throwable th, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "format");
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        this.f4842a.i(str, str2, th);
        return true;
    }

    @Override // com.oplus.aiunit.vision.j0c.a
    public final boolean b(String str, String str2, Throwable th, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "format");
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        this.f4842a.e(str, str2, th);
        return true;
    }

    @Override // com.oplus.aiunit.vision.j0c.a
    public final boolean c(String str, String str2, Throwable th, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "format");
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        this.f4842a.d(str, str2, th);
        return true;
    }

    @Override // com.oplus.aiunit.vision.j0c.a
    public final boolean d(String str, String str2, Throwable th, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "format");
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        this.f4842a.w(str, str2, th);
        return true;
    }

    @Override // com.oplus.aiunit.vision.j0c.a
    public final boolean e(String str, String str2, Throwable th, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "format");
        Intrinsics.checkNotNullParameter(objArr, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        this.f4842a.v(str, str2, th);
        return true;
    }
}
