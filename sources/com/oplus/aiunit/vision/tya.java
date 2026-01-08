package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageWidgetUpdateViewData.kt */
/* loaded from: classes11.dex */
public final class tya extends k3o {
    public final Uri b;
    public final Uri c;
    public final fue d;
    public final fue e;
    public final Bundle f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tya(String str, Uri uri, Uri uri2, fue fue, fue fue2, Bundle bundle) {
        super(str);
        Intrinsics.checkNotNullParameter(str, BaseDataPack.KEY_LAYOUT_NAME);
        Intrinsics.checkNotNullParameter(uri, "currentUri");
        Intrinsics.checkNotNullParameter(fue, "itemPath");
        Intrinsics.checkNotNullParameter(fue2, "setPath");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        this.b = uri;
        this.c = uri2;
        this.d = fue;
        this.e = fue2;
        this.f = bundle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageWidgetUpdateViewData(currentUri=");
        sb.append(this.b);
        sb.append(", previousUri=");
        sb.append(this.c);
        sb.append(", itemPath=");
        sb.append(this.d);
        sb.append(", setPath=");
        sb.append(this.e);
        sb.append(", extra=");
        return kjd.a(sb, this.f, ')');
    }
}
