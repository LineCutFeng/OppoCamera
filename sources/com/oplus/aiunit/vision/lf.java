package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.d4a;
import com.oplus.gallery.olivesdk.util.GLog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairRequestObserver.kt */
/* loaded from: classes10.dex */
public final class lf {

    /* renamed from: a  reason: collision with root package name */
    public final a f6735a = new a(this);
    public d4a b;
    public Function1<? super mf, Unit> c;

    /* compiled from: AIRepairRequestObserver.kt */
    /* loaded from: classes10.dex */
    public static final class a implements d4a.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ lf f6736a;

        public a(lf lfVar) {
            this.f6736a = lfVar;
        }

        @Override // com.oplus.aiunit.vision.d4a.a
        public final void a(Object obj, String str) {
            Map map;
            boolean z;
            Integer num;
            Integer num2;
            String str2;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(str, "key");
            mf mfVar = null;
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                GLog.f14265a.c("AIRepairRequestObserver", k35.a("[resultObserver] value is invalid:", obj), (Throwable) null);
                return;
            }
            lf lfVar = this.f6736a;
            lfVar.getClass();
            if (bi8.f2380a) {
                z = ((Boolean) ci8.J2.getValue()).booleanValue();
            } else {
                z = false;
            }
            if (z) {
                mfVar = new mf(null, fo7.j("debug.gallery.repair.code", 0), fo7.j("debug.gallery.repair.specific_code", 0), "doing debug");
            } else {
                Object obj2 = map.get("key_response_code");
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                Object obj3 = map.get("key_response_specify_code");
                if (obj3 instanceof Integer) {
                    num2 = (Integer) obj3;
                } else {
                    num2 = null;
                }
                Object obj4 = map.get("key_response_msg");
                if (obj4 instanceof String) {
                    str2 = (String) obj4;
                } else {
                    str2 = null;
                }
                Object obj5 = map.get("key_response_mask");
                if (obj5 instanceof Bitmap) {
                    bitmap = (Bitmap) obj5;
                } else {
                    bitmap = null;
                }
                if (num == null || num2 == null) {
                    GLog.f14265a.c("AIRepairRequestObserver", "[assembleResult] error, code:" + num + ", specifyCode:" + num2 + ", bitmap:" + bitmap, (Throwable) null);
                } else {
                    mfVar = new mf(bitmap, num.intValue(), num2.intValue(), str2);
                }
            }
            Function1<? super mf, Unit> function1 = lfVar.c;
            if (function1 != null) {
                function1.invoke(mfVar);
            }
        }
    }
}
