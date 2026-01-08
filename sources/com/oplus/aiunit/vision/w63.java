package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CardCaseUtils.kt */
/* loaded from: classes8.dex */
public final class w63 {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x009d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e2  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a() {
        /*
        // Method dump skipped, instructions count: 242
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w63.a():boolean");
    }

    @JvmStatic
    public static final ArrayList<String> b(Context context, int i, int i2, int i3, int i4) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (i > 0) {
            arrayList.add(context.getResources().getQuantityString(R$plurals.base_certificate_count, i, Integer.valueOf(i)));
        }
        if (i2 > 0) {
            arrayList.add(context.getResources().getQuantityString(R$plurals.base_bank_card_count, i2, Integer.valueOf(i2)));
        }
        if (i3 > 0) {
            arrayList.add(context.getResources().getQuantityString(R$plurals.base_invoice_count, i3, Integer.valueOf(i3)));
        }
        if (i4 > 0) {
            arrayList.add(context.getResources().getQuantityString(R$plurals.base_archives_count, i4, Integer.valueOf(i4)));
        }
        return arrayList;
    }

    @JvmStatic
    public static final HashSet c(String str) {
        HashSet<Integer> hashSet;
        Intrinsics.checkNotNullParameter(str, "key");
        int hashCode = str.hashCode();
        if (hashCode == 82995314) {
            if (str.equals("card_case_card_type_certificates")) {
                j63.f5769a.b();
                hashSet = j63.f;
            }
            j63.f5769a.b();
            hashSet = j63.i;
        } else if (hashCode != 104640701) {
            if (hashCode == 1160554557 && str.equals("card_case_card_type_bank_card")) {
                j63.f5769a.b();
                hashSet = j63.g;
            }
            j63.f5769a.b();
            hashSet = j63.i;
        } else {
            if (str.equals("card_case_card_type_bill")) {
                j63.f5769a.b();
                hashSet = j63.h;
            }
            j63.f5769a.b();
            hashSet = j63.i;
        }
        kg8.e("CardCaseUtils", "getCaseSceneIdSet key = " + str + ", set = " + hashSet, null);
        return hashSet;
    }

    @JvmStatic
    public static final boolean d(String str) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "filePath");
        boolean z3 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String t = a.t(str, true);
        Intrinsics.checkNotNullExpressionValue(t, "getRelativePath(...)");
        Intrinsics.checkNotNullParameter(t, "relativePath");
        if (t.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        if (!(StringsKt__StringsJVMKt.equals(c.G.f(), t, true)) && !x53.c.matcher(t).find() && !(StringsKt__StringsJVMKt.equals(c.H.f(), t, true)) && !x53.d.matcher(t).find()) {
            z3 = false;
        }
        return z3;
    }

    @JvmStatic
    public static final boolean e(int i) {
        if (i != pr4.e() || !ys2.j()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return hh2.e(context);
    }

    @JvmStatic
    public static final void g(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        hh2.b = Boolean.valueOf(z);
        r8j.h(context, "pref_component", "pref_card_case_key", z);
        context.getContentResolver().notifyChange(j45.b, null);
    }
}
