package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.jle;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor;
import java.util.Arrays;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ij8 implements s7a, haa, CloudLoggingInterceptor.a, Rule.RPattern {
    public static int a(float[] fArr, int i, int i2) {
        return (Arrays.hashCode(fArr) + i) * i2;
    }

    public static void b(StringBuilder sb, int i, String str, int i2) {
        sb.append(i);
        kg8.b(str, i2, sb.toString());
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.d2.invoke$lambda$0();
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 11;
        aVar.m = new qjb(0);
        return (ContentValues[]) aVar.b().a();
    }

    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
    public boolean isMatch(CharSequence charSequence) {
        return Rule.lambda$static$0(charSequence);
    }

    @Override // com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor.a
    public void log(String str) {
        jn3.c("Net", str);
    }
}
