package com.oplus.aiunit.vision;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumOrder.kt */
/* loaded from: classes8.dex */
public final class fh0 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<Integer> f4130a = CollectionsKt.listOf((Object[]) new Integer[]{5, 3, 1});

    public static String a(int i, boolean z) {
        String str;
        boolean contains = f4130a.contains(Integer.valueOf(i));
        int b = b(i);
        boolean z2 = false;
        if (b == 0) {
            if (z != contains) {
                z2 = true;
            }
            String y = m65.y(z2);
            Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
            return y;
        } else if (b == 1) {
            if (z != contains) {
                z2 = true;
            }
            String x = m65.x(z2);
            Intrinsics.checkNotNullExpressionValue(x, "getOrderClauseDateModified(...)");
            return x;
        } else if (b != 2) {
            String y2 = m65.y(z);
            Intrinsics.checkNotNullExpressionValue(y2, "getOrderClauseDateTaken(...)");
            return y2;
        } else {
            if (z != contains) {
                z2 = true;
            }
            Pattern pattern = m65.f7057a;
            if (z2) {
                str = "_display_name ASC, _id ASC";
            } else {
                str = "_display_name DESC, _id DESC";
            }
            Intrinsics.checkNotNullExpressionValue(str, "getOrderDisplayName(...)");
            return str;
        }
    }

    public static int b(int i) {
        switch (i) {
            case 1:
            case 2:
                return 0;
            case 3:
            case 4:
                return 1;
            case 5:
            case 6:
                return 2;
            default:
                return -1;
        }
    }
}
