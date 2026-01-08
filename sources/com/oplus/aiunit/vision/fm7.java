package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: AssetMetadataAccessor.kt */
/* loaded from: classes9.dex */
public final class fm7 {

    /* renamed from: a  reason: collision with root package name */
    public static final fm7 f4205a = new fm7();

    /* compiled from: AssetMetadataAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Object $data;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj) {
            super(0);
            this.$data = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "parseByteArray, failed. data.class:" + Reflection.getOrCreateKotlinClass(this.$data.getClass());
        }
    }

    public static byte[] a(Object obj) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(obj, "data");
        if (obj instanceof byte[]) {
            bArr = (byte[]) obj;
        } else {
            bArr = null;
        }
        if (bArr != null) {
            return bArr;
        }
        f96.b(kg8.f6299a, "Pipe#AssetMetadataAccessor", new a(obj));
        return null;
    }
}
