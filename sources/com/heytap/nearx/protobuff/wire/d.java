package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.Message.a;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class d<M extends Message<M, B>, B extends Message.a<M, B>> extends ProtoAdapter<M> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<M> f1556a;
    public final Class<B> b;
    public final Map<Integer, a<M, B>> c;

    public d(Class<M> cls, Class<B> cls2, Map<Integer, a<M, B>> map) {
        super(FieldEncoding.LENGTH_DELIMITED, cls);
        this.f1556a = cls;
        this.b = cls2;
        this.c = map;
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final Object decode(p7i p7i) {
        ProtoAdapter<?> protoAdapter;
        try {
            B newInstance = this.b.newInstance();
            long c = p7i.c();
            while (true) {
                int f = p7i.f();
                if (f != -1) {
                    a<M, B> aVar = this.c.get(Integer.valueOf(f));
                    if (aVar != null) {
                        String str = aVar.d;
                        try {
                            if (!str.isEmpty()) {
                                protoAdapter = aVar.a();
                            } else {
                                protoAdapter = aVar.d();
                            }
                            Object decode = protoAdapter.decode(p7i);
                            if (aVar.f1554a.isRepeated()) {
                                ((List) aVar.b(newInstance)).add(decode);
                            } else if (!str.isEmpty()) {
                                ((Map) aVar.b(newInstance)).putAll((Map) decode);
                            } else {
                                aVar.c(newInstance, decode);
                            }
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            newInstance.a(f, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                        }
                    } else {
                        FieldEncoding fieldEncoding = p7i.h;
                        newInstance.a(f, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(p7i));
                    }
                } else {
                    p7i.d(c);
                    return newInstance.b();
                }
            }
        } catch (IllegalAccessException | InstantiationException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final void encode(q7i q7i, Object obj) {
        Message message = (Message) obj;
        for (a<M, B> aVar : this.c.values()) {
            aVar.getClass();
            try {
                Object obj2 = aVar.g.get(message);
                if (obj2 != null) {
                    aVar.a().encodeWithTag(q7i, aVar.c, obj2);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
        q7i.c(message.unknownFields());
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Message message = (Message) obj;
        int i = message.cachedSerializedSize;
        if (i != 0) {
            return i;
        }
        int i2 = 0;
        for (a<M, B> aVar : this.c.values()) {
            aVar.getClass();
            try {
                Object obj2 = aVar.g.get(message);
                if (obj2 != null) {
                    i2 += aVar.a().encodedSizeWithTag(aVar.c, obj2);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
        int size = i2 + message.unknownFields().size();
        message.cachedSerializedSize = size;
        return size;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d) || ((d) obj).f1556a != this.f1556a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1556a.hashCode();
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Message.a<M, B> newBuilder = ((Message) obj).newBuilder();
        for (a<M, B> aVar : this.c.values()) {
            boolean z = aVar.f;
            WireField.Label label = aVar.f1554a;
            if (!z || label != WireField.Label.REQUIRED) {
                boolean isAssignableFrom = Message.class.isAssignableFrom(aVar.d().javaType);
                if (aVar.f || (isAssignableFrom && !label.isRepeated())) {
                    Object b = aVar.b(newBuilder);
                    if (b != null) {
                        aVar.c(newBuilder, aVar.a().redact(b));
                    }
                } else if (isAssignableFrom && label.isRepeated()) {
                    List list = (List) aVar.b(newBuilder);
                    ProtoAdapter<?> d = aVar.d();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        list.set(i, d.redact(list.get(i)));
                    }
                }
            } else {
                throw new UnsupportedOperationException(String.format("Field '%s' in %s is required and cannot be redacted.", aVar.b, this.javaType.getName()));
            }
        }
        newBuilder.f1549a = null;
        return newBuilder.b();
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    public final String toString(Object obj) {
        Message message = (Message) obj;
        StringBuilder sb = new StringBuilder();
        for (a<M, B> aVar : this.c.values()) {
            aVar.getClass();
            try {
                Object obj2 = aVar.g.get(message);
                if (obj2 != null) {
                    sb.append(", ");
                    sb.append(aVar.b);
                    sb.append('=');
                    if (aVar.f) {
                        obj2 = "██";
                    }
                    sb.append(obj2);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
        sb.replace(0, 2, this.f1556a.getSimpleName().concat("{"));
        sb.append('}');
        return sb.toString();
    }
}
