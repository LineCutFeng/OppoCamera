package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* compiled from: TrackParseUtil.kt */
/* loaded from: classes11.dex */
public final class gnm extends Lambda implements Function1<AppConfig, Unit> {
    final /* synthetic */ long $appId;
    final /* synthetic */ long $headSwitch;
    final /* synthetic */ JSONObject $jsonObject;

    /* compiled from: TrackParseUtil.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<Long, Integer, Unit> {
        final /* synthetic */ Ref.LongRef $postTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.LongRef longRef) {
            super(2);
            this.$postTime = longRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
            invoke(l.longValue(), num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j, int i) {
            this.$postTime.element = j;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gnm(JSONObject jSONObject, long j, long j2) {
        super(1);
        this.$jsonObject = jSONObject;
        this.$headSwitch = j;
        this.$appId = j2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AppConfig appConfig) {
        invoke(appConfig);
        return Unit.INSTANCE;
    }

    public final void invoke(AppConfig appConfig) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0;
        bnd.e.b(new a(longRef));
        JSONObject jSONObject = this.$jsonObject;
        Context b = h79.b();
        HashMap<String, Object> hashMap = hnm.f5150a;
        if (hnm.d(0, this.$headSwitch)) {
            jSONObject.put("$client_id", (Object) null);
        }
        if (hnm.d(1, this.$headSwitch)) {
            jSONObject.put("$client_type", (Object) null);
        }
        if (hnm.d(2, this.$headSwitch)) {
            jSONObject.put("$custom_client_id", (Object) null);
        } else {
            glm.b bVar = glm.v;
            long j = this.$appId;
            bVar.getClass();
            jSONObject.put("$custom_client_id", glm.b.a(j).c());
        }
        if (hnm.d(3, this.$headSwitch)) {
            jSONObject.put("$duid", (Object) null);
        }
        if (hnm.d(4, this.$headSwitch)) {
            jSONObject.put("$brand", (Object) null);
        }
        if (hnm.d(5, this.$headSwitch)) {
            jSONObject.put("$model", (Object) null);
        }
        if (hnm.d(6, this.$headSwitch)) {
            jSONObject.put("$platform", (Object) null);
        }
        if (hnm.d(7, this.$headSwitch)) {
            jSONObject.put("$os_version", (Object) null);
        }
        if (hnm.d(8, this.$headSwitch)) {
            jSONObject.put("$rom_version", (Object) null);
        }
        if (hnm.d(9, this.$headSwitch)) {
            jSONObject.put("$android_version", (Object) null);
        }
        if (hnm.d(10, this.$headSwitch)) {
            jSONObject.put("$sdk_version", (Object) null);
        }
        if (hnm.d(11, this.$headSwitch)) {
            jSONObject.put("$app_id", (Object) null);
        } else {
            jSONObject.put("$app_id", String.valueOf(this.$appId));
        }
        if (hnm.d(12, this.$headSwitch)) {
            jSONObject.put("$post_time", (Object) null);
        } else {
            jSONObject.put("$post_time", longRef.element);
        }
        if (hnm.d(13, this.$headSwitch)) {
            jSONObject.put("$app_package", (Object) null);
        }
        if (hnm.d(14, this.$headSwitch)) {
            jSONObject.put("$app_version", (Object) null);
        }
        if (hnm.d(15, this.$headSwitch)) {
            jSONObject.put("$region_code", (Object) null);
        }
        if (hnm.d(16, this.$headSwitch)) {
            jSONObject.put("$ouid", (Object) null);
        }
        if (hnm.d(17, this.$headSwitch)) {
            jSONObject.put("$sdk_package_name", (Object) null);
        }
        if (hnm.d(18, this.$headSwitch)) {
            jSONObject.put("$channel", (Object) null);
        } else {
            jSONObject.put("$channel", appConfig != null ? appConfig.getChannel() : null);
        }
        if (hnm.d(19, this.$headSwitch)) {
            jSONObject.put("$carrier", (Object) null);
        }
        if (hnm.d(20, this.$headSwitch)) {
            jSONObject.put("$access", (Object) null);
        } else {
            jSONObject.put("$access", NetworkUtil.a(b));
        }
        if (hnm.d(21, this.$headSwitch)) {
            jSONObject.put("$region", (Object) null);
        }
        if (hnm.d(22, this.$headSwitch)) {
            jSONObject.put("$region_mark", (Object) null);
        }
        if (hnm.d(23, this.$headSwitch)) {
            jSONObject.put("$multi_user_id", (Object) null);
        }
        if (hnm.d(24, this.$headSwitch)) {
            jSONObject.put("$app_uuid", (Object) null);
        }
        if (hnm.d(25, this.$headSwitch)) {
            jSONObject.put("$app_name", (Object) null);
        } else {
            a6f.o.getClass();
            jSONObject.put("$app_name", a6f.k);
        }
        if (hnm.d(26, this.$headSwitch)) {
            jSONObject.put("$user_id", (Object) null);
        } else {
            glm.b bVar2 = glm.v;
            long j2 = this.$appId;
            bVar2.getClass();
            jSONObject.put("$user_id", glm.b.a(j2).j());
        }
        if (hnm.d(27, this.$headSwitch)) {
            jSONObject.put("$cloud_config_product_version", (Object) null);
        } else {
            d21 d21 = au4.b.a(this.$appId).j.c;
            jSONObject.put("$cloud_config_product_version", d21 != null ? d21.e() : null);
        }
        if (hnm.d(28, this.$headSwitch)) {
            jSONObject.put("$app_version_code", (Object) null);
        }
    }
}
