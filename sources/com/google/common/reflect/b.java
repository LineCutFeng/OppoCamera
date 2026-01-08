package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.reflect.Types;
import java.lang.reflect.Type;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Types.JavaVersion f1465a;

    public /* synthetic */ b(Types.JavaVersion javaVersion) {
        this.f1465a = javaVersion;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        return this.f1465a.typeName((Type) obj);
    }
}
