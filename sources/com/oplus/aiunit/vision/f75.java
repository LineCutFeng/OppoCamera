package com.oplus.aiunit.vision;

import com.heytap.baselib.database.ITapDatabase$InsertType;

/* loaded from: classes6.dex */
public final /* synthetic */ class f75 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f4018a;

    static {
        int[] iArr = new int[ITapDatabase$InsertType.values().length];
        f4018a = iArr;
        iArr[ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT.ordinal()] = 1;
        iArr[ITapDatabase$InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT.ordinal()] = 2;
    }
}
