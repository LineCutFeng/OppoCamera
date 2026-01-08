package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zjh implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bkh f13026a;

    public /* synthetic */ zjh(bkh bkh) {
        this.f13026a = bkh;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        float[] fArr;
        float f;
        bkh bkh = this.f13026a;
        Intrinsics.checkNotNullParameter(bkh, "this$0");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        boolean z = false;
        Object obj = objArr[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj).intValue();
        bkh.m = bkh.q(intValue);
        PortraitBlurDepthData portraitBlurDepthData = bkh.l;
        if (portraitBlurDepthData != null) {
            fArr = portraitBlurDepthData.getBlurValue();
        } else {
            fArr = null;
        }
        if (fArr != null) {
            if (fArr.length > intValue && intValue >= 0) {
                z = true;
            }
            if (!z) {
                fArr = null;
            }
            if (fArr != null) {
                f = fArr[intValue];
                bkh.n = f;
                kg8.c("PortraitBlurVM", 3, new ekh(bkh));
                qjh qjh = new qjh(true, bkh.m, bkh.n, 2);
                bkh.q = qjh;
                bkh.p(qjh, null);
                return Unit.INSTANCE;
            }
        }
        f = 0.0f;
        bkh.n = f;
        kg8.c("PortraitBlurVM", 3, new ekh(bkh));
        qjh qjh = new qjh(true, bkh.m, bkh.n, 2);
        bkh.q = qjh;
        bkh.p(qjh, null);
        return Unit.INSTANCE;
    }
}
