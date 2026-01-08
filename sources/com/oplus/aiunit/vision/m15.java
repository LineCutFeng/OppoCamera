package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.ResultCode;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CustomResourceCache.kt */
/* loaded from: classes9.dex */
public final class m15 implements g5a.a {

    /* compiled from: CustomResourceCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gic $mediaCacheKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gic gic) {
            super(0);
            this.$mediaCacheKey = gic;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[putData] put disk cache, mediaCacheKey=" + this.$mediaCacheKey;
        }
    }

    @Override // com.oplus.aiunit.vision.g5a.a
    public final bv2 a(gic gic, zu2 zu2, ai2 ai2) {
        boolean z;
        ResultCode resultCode;
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        Intrinsics.checkNotNullParameter(zu2, "options");
        Intrinsics.checkNotNullParameter(ai2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        if (e8k.b(zu2.b)) {
            z = bl5.g(gic, ai2);
        } else {
            kg8.o("CustomResourceCache", "[getData] Memory cache not supported currently.", null);
            z = false;
        }
        if (z) {
            resultCode = ResultCode.SUCCESS;
        } else {
            resultCode = ResultCode.KEY_NOT_SUPPORT;
        }
        return new bv2(resultCode, null);
    }

    @Override // com.oplus.aiunit.vision.g5a.a
    public final boolean b(gic gic) {
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        return bl5.c(gic);
    }

    @Override // com.oplus.aiunit.vision.g5a.a
    public final bv2 c(gic gic, byte[] bArr, zu2 zu2) {
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(zu2, "options");
        if (e8k.b(zu2.b)) {
            bl5.i(gic, bArr);
            kg8.i("CustomResourceCache", new a(gic), 2);
        } else {
            kg8.o("CustomResourceCache", "[putData] Memory cache not supported currently.", null);
        }
        return new bv2(ResultCode.SUCCESS, null);
    }

    @Override // com.oplus.aiunit.vision.g5a.a
    public final bv2 d(gic gic, zu2 zu2) {
        Intrinsics.checkNotNullParameter(gic, "mediaCacheKey");
        Intrinsics.checkNotNullParameter(zu2, "options");
        ResultCode resultCode = ResultCode.SUCCESS;
        if (e8k.b(zu2.b)) {
            bl5.a(gic);
        } else {
            kg8.o("CustomResourceCache", "[remove] Memory cache not supported currently.", null);
            resultCode = ResultCode.OPTION_NOT_SUPPORT;
        }
        return new bv2(resultCode, null);
    }
}
