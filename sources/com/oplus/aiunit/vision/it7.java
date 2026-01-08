package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.feedbacka;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOBaseStream;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IORunnable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class it7 implements feedbacka.feedbackb, haa, n2l.a, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5626a;

    public /* synthetic */ it7(Object obj) {
        this.f5626a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((IOBaseStream) this.f5626a).onClose((IORunnable) obj);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        jg1 jg1 = (jg1) this.f5626a;
        Intrinsics.checkNotNullParameter(jg1, "this$0");
        jg1.d();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.p2.invoke$lambda$0((jle) this.f5626a);
    }

    @Override // com.customer.feedback.sdk.feedbacka.feedbackb
    public final void onResult(boolean z, String str, Object obj) {
        FeedbackHelper.Companion.getUnreadCount$lambda$4$lambda$3((FeedbackHelper.DataCallBack) this.f5626a, z, str, (Integer) obj);
    }
}
