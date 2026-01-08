package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.IRecycleBinDM;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeleteRecycledHelper.kt */
@SourceDebugExtension({"SMAP\nDeleteRecycledHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteRecycledHelper.kt\ncom/oplus/gallery/business_lib/recycleBin/DeleteRecycledHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,194:1\n37#2,2:195\n*S KotlinDebug\n*F\n+ 1 DeleteRecycledHelper.kt\ncom/oplus/gallery/business_lib/recycleBin/DeleteRecycledHelper\n*L\n191#1:195,2\n*E\n"})
/* loaded from: classes8.dex */
public final class jd5 {

    /* compiled from: DeleteRecycledHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f5845a;
        public final String[] b;

        public a(String str, String[] strArr) {
            this.f5845a = str;
            this.b = strArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f5845a, aVar.f5845a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            String str = this.f5845a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i3 = i * 31;
            String[] strArr = this.b;
            if (strArr != null) {
                i2 = Arrays.hashCode(strArr);
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OperationInfo(whereClause=");
            sb.append(this.f5845a);
            sb.append(", args=");
            return q15.a(sb, Arrays.toString(this.b), ')');
        }
    }

    public static void a(List list, List list2, boolean z) {
        a aVar;
        boolean z2;
        String str;
        if (!list.isEmpty() || !list2.isEmpty()) {
            StringBuilder c = ut1.c(list.size(), "_id");
            Intrinsics.checkNotNullExpressionValue(c, "getWhereForInKeyword(...)");
            StringBuilder c2 = ut1.c(list2.size(), "cshot_id");
            Intrinsics.checkNotNullExpressionValue(c2, "getWhereForInKeyword(...)");
            boolean z3 = true;
            if (c.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (c2.length() <= 0) {
                    z3 = false;
                }
                if (z3) {
                    c.append(" OR (");
                    c.append((CharSequence) c2);
                    c.append(")");
                    str = c.toString();
                    Intrinsics.checkNotNull(str);
                    list.addAll(list2);
                    aVar = new a(str, (String[]) list.toArray(new String[0]));
                }
            }
            c.append((CharSequence) c2);
            str = c.toString();
            Intrinsics.checkNotNull(str);
            list.addAll(list2);
            aVar = new a(str, (String[]) list.toArray(new String[0]));
        } else {
            aVar = new a(null, null);
        }
        String str2 = aVar.f5845a;
        if (str2 != null) {
            ((IRecycleBinDM) u6j.b.b(IRecycleBinDM.class, ga5.f4494a)).c(str2, z, aVar.b);
        }
    }
}
