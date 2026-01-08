package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dw8 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3447a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dw8(Object obj, int i) {
        this.f3447a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i = this.f3447a;
        boolean z2 = true;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Context context = (Context) obj3;
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                sw8 sw8 = hw8.e;
                sw8.getClass();
                if (!hh2.f()) {
                    kg8.c("GeoSceneLimitProcessor", 3, tw8.INSTANCE);
                } else if (!hh2.d()) {
                    kg8.c("GeoSceneLimitProcessor", 3, uw8.INSTANCE);
                } else if (!sw8.b) {
                    kg8.c("GeoSceneLimitProcessor", 3, vw8.INSTANCE);
                } else {
                    if (nt.c()) {
                        sw8.f10116a = false;
                    }
                    if (sw8.e()) {
                        kg8.c("GeoSceneLimitProcessor", 3, ww8.INSTANCE);
                    } else {
                        if (context != null) {
                            z = TextUtils.equals(Settings.Global.getString(context.getContentResolver(), "debug_gamemode_value"), "1");
                        } else {
                            z = false;
                        }
                        if (z) {
                            kg8.c("GeoSceneLimitProcessor", 3, xw8.INSTANCE);
                        } else {
                            z2 = false;
                        }
                    }
                }
                if (!z2) {
                    qi8.b("GeoCacheService.scheduleJob", new gw8(0));
                }
                return null;
            default:
                r86 r86 = (r86) obj3;
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                Object obj4 = r86.r0;
                r86.getClass();
                kg8.e("EditablePhotoPage", "[initCameraAddressResolver]", null);
                gzb.e(r86.c);
                gq1.p(r86.c, !bq4.b("is_region_cn"), bq4.b("feature_is_camera_config_new_project"));
                return null;
        }
    }
}
