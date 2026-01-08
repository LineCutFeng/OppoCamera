package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.util.UploadListener;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.mf2;
import com.oplus.aiunit.vision.n2l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ht7 implements UploadListener, mf2.c, haa, n2l.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5218a;

    public /* synthetic */ ht7(Object obj) {
        this.f5218a = obj;
    }

    public final void a(int i, String str, boolean z) {
        Context context = (Context) this.f5218a;
        Intrinsics.checkNotNullParameter(context, "$context");
        c0c.a("CarControlUtils", "sendAddressToCar onResult: tag= " + z + ", code= " + i + ", message= " + str);
        v0m.b(new j50(i, 1, context));
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        jg1 jg1 = (jg1) this.f5218a;
        Intrinsics.checkNotNullParameter(jg1, "this$0");
        new a7l.a((Object) jg1.e, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.o2.invoke$lambda$0((jle) this.f5218a);
    }

    @Override // com.customer.feedback.sdk.util.UploadListener
    public final void onUploaded(boolean z) {
        FeedbackHelper.Companion.b((FeedbackHelper.UploadListener) this.f5218a, z);
    }
}
