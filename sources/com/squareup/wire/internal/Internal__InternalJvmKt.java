package com.squareup.wire.internal;

import androidx.exifinterface.media.ExifInterface;
import com.squareup.wire.ProtoAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InternalJvm.kt */
/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\u001a,\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\b0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"'\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"identityOrNull", ExifInterface.LONGITUDE_EAST, "Lcom/squareup/wire/WireEnum;", "Ljava/lang/Class;", "getIdentityOrNull", "(Ljava/lang/Class;)Lcom/squareup/wire/WireEnum;", "redactElements", "", ExifInterface.GPS_DIRECTION_TRUE, "list", "Ljava/util/List;", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "map", "Ljava/util/Map;", "wire-runtime"}, k = 5, mv = {1, 4, 0}, xs = "com/squareup/wire/internal/Internal")
/* loaded from: classes4.dex */
public final /* synthetic */ class Internal__InternalJvmKt {
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0034, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <E extends com.squareup.wire.WireEnum> E getIdentityOrNull(java.lang.Class<E> r5) {
        /*
            java.lang.String r0 = "$this$identityOrNull"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object[] r5 = r5.getEnumConstants()
            java.lang.String r0 = "enumConstants"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L_0x0011:
            if (r2 >= r0) goto L_0x0031
            r3 = r5[r2]
            r4 = r3
            com.squareup.wire.WireEnum r4 = (com.squareup.wire.WireEnum) r4
            if (r4 == 0) goto L_0x0029
            int r4 = r4.getValue()
            if (r4 != 0) goto L_0x0022
            r4 = 1
            goto L_0x0023
        L_0x0022:
            r4 = r1
        L_0x0023:
            if (r4 == 0) goto L_0x0026
            goto L_0x0032
        L_0x0026:
            int r2 = r2 + 1
            goto L_0x0011
        L_0x0029:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.squareup.wire.WireEnum"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            r3 = 0
        L_0x0032:
            com.squareup.wire.WireEnum r3 = (com.squareup.wire.WireEnum) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.wire.internal.Internal__InternalJvmKt.getIdentityOrNull(java.lang.Class):com.squareup.wire.WireEnum");
    }

    public static final <T> void redactElements(List<T> list, ProtoAdapter<T> protoAdapter) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(protoAdapter, "adapter");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.set(i, protoAdapter.redact(list.get(i)));
        }
    }

    public static final <T> void redactElements(Map<?, T> map, ProtoAdapter<T> protoAdapter) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(protoAdapter, "adapter");
        for (Map.Entry<?, T> entry : map.entrySet()) {
            entry.setValue(protoAdapter.redact(entry.getValue()));
        }
    }
}
