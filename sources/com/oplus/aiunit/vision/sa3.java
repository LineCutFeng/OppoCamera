package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkInterceptor.kt */
/* loaded from: classes8.dex */
public final class sa3 extends Lambda implements Function2<Boolean, c5i, Unit> {
    final /* synthetic */ hca.a<Bundle, Unit> $chain;
    final /* synthetic */ ta3 $this_runCatching;

    /* compiled from: WatermarkInterceptor.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9818a;

        static {
            int[] iArr = new int[ProcessResultCode.values().length];
            try {
                iArr[ProcessResultCode.FAIL_DOWNLOAD_WIFI_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProcessResultCode.FAIL_DOWNLOAD_RESULT_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9818a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(hca.a<Bundle, Unit> aVar, ta3 ta3) {
        super(2);
        this.$chain = aVar;
        this.$this_runCatching = ta3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, c5i c5i) {
        invoke(bool.booleanValue(), c5i);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, c5i c5i) {
        ProcessResultCode processResultCode;
        int i;
        Intrinsics.checkNotNullParameter(c5i, "result");
        if (z) {
            hca.a<Bundle, Unit> aVar = this.$chain;
            aVar.proceed(aVar.getParam());
            return;
        }
        if (!this.$this_runCatching.f10263a && (processResultCode = c5i.f2652a) != ProcessResultCode.FAIL_DOWNLOAD_NO_FINISH) {
            int i2 = a.f9818a[processResultCode.ordinal()];
            if (i2 == 1 || i2 == 2) {
                i = R$string.picture_editor_toast_download_fail_and_check_network;
            } else {
                i = R$string.picture_editor_toast_download_fail;
            }
            this.$this_runCatching.c.invoke(new NotificationAction.ToastAction(Integer.valueOf(i), null, null, 6));
        }
        hca.a<Bundle, Unit> aVar2 = this.$chain;
        aVar2.b(aVar2.getParam());
    }
}
