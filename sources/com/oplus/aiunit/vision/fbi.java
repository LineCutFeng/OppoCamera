package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryRequest.kt */
/* loaded from: classes9.dex */
public final class fbi {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f4068a;
    public final String[] b;
    public final String c;
    public final String[] d;
    public final String e;
    public final Bundle f;

    /* compiled from: QueryRequest.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Uri f4069a;
        public String[] b;
        public String c;
        public String[] d;
        public String e;
        public Bundle f;

        public a() {
            Uri parse = Uri.parse("");
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            this.f4069a = parse;
        }
    }

    public fbi(a aVar) {
        Uri uri = aVar.f4069a;
        String[] strArr = aVar.b;
        String str = aVar.c;
        String[] strArr2 = aVar.d;
        String str2 = aVar.e;
        Bundle bundle = aVar.f;
        this.f4068a = uri;
        this.b = strArr;
        this.c = str;
        this.d = strArr2;
        this.e = str2;
        this.f = bundle;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("QueryRequest(uri=");
        sb.append(this.f4068a);
        sb.append(", projection=");
        String str2 = null;
        String[] strArr = this.b;
        if (strArr != null) {
            str = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", selection=");
        sb.append(this.c);
        sb.append(", selectionArgs=");
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            str2 = Arrays.toString(strArr2);
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        sb.append(str2);
        sb.append(", sortOrder=");
        sb.append(this.e);
        sb.append(", queryArgs=");
        return kjd.a(sb, this.f, ')');
    }
}
