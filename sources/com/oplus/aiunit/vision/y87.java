package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: EnglishLabelLocalParser.kt */
/* loaded from: classes8.dex */
public final class y87 extends mjb {
    public Context c;

    @Override // com.oplus.aiunit.vision.en
    public final String b(Context context, String[] strArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "dictNames");
        String b = super.b(context, strArr);
        if (b == null || !(StringsKt__StringsKt.contains$default(b, "en_us.dic", false, 2, (Object) null))) {
            for (String str : strArr) {
                if (StringsKt__StringsJVMKt.endsWith$default(str, "en_us.dic", false, 2, null)) {
                    if3.b("getDefaultLabelListDicFileName english find dict :", str, "LDic_EnglishLabelLocalParser", null);
                    return str;
                }
            }
            return null;
        }
        kg8.e("LDic_EnglishLabelLocalParser", "getDefaultLabelListDicFileName default is english, return null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.mjb, com.oplus.aiunit.vision.en
    public final String f(Context context, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "defaultName");
        try {
            int identifier = context.getResources().getIdentifier("common_image_label_" + i, "string", context.getPackageName());
            if (identifier > 0) {
                return z(identifier, context);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return str;
    }

    @Override // com.oplus.aiunit.vision.mjb, com.oplus.aiunit.vision.en
    public final String g() {
        return "LDic_EnglishLabelLocalParser";
    }

    @Override // com.oplus.aiunit.vision.mjb
    public final String q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = Locale.US;
        Intrinsics.checkNotNull(locale);
        return en.e(locale);
    }

    @Override // com.oplus.aiunit.vision.mjb
    public final bw8<akb> s(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zhb.l.getClass();
        t87.d = 1;
        return super.s(context);
    }

    public final String z(int i, Context context) {
        String str;
        Resources resources;
        if (this.c == null) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.US);
            this.c = context.createConfigurationContext(configuration);
        }
        Context context2 = this.c;
        if (context2 == null || (resources = context2.getResources()) == null) {
            str = null;
        } else {
            str = resources.getString(i);
        }
        if (str != null) {
            return str;
        }
        kg8.u("EnglishLabelLocalParser", null, new x87(i, this), 2);
        return "";
    }
}
