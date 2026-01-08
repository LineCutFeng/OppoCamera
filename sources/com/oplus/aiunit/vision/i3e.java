package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.util.Rational;
import android.util.Size;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSlowMotionInterceptors.kt */
/* loaded from: classes10.dex */
public final class i3e extends tp4 {
    public static final LinkedHashMap c = new LinkedHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final vpa f5335a;
    public final Function1<NotificationAction, Unit> b;

    /* compiled from: OliveSlowMotionInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Olive视频帧率超过30fps";
        }
    }

    /* compiled from: OliveSlowMotionInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Olive视频分辨率超过2k";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public i3e(vpa vpa, Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(vpa, "vBus");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.f5335a = vpa;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        String str;
        boolean z;
        mpa mpa;
        int i;
        Size size;
        Intrinsics.checkNotNullParameter(bundle, "param");
        vpa vpa = this.f5335a;
        b65 b65 = (b65) han.b(vpa, "InputArgumentsVM/DataSource");
        if ((b65 != null && Intrinsics.areEqual(c.get(b65.f2226a), Boolean.TRUE)) || bundle.getBoolean("model_download_success")) {
            return true;
        }
        w3e w3e = (w3e) han.b(vpa, "OliveVM/UiState");
        if (w3e != null) {
            str = w3e.w;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (mpa = (mpa) han.b(vpa, "VideoEditVM/OliveVideoEngine")) == null) {
            return true;
        }
        e1b k = mpa.k();
        if (k != null) {
            i = k.a().compareTo(new Rational(30, 1));
        } else {
            i = 0;
        }
        if (i > 0) {
            kg8.c("OliveSlowMotionDurationInterceptor", 3, a.INSTANCE);
            return false;
        }
        e1b k2 = mpa.k();
        if (k2 == null || (size = k2.c()) == null) {
            size = new Size(0, 0);
        }
        if (xsk.c(size) < 2000) {
            return true;
        }
        kg8.c("OliveSlowMotionDurationInterceptor", 3, b.INSTANCE);
        return false;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        b65 b65 = (b65) han.b(this.f5335a, "InputArgumentsVM/DataSource");
        if (b65 != null) {
            c.put(b65.f2226a, Boolean.TRUE);
        }
        this.b.invoke(new o0e());
        aVar.proceed(aVar.getParam());
    }
}
