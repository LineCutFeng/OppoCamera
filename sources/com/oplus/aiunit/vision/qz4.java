package com.oplus.aiunit.vision;

import android.content.Context;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.oplus.aiunit.vision.c05;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CryptoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class qz4 extends fl implements t7a {
    public final Context b;
    public final qz4 c = this;
    public h7a d;
    public boolean e;

    /* compiled from: CryptoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initJmgCrypto] start";
        }
    }

    /* compiled from: CryptoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initJmgCrypto] end";
        }
    }

    public qz4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.d = (h7a) ((AppAbilityBrokerImpl) z1a).c(h7a.class);
    }

    @Override // com.oplus.aiunit.vision.t7a
    public final void V() {
        boolean z;
        String str;
        String str2;
        Boolean l6;
        kg8.c("CryptoAbilityImpl", 3, a.INSTANCE);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        h7a h7a = this.d;
        if (h7a == null || (l6 = h7a.l6("feature_is_support_rm_image_quality_enhance", false)) == null) {
            z = false;
        } else {
            z = l6.booleanValue();
        }
        String str3 = "";
        if (z) {
            h7a h7a2 = this.d;
            if (h7a2 == null || (str2 = h7a2.R6("feature_aihd_url", str3)) == null) {
                str2 = str3;
            }
            hashMap.put("biz_aihd", str2);
            dfj dfj = new dfj();
            dfj.f3249a = "aihd_scene";
            dfj.c = NegotiationAlgorithmEnum.EC;
            dfj.b = EncryptAlgorithmEnum.AES_GCM_NOPADDING_256;
            dfj.f = true;
            dfj.e = true;
            dfj.d = 86400;
            arrayList.add(dfj);
        }
        ppj a2 = e01.b().a();
        if (a2 != null) {
            str = a2.b();
        } else {
            str = null;
        }
        if (str != null) {
            str3 = str;
        }
        hashMap.put("video-clip", str3);
        dfj dfj2 = new dfj();
        dfj2.f3249a = "gcm";
        dfj2.c = NegotiationAlgorithmEnum.RSA;
        dfj2.b = EncryptAlgorithmEnum.AES_GCM_NOPADDING_256;
        dfj2.e = false;
        dfj2.f = false;
        dfj2.d = 86400;
        arrayList.add(dfj2);
        if (this.e) {
            kg8.s("CryptoAbilityImpl", 3, null, oz4.INSTANCE, 4);
        }
        Context context = this.b;
        s8l.c(context);
        r8l b2 = s8l.b(16);
        c05.a aVar = new c05.a(context);
        aVar.b = b2.f9330a;
        aVar.c = hashMap;
        aVar.d = arrayList;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new pz4(new c05(aVar), null), 2, null);
        this.e = true;
        kg8.c("CryptoAbilityImpl", 3, b.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        h7a h7a = this.d;
        if (h7a != null) {
            h7a.close();
        }
        this.d = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
