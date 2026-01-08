package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.supertext.docconvert.DocType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: DocItemDialog.kt */
/* loaded from: classes10.dex */
public final class lq5 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mq5 f6873a;

    public lq5(mq5 mq5) {
        this.f6873a = mq5;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        Function1<? super DocType, Unit> function1;
        if (i == 200) {
            mq5 mq5 = this.f6873a;
            DocType docType = mq5.b.f11335a;
            if (docType != null && (function1 = mq5.f7282a) != null) {
                function1.invoke(docType);
            }
        }
    }
}
