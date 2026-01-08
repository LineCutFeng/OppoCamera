package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.i5o;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* loaded from: classes6.dex */
public abstract class ProtoAdapter<E> {
    public static final ProtoAdapter<Boolean> BOOL;
    public static final ProtoAdapter<ByteString> BYTES;
    public static final ProtoAdapter<Double> DOUBLE;
    public static final ProtoAdapter<Integer> FIXED32;
    public static final ProtoAdapter<Long> FIXED64;
    private static final int FIXED_32_SIZE = 4;
    private static final int FIXED_64_SIZE = 8;
    private static final int FIXED_BOOL_SIZE = 1;
    public static final ProtoAdapter<Float> FLOAT;
    public static final ProtoAdapter<Integer> INT32;
    public static final ProtoAdapter<Long> INT64;
    public static final ProtoAdapter<Integer> SFIXED32;
    public static final ProtoAdapter<Long> SFIXED64;
    public static final ProtoAdapter<Integer> SINT32;
    public static final ProtoAdapter<Long> SINT64;
    public static final ProtoAdapter<String> STRING;
    public static final ProtoAdapter<Integer> UINT32;
    public static final ProtoAdapter<Long> UINT64;
    private final FieldEncoding fieldEncoding;
    final Class<?> javaType;
    ProtoAdapter<List<E>> packedAdapter;
    ProtoAdapter<List<E>> repeatedAdapter;

    /* loaded from: classes6.dex */
    public static final class EnumConstantNotFoundException extends IllegalArgumentException {
        public final int value;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public EnumConstantNotFoundException(int r3, java.lang.Class<?> r4) {
            /*
                r2 = this;
                java.lang.String r0 = "Unknown enum tag "
                java.lang.String r1 = " for "
                java.lang.StringBuilder r0 = com.oplus.aiunit.vision.be8.a(r0, r3, r1)
                java.lang.String r4 = r4.getCanonicalName()
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                r2.<init>(r4)
                r2.value = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.protobuff.wire.ProtoAdapter.EnumConstantNotFoundException.<init>(int, java.lang.Class):void");
        }
    }

    /* loaded from: classes6.dex */
    public static class a extends ProtoAdapter<Float> {
        public a(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Float.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Float decode(p7i p7i) {
            return Float.valueOf(Float.intBitsToFloat(p7i.g()));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Float f) {
            q7i.f8841a.writeIntLe(Float.floatToIntBits(f.floatValue()));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ int encodedSize(Float f) {
            return 4;
        }
    }

    /* loaded from: classes6.dex */
    public static class b extends ProtoAdapter<Double> {
        public b(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Double.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Double decode(p7i p7i) {
            return Double.valueOf(Double.longBitsToDouble(p7i.h()));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Double d) {
            q7i.f8841a.writeLongLe(Double.doubleToLongBits(d.doubleValue()));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ int encodedSize(Double d) {
            return 8;
        }
    }

    /* loaded from: classes6.dex */
    public static class c extends ProtoAdapter<String> {
        public c(FieldEncoding fieldEncoding) {
            super(fieldEncoding, String.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final String decode(p7i p7i) {
            return p7i.f8372a.readUtf8(p7i.b());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, String str) {
            q7i.f8841a.writeUtf8(str);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(String str) {
            int i;
            String str2 = str;
            int length = str2.length();
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                char charAt = str2.charAt(i2);
                if (charAt >= 128) {
                    if (charAt < 2048) {
                        i3 += 2;
                    } else if (charAt < 55296 || charAt > 57343) {
                        i3 += 3;
                    } else if (charAt <= 56319 && (i = i2 + 1) < length && str2.charAt(i) >= 56320 && str2.charAt(i) <= 57343) {
                        i3 += 4;
                        i2 = i;
                    }
                    i2++;
                }
                i3++;
                i2++;
            }
            return i3;
        }
    }

    /* loaded from: classes6.dex */
    public static class d extends ProtoAdapter<ByteString> {
        public d(FieldEncoding fieldEncoding) {
            super(fieldEncoding, ByteString.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final ByteString decode(p7i p7i) {
            return p7i.f8372a.readByteString(p7i.b());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, ByteString byteString) {
            q7i.c(byteString);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(ByteString byteString) {
            return byteString.size();
        }
    }

    /* loaded from: classes6.dex */
    public class e extends ProtoAdapter<List<E>> {
        public e(FieldEncoding fieldEncoding) {
            super(fieldEncoding, List.class);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object decode(p7i p7i) {
            return Collections.singletonList(ProtoAdapter.this.decode(p7i));
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Object obj) {
            List list = (List) obj;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ProtoAdapter.this.encode(q7i, (q7i) list.get(i));
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encodeWithTag(q7i q7i, int i, Object obj) {
            List list = (List) obj;
            if (!list.isEmpty()) {
                ProtoAdapter.super.encodeWithTag(q7i, i, list);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Object obj) {
            List list = (List) obj;
            int size = list.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += ProtoAdapter.this.encodedSize(list.get(i2));
            }
            return i;
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSizeWithTag(int i, Object obj) {
            List list = (List) obj;
            if (list.isEmpty()) {
                return 0;
            }
            return ProtoAdapter.super.encodedSizeWithTag(i, list);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object redact(Object obj) {
            List list = (List) obj;
            return Collections.emptyList();
        }
    }

    /* loaded from: classes6.dex */
    public class f extends ProtoAdapter<List<E>> {
        public f(FieldEncoding fieldEncoding) {
            super(fieldEncoding, List.class);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object decode(p7i p7i) {
            return Collections.singletonList(ProtoAdapter.this.decode(p7i));
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Object obj) {
            List list = (List) obj;
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encodeWithTag(q7i q7i, int i, Object obj) {
            List list = (List) obj;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ProtoAdapter.this.encodeWithTag(q7i, i, list.get(i2));
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Object obj) {
            List list = (List) obj;
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSizeWithTag(int i, Object obj) {
            List list = (List) obj;
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ProtoAdapter.this.encodedSizeWithTag(i, list.get(i3));
            }
            return i2;
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object redact(Object obj) {
            List list = (List) obj;
            return Collections.emptyList();
        }
    }

    /* loaded from: classes6.dex */
    public static class g extends ProtoAdapter<Boolean> {
        public g(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Boolean.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Boolean decode(p7i p7i) {
            int i = p7i.i();
            if (i == 0) {
                return Boolean.FALSE;
            }
            if (i == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(i)));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Boolean bool) {
            q7i.d(bool.booleanValue() ? 1 : 0);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ int encodedSize(Boolean bool) {
            return 1;
        }
    }

    /* loaded from: classes6.dex */
    public static class h extends ProtoAdapter<Integer> {
        public h(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Integer.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Integer decode(p7i p7i) {
            return Integer.valueOf(p7i.i());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Integer num) {
            int intValue = num.intValue();
            if (intValue >= 0) {
                q7i.d(intValue);
            } else {
                q7i.e((long) intValue);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Integer num) {
            int intValue = num.intValue();
            if (intValue >= 0) {
                return q7i.a(intValue);
            }
            return 10;
        }
    }

    /* loaded from: classes6.dex */
    public static class i extends ProtoAdapter<Integer> {
        public i(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Integer.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Integer decode(p7i p7i) {
            return Integer.valueOf(p7i.i());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Integer num) {
            q7i.d(num.intValue());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Integer num) {
            return q7i.a(num.intValue());
        }
    }

    /* loaded from: classes6.dex */
    public static class j extends ProtoAdapter<Integer> {
        public j(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Integer.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Integer decode(p7i p7i) {
            int i = p7i.i();
            return Integer.valueOf((-(i & 1)) ^ (i >>> 1));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Integer num) {
            int intValue = num.intValue();
            q7i.d((intValue >> 31) ^ (intValue << 1));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Integer num) {
            int intValue = num.intValue();
            return q7i.a((intValue >> 31) ^ (intValue << 1));
        }
    }

    /* loaded from: classes6.dex */
    public static class k extends ProtoAdapter<Integer> {
        public k(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Integer.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Integer decode(p7i p7i) {
            return Integer.valueOf(p7i.g());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Integer num) {
            q7i.f8841a.writeIntLe(num.intValue());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return 4;
        }
    }

    /* loaded from: classes6.dex */
    public static class l extends ProtoAdapter<Long> {
        public l(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Long.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Long decode(p7i p7i) {
            return Long.valueOf(p7i.j());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Long l) {
            q7i.e(l.longValue());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Long l) {
            return q7i.b(l.longValue());
        }
    }

    /* loaded from: classes6.dex */
    public static class m extends ProtoAdapter<Long> {
        public m(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Long.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Long decode(p7i p7i) {
            return Long.valueOf(p7i.j());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Long l) {
            q7i.e(l.longValue());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Long l) {
            return q7i.b(l.longValue());
        }
    }

    /* loaded from: classes6.dex */
    public static class n extends ProtoAdapter<Long> {
        public n(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Long.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Long decode(p7i p7i) {
            long j = p7i.j();
            return Long.valueOf((-(j & 1)) ^ (j >>> 1));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Long l) {
            long longValue = l.longValue();
            q7i.e((longValue >> 63) ^ (longValue << 1));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Long l) {
            long longValue = l.longValue();
            return q7i.b((longValue >> 63) ^ (longValue << 1));
        }
    }

    /* loaded from: classes6.dex */
    public static class o extends ProtoAdapter<Long> {
        public o(FieldEncoding fieldEncoding) {
            super(fieldEncoding, Long.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Long decode(p7i p7i) {
            return Long.valueOf(p7i.h());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.q7i, java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Long l) {
            q7i.f8841a.writeLongLe(l.longValue());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ int encodedSize(Long l) {
            return 8;
        }
    }

    /* loaded from: classes6.dex */
    public static final class p<K, V> extends ProtoAdapter<Map.Entry<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        public final ProtoAdapter<K> f1552a;
        public final ProtoAdapter<V> b;

        public p(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.f1552a = protoAdapter;
            this.b = protoAdapter2;
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object decode(p7i p7i) {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<K> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<V> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            this.f1552a.encodeWithTag(q7i, 1, entry.getKey());
            this.b.encodeWithTag(q7i, 2, entry.getValue());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<K> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<V> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            return this.b.encodedSizeWithTag(2, entry.getValue()) + this.f1552a.encodedSizeWithTag(1, entry.getKey());
        }
    }

    /* loaded from: classes6.dex */
    public static final class q<K, V> extends ProtoAdapter<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        public final p<K, V> f1553a;

        public q(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.f1553a = new p<>(protoAdapter, protoAdapter2);
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object decode(p7i p7i) {
            long c = p7i.c();
            K k = null;
            V v = null;
            while (true) {
                int f = p7i.f();
                if (f == -1) {
                    break;
                }
                p<K, V> pVar = this.f1553a;
                if (f == 1) {
                    k = pVar.f1552a.decode(p7i);
                } else if (f == 2) {
                    v = pVar.b.decode(p7i);
                }
            }
            p7i.d(c);
            if (k == null) {
                throw new IllegalStateException("Map entry with null key");
            } else if (v != null) {
                return Collections.singletonMap(k, v);
            } else {
                throw new IllegalStateException("Map entry with null value");
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encode(q7i q7i, Object obj) {
            Map map = (Map) obj;
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final void encodeWithTag(q7i q7i, int i, Object obj) {
            for (Map.Entry<K, V> entry : ((Map) obj).entrySet()) {
                this.f1553a.encodeWithTag(q7i, i, entry);
            }
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSize(Object obj) {
            Map map = (Map) obj;
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final int encodedSizeWithTag(int i, Object obj) {
            int i2 = 0;
            for (Map.Entry<K, V> entry : ((Map) obj).entrySet()) {
                i2 += this.f1553a.encodedSizeWithTag(i, entry);
            }
            return i2;
        }

        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public final Object redact(Object obj) {
            Map map = (Map) obj;
            return Collections.emptyMap();
        }
    }

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        BOOL = new g(fieldEncoding);
        INT32 = new h(fieldEncoding);
        UINT32 = new i(fieldEncoding);
        SINT32 = new j(fieldEncoding);
        FieldEncoding fieldEncoding2 = FieldEncoding.FIXED32;
        k kVar = new k(fieldEncoding2);
        FIXED32 = kVar;
        SFIXED32 = kVar;
        INT64 = new l(fieldEncoding);
        UINT64 = new m(fieldEncoding);
        SINT64 = new n(fieldEncoding);
        FieldEncoding fieldEncoding3 = FieldEncoding.FIXED64;
        o oVar = new o(fieldEncoding3);
        FIXED64 = oVar;
        SFIXED64 = oVar;
        FLOAT = new a(fieldEncoding2);
        DOUBLE = new b(fieldEncoding3);
        FieldEncoding fieldEncoding4 = FieldEncoding.LENGTH_DELIMITED;
        STRING = new c(fieldEncoding4);
        BYTES = new d(fieldEncoding4);
    }

    public ProtoAdapter(FieldEncoding fieldEncoding, Class<?> cls) {
        this.fieldEncoding = fieldEncoding;
        this.javaType = cls;
    }

    private ProtoAdapter<List<E>> createPacked() {
        FieldEncoding fieldEncoding = this.fieldEncoding;
        FieldEncoding fieldEncoding2 = FieldEncoding.LENGTH_DELIMITED;
        if (fieldEncoding != fieldEncoding2) {
            return new e(fieldEncoding2);
        }
        throw new IllegalArgumentException("Unable to pack a length-delimited type.");
    }

    private ProtoAdapter<List<E>> createRepeated() {
        return new f(this.fieldEncoding);
    }

    public static <M extends Message> ProtoAdapter<M> get(M m2) {
        return get(m2.getClass());
    }

    public static <E extends i5o> c<E> newEnumAdapter(Class<E> cls) {
        return new c<>(cls);
    }

    public static <K, V> ProtoAdapter<Map<K, V>> newMapAdapter(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
        return new q(protoAdapter, protoAdapter2);
    }

    public static <M extends Message<M, B>, B extends Message.a<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> cls) {
        try {
            Class<?> cls2 = Class.forName(cls.getName().concat("$Builder"));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                WireField wireField = (WireField) field.getAnnotation(WireField.class);
                if (wireField != null) {
                    linkedHashMap.put(Integer.valueOf(wireField.tag()), new a(wireField, field, cls2));
                }
            }
            return new d(cls, cls2, Collections.unmodifiableMap(linkedHashMap));
        } catch (ClassNotFoundException unused) {
            throw new IllegalArgumentException("No builder class found for message type ".concat(cls.getName()));
        }
    }

    public final ProtoAdapter<List<E>> asPacked() {
        ProtoAdapter<List<E>> protoAdapter = this.packedAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<List<E>> createPacked = createPacked();
        this.packedAdapter = createPacked;
        return createPacked;
    }

    public final ProtoAdapter<List<E>> asRepeated() {
        ProtoAdapter<List<E>> protoAdapter = this.repeatedAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<List<E>> createRepeated = createRepeated();
        this.repeatedAdapter = createRepeated;
        return createRepeated;
    }

    public abstract E decode(p7i p7i);

    public final E decode(InputStream inputStream) {
        if (inputStream != null) {
            return decode(Okio.buffer(Okio.source(inputStream)));
        }
        throw new NullPointerException("stream == null");
    }

    public abstract void encode(q7i q7i, E e2);

    public final void encode(OutputStream outputStream, E e2) {
        if (e2 == null) {
            throw new NullPointerException("value == null");
        } else if (outputStream != null) {
            BufferedSink buffer = Okio.buffer(Okio.sink(outputStream));
            encode(buffer, (BufferedSink) e2);
            buffer.emit();
        } else {
            throw new NullPointerException("stream == null");
        }
    }

    public void encodeWithTag(q7i q7i, int i2, E e2) {
        FieldEncoding fieldEncoding = this.fieldEncoding;
        q7i.getClass();
        q7i.d((i2 << 3) | fieldEncoding.value);
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            q7i.d(encodedSize(e2));
        }
        encode(q7i, (q7i) e2);
    }

    public abstract int encodedSize(E e2);

    public int encodedSizeWithTag(int i2, E e2) {
        int encodedSize = encodedSize(e2);
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            encodedSize += q7i.a(encodedSize);
        }
        return q7i.a(FieldEncoding.VARINT.value | (i2 << 3)) + encodedSize;
    }

    public E redact(E e2) {
        return null;
    }

    public String toString(E e2) {
        return e2.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.heytap.nearx.protobuff.wire.ProtoAdapter<E> */
    /* JADX WARN: Multi-variable type inference failed */
    public ProtoAdapter<?> withLabel(WireField.Label label) {
        if (!label.isRepeated()) {
            return this;
        }
        if (label.isPacked()) {
            return asPacked();
        }
        return asRepeated();
    }

    public static <M> ProtoAdapter<M> get(Class<M> cls) {
        try {
            return (ProtoAdapter) cls.getField("ADAPTER").get(null);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            throw new IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e2);
        }
    }

    public final E decode(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return decode(new p7i(bufferedSource));
        }
        throw new NullPointerException("source == null");
    }

    public final void encode(BufferedSink bufferedSink, E e2) {
        if (e2 == null) {
            throw new NullPointerException("value == null");
        } else if (bufferedSink != null) {
            encode(new q7i(bufferedSink), (q7i) e2);
        } else {
            throw new NullPointerException("sink == null");
        }
    }

    public static ProtoAdapter<?> get(String str) {
        try {
            int indexOf = str.indexOf(35);
            String substring = str.substring(0, indexOf);
            return (ProtoAdapter) Class.forName(substring).getField(str.substring(indexOf + 1)).get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
            throw new IllegalArgumentException(lda.b("failed to access ", str), e2);
        }
    }

    public final E decode(ByteString byteString) {
        if (byteString != null) {
            return decode(new Buffer().write(byteString));
        }
        throw new NullPointerException("bytes == null");
    }

    public final byte[] encode(E e2) {
        if (e2 != null) {
            Buffer buffer = new Buffer();
            try {
                encode((BufferedSink) buffer, (Buffer) e2);
                return buffer.readByteArray();
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        } else {
            throw new NullPointerException("value == null");
        }
    }

    public final E decode(byte[] bArr) {
        if (bArr != null) {
            return decode(new Buffer().write(bArr));
        }
        throw new NullPointerException("bytes == null");
    }
}
