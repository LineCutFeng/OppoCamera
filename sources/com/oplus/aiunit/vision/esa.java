package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ImageDataPack.kt */
/* loaded from: classes11.dex */
public final class esa extends BaseDataPack {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f3829a;
    public final Uri b;
    public final fue c;
    public final fue d;
    public final Bundle e;

    public esa(Uri uri, Uri uri2, fue fue, fue fue2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uri, "currentUri");
        Intrinsics.checkNotNullParameter(fue, "itemPath");
        Intrinsics.checkNotNullParameter(fue2, "setPath");
        Intrinsics.checkNotNullParameter(bundle, "extra");
        this.f3829a = uri;
        this.b = uri2;
        this.c = fue;
        this.d = fue2;
        this.e = bundle;
    }

    public static void a(xy0 xy0) {
        JSONObject jSONObject = xy0.f12317a;
        jSONObject.put("startDelay", 300L);
        jSONObject.put("duration", 900L);
        jSONObject.put("interpolator", new JSONArray(new float[]{0.3f, 0.0f, 0.1f, 1.0f}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esa)) {
            return false;
        }
        esa esa = (esa) obj;
        if (Intrinsics.areEqual(this.f3829a, esa.f3829a) && Intrinsics.areEqual(this.b, esa.b) && Intrinsics.areEqual(this.c, esa.c) && Intrinsics.areEqual(this.d, esa.d) && Intrinsics.areEqual(this.e, esa.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f3829a.hashCode() * 31;
        Uri uri = this.b;
        if (uri == null) {
            i = 0;
        } else {
            i = uri.hashCode();
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + i) * 31)) * 31)) * 31);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00be, code lost:
        if (r4 == false) goto L_0x00c0;
     */
    @Override // com.oplus.cardwidget.domain.pack.BaseDataPack
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onPack(com.oplus.aiunit.vision.q25 r24) {
        /*
        // Method dump skipped, instructions count: 616
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.esa.onPack(com.oplus.aiunit.vision.q25):boolean");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDataPack(currentUri=");
        sb.append(this.f3829a);
        sb.append(", previousUri=");
        sb.append(this.b);
        sb.append(", itemPath=");
        sb.append(this.c);
        sb.append(", setPath=");
        sb.append(this.d);
        sb.append(", extra=");
        return kjd.a(sb, this.e, ')');
    }
}
