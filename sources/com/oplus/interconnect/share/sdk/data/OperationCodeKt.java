package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperationCode.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toOperationCode", "Lcom/oplus/interconnect/share/sdk/data/OperationCode;", "", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOperationCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperationCode.kt\ncom/oplus/interconnect/share/sdk/data/OperationCodeKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,31:1\n1282#2,2:32\n*S KotlinDebug\n*F\n+ 1 OperationCode.kt\ncom/oplus/interconnect/share/sdk/data/OperationCodeKt\n*L\n28#1:32,2\n*E\n"})
/* loaded from: classes11.dex */
public final class OperationCodeKt {
    public static final OperationCode toOperationCode(int i) {
        OperationCode operationCode;
        OperationCode[] values = OperationCode.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                operationCode = null;
                break;
            }
            operationCode = values[i2];
            if (operationCode.getValue() == i) {
                break;
            }
            i2++;
        }
        if (operationCode == null) {
            return OperationCode.OPERATION_ERROR;
        }
        return operationCode;
    }
}
