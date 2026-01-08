package com.oplus.aiunit.vision;

import android.content.ContentProviderResult;
import android.net.Uri;

/* compiled from: BatchResult.java */
/* loaded from: classes9.dex */
public final class oz1 {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f8278a;
    public final Integer b;

    public oz1(Uri uri, Integer num) {
        this.f8278a = uri;
        this.b = num;
    }

    public static oz1[] a(ContentProviderResult[] contentProviderResultArr) {
        oz1[] oz1Arr = new oz1[contentProviderResultArr.length];
        for (int i = 0; i < contentProviderResultArr.length; i++) {
            ContentProviderResult contentProviderResult = contentProviderResultArr[i];
            oz1Arr[i] = new oz1(contentProviderResult.uri, contentProviderResult.count);
        }
        return oz1Arr;
    }

    public static String b(oz1[] oz1Arr) {
        if (oz1Arr == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        for (oz1 oz1 : oz1Arr) {
            if (oz1 != null) {
                if (oz1.f8278a != null) {
                    i++;
                }
                Integer num = oz1.b;
                if (num != null) {
                    i2 = num.intValue() + i2;
                }
            }
        }
        return nx9.a("Result[uriCount=", i, ", modifiedCount=", i2, "]");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchResult{mUri=");
        sb.append(this.f8278a);
        sb.append(", mCount=");
        return wr3.b(sb, this.b, '}');
    }
}
