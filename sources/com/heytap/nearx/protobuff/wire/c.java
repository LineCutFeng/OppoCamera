package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.oplus.aiunit.vision.i5o;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public final class c<E extends i5o> extends ProtoAdapter<E> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<E> f1555a;
    public Method b;

    public c(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
        this.f1555a = cls;
    }

    public final Method a() {
        Method method = this.b;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.f1555a.getMethod("fromValue", Integer.TYPE);
            this.b = method2;
            return method2;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final Object decode(p7i p7i) {
        int i = p7i.i();
        try {
            i5o i5o = (i5o) a().invoke(null, Integer.valueOf(i));
            if (i5o != null) {
                return i5o;
            }
            throw new ProtoAdapter.EnumConstantNotFoundException(i, this.f1555a);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final void encode(q7i q7i, Object obj) {
        q7i.d(((i5o) obj).getValue());
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        return q7i.a(((i5o) obj).getValue());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c) || ((c) obj).f1555a != this.f1555a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1555a.hashCode();
    }
}
