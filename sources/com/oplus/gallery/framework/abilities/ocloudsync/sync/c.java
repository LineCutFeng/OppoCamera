package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.helper.CloudRecoveryRequestSource;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.lq4;
import com.oplus.aiunit.vision.mq4;
import com.oplus.aiunit.vision.wn;
import com.oplus.aiunit.vision.wp7;
import com.oplus.cloudkitlib.metadata.d;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ConfigInfoFlow.kt */
@SourceDebugExtension({"SMAP\nConfigInfoFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigInfoFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/ConfigInfoFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
/* loaded from: classes9.dex */
public final class c extends d<mq4> {
    public final Function1<List<mq4>, Unit> g;
    public final CloudDataType l;
    public final EnvConfig m;
    public final String n;
    public final ArrayList<mq4> o;
    public final int f = 1;
    public final String h = "albumMetadata";
    public final LinkedHashMap i = new LinkedHashMap();
    public final String j = "config";
    public final CloudRecoveryRequestSource k = CloudRecoveryRequestSource.OTHERS;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, wp7 wp7) {
        super(context, new lq4());
        EnvConfig envConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = wp7;
        CloudDataType cloudDataType = CloudDataType.PUBLIC;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "PUBLIC");
        this.l = cloudDataType;
        h.z.getClass();
        if (h.B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        this.m = envConfig;
        this.n = "ConfigInfoFlow";
        this.o = new ArrayList<>();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void a(List<mq4> list, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(list, "successList");
        if (bi8.o()) {
            kg8.e(this.n, "onMetaDataRecoverySuccess onSuccess " + list.size() + FileHighlighter.PARAMS_DIVIDER + z + FileHighlighter.PARAMS_DIVIDER + j + FileHighlighter.PARAMS_DIVIDER + j2, null);
        }
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void e(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.e(this.n, "onMetaDataBatchRecoveryError " + cloudKitError, null);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void f(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        Function1<List<mq4>, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(this.o);
        }
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final wn g(CloudMetaDataRecord cloudMetaDataRecord) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        mq4 mq4 = new mq4(cloudMetaDataRecord);
        this.o.add(mq4);
        return mq4;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void j() {
        kg8.e(this.n, "onMetaDataRecoveryStart", null);
        this.o.clear();
        n();
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final CloudDataType p() {
        return this.l;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final EnvConfig r() {
        return this.m;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final LinkedHashMap s() {
        return this.i;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String t() {
        return this.h;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final CloudRecoveryRequestSource u() {
        return this.k;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String v() {
        return this.n;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String w() {
        return this.j;
    }
}
