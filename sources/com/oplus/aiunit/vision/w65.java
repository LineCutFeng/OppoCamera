package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import com.oplus.anim.parser.moshi.JsonReader;
import com.platform.account.net.netrequest.bean.DynamicHostRequest;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import com.platform.account.net.netrequest.service.CloudInnerService;
import com.platform.account.net.netrequest.uc.CoreResponse;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: DbAccessCheck.java */
/* loaded from: classes9.dex */
public final class w65 implements nan {

    /* renamed from: a  reason: collision with root package name */
    public static final w65 f11575a = new w65();

    public static final int a(IntRange intRange, Function1 function1) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(function1, "comparison");
        if (j(intRange)) {
            return -1;
        }
        int first = intRange.getFirst();
        int last = intRange.getLast();
        while (first <= last) {
            int i = (first + last) >>> 1;
            int intValue = ((Number) function1.invoke(Integer.valueOf(i))).intValue();
            if (intValue < 0) {
                first = i + 1;
            } else if (intValue <= 0) {
                return i;
            } else {
                last = i - 1;
            }
        }
        return MathUtils.clamp(first, intRange.getFirst(), intRange.getLast());
    }

    public static final byte[] c(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$byteMerger");
        Intrinsics.checkParameterIsNotNull(bArr2, "byte");
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static final Integer d(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        if (j(intRange)) {
            return null;
        }
        return Integer.valueOf((intRange.getLast() + intRange.getFirst()) / 2);
    }

    @NonNull
    public static void e(@Nullable Object obj, @NonNull String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final boolean f(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "range");
        if (j(intRange2) || (intRange.getFirst() <= intRange2.getFirst() && intRange.getLast() >= intRange2.getLast())) {
            return true;
        }
        return false;
    }

    public static DynamicHostResponse g(String str) {
        nyi<CoreResponse<DynamicHostResponse>> nyi;
        try {
            nyi = ((CloudInnerService) akd.c(str)).getDynamicHostConfig(new DynamicHostRequest()).execute();
        } catch (IOException e) {
            e.printStackTrace();
            nyi = null;
        }
        if (nyi == null) {
            jn3.e("CloudRepository", "getDynamicHostConfig, response is null");
            return null;
        }
        jn3.e("CloudRepository", "getDynamicHostConfig, response = " + nyi);
        if (!nyi.b()) {
            return null;
        }
        CoreResponse<DynamicHostResponse> coreResponse = nyi.b;
        if (coreResponse == null) {
            jn3.e("CloudRepository", "getDynamicHostConfig, responseBody is null");
            return null;
        }
        jn3.e("CloudRepository", "getDynamicHostConfig, responseBody = " + nyi.f7838a);
        return coreResponse.getData();
    }

    public static final IntRange h(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "range");
        return new IntRange(Math.max(intRange.getFirst(), intRange2.getFirst()), Math.min(intRange.getLast(), intRange2.getLast()));
    }

    public static final boolean i(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(intRange2, "range");
        if (intRange.getFirst() == intRange2.getFirst() && intRange.getLast() == intRange2.getLast()) {
            return false;
        }
        return true;
    }

    public static final boolean j(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        if (intRange.isEmpty() || intRange.getFirst() < 0 || intRange.getLast() < 0) {
            return true;
        }
        return false;
    }

    public static final int k(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        if (intRange.isEmpty()) {
            return 0;
        }
        return (intRange.getLast() - intRange.getFirst()) + 1;
    }

    @Override // com.oplus.aiunit.vision.nan
    public Object b(JsonReader jsonReader, float f) {
        return ceb.b(jsonReader, f);
    }
}
