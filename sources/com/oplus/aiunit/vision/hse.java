package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* compiled from: ParameterHandler.java */
/* loaded from: classes3.dex */
public abstract class hse<T> {

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class a<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5196a;
        public final int b;
        public final iu4<T, RequestBody> c;

        public a(Method method, int i, iu4<T, RequestBody> iu4) {
            this.f5196a = method;
            this.b = i;
            this.c = iu4;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            int i = this.b;
            Method method = this.f5196a;
            if (t != null) {
                try {
                    rui.k = this.c.convert(t);
                } catch (IOException e) {
                    throw x9n.k(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            } else {
                throw x9n.j(method, i, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class b<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f5197a;
        public final iu4<T, String> b;
        public final boolean c;

        public b(String str, iu4<T, String> iu4, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f5197a = str;
            this.b = iu4;
            this.c = z;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            String convert;
            if (t != null && (convert = this.b.convert(t)) != null) {
                String str = this.f5197a;
                boolean z = this.c;
                FormBody.Builder builder = rui.j;
                if (z) {
                    builder.addEncoded(str, convert);
                } else {
                    builder.add(str, convert);
                }
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class c<T> extends hse<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5198a;
        public final int b;
        public final iu4<T, String> c;
        public final boolean d;

        public c(Method method, int i, iu4<T, String> iu4, boolean z) {
            this.f5198a = method;
            this.b = i;
            this.c = iu4;
            this.d = z;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.aiunit.vision.iu4<T, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Object obj) {
            Map map = (Map) obj;
            int i = this.b;
            Method method = this.f5198a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            iu4<T, String> iu4 = this.c;
                            String str2 = (String) iu4.convert(value);
                            if (str2 != null) {
                                boolean z = this.d;
                                FormBody.Builder builder = rui.j;
                                if (z) {
                                    builder.addEncoded(str, str2);
                                } else {
                                    builder.add(str, str2);
                                }
                            } else {
                                throw x9n.j(method, i, "Field map value '" + value + "' converted to null by " + iu4.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw x9n.j(method, i, if3.a("Field map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw x9n.j(method, i, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw x9n.j(method, i, "Field map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class d<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f5199a;
        public final iu4<T, String> b;

        public d(String str, iu4<T, String> iu4) {
            Objects.requireNonNull(str, "name == null");
            this.f5199a = str;
            this.b = iu4;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            String convert;
            if (t != null && (convert = this.b.convert(t)) != null) {
                rui.a(this.f5199a, convert);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class e<T> extends hse<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5200a;
        public final int b;
        public final iu4<T, String> c;

        public e(Method method, int i, iu4<T, String> iu4) {
            this.f5200a = method;
            this.b = i;
            this.c = iu4;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.vision.iu4<T, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Object obj) {
            Map map = (Map) obj;
            int i = this.b;
            Method method = this.f5200a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            rui.a(str, (String) this.c.convert(value));
                        } else {
                            throw x9n.j(method, i, if3.a("Header map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw x9n.j(method, i, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw x9n.j(method, i, "Header map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class f extends hse<Headers> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5201a;
        public final int b;

        public f(Method method, int i) {
            this.f5201a = method;
            this.b = i;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.rui, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Headers headers) {
            Headers headers2 = headers;
            if (headers2 != null) {
                rui.f.addAll(headers2);
                return;
            }
            throw x9n.j(this.f5201a, this.b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class g<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5202a;
        public final int b;
        public final Headers c;
        public final iu4<T, RequestBody> d;

        public g(Method method, int i, Headers headers, iu4<T, RequestBody> iu4) {
            this.f5202a = method;
            this.b = i;
            this.c = headers;
            this.d = iu4;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            if (t != null) {
                try {
                    rui.i.addPart(this.c, this.d.convert(t));
                } catch (IOException e) {
                    throw x9n.j(this.f5202a, this.b, "Unable to convert " + t + " to RequestBody", e);
                }
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class h<T> extends hse<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5203a;
        public final int b;
        public final iu4<T, RequestBody> c;
        public final String d;

        public h(Method method, int i, iu4<T, RequestBody> iu4, String str) {
            this.f5203a = method;
            this.b = i;
            this.c = iu4;
            this.d = str;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: com.oplus.aiunit.vision.iu4<T, okhttp3.RequestBody> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Object obj) {
            Map map = (Map) obj;
            int i = this.b;
            Method method = this.f5203a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            rui.i.addPart(Headers.of(HttpHeaders.CONTENT_DISPOSITION, if3.a("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.d), (RequestBody) this.c.convert(value));
                        } else {
                            throw x9n.j(method, i, if3.a("Part map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw x9n.j(method, i, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw x9n.j(method, i, "Part map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class i<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5204a;
        public final int b;
        public final String c;
        public final iu4<T, String> d;
        public final boolean e;

        public i(Method method, int i, String str, iu4<T, String> iu4, boolean z) {
            this.f5204a = method;
            this.b = i;
            Objects.requireNonNull(str, "name == null");
            this.c = str;
            this.d = iu4;
            this.e = z;
        }

        /* JADX WARNING: Removed duplicated region for block: B:48:0x00de  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00e1  */
        @Override // com.oplus.aiunit.vision.hse
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.rui r18, T r19) {
            /*
            // Method dump skipped, instructions count: 262
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hse.i.a(com.oplus.aiunit.vision.rui, java.lang.Object):void");
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class j<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f5205a;
        public final iu4<T, String> b;
        public final boolean c;

        public j(String str, iu4<T, String> iu4, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f5205a = str;
            this.b = iu4;
            this.c = z;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            String convert;
            if (t != null && (convert = this.b.convert(t)) != null) {
                rui.b(this.f5205a, convert, this.c);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class k<T> extends hse<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5206a;
        public final int b;
        public final iu4<T, String> c;
        public final boolean d;

        public k(Method method, int i, iu4<T, String> iu4, boolean z) {
            this.f5206a = method;
            this.b = i;
            this.c = iu4;
            this.d = z;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.aiunit.vision.iu4<T, java.lang.String> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Object obj) {
            Map map = (Map) obj;
            int i = this.b;
            Method method = this.f5206a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            iu4<T, String> iu4 = this.c;
                            String str2 = (String) iu4.convert(value);
                            if (str2 != null) {
                                rui.b(str, str2, this.d);
                            } else {
                                throw x9n.j(method, i, "Query map value '" + value + "' converted to null by " + iu4.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw x9n.j(method, i, if3.a("Query map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw x9n.j(method, i, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw x9n.j(method, i, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class l<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final iu4<T, String> f5207a;
        public final boolean b;

        public l(iu4<T, String> iu4, boolean z) {
            this.f5207a = iu4;
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            if (t != null) {
                rui.b(this.f5207a.convert(t), null, this.b);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class m extends hse<MultipartBody.Part> {

        /* renamed from: a  reason: collision with root package name */
        public static final m f5208a = new m();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.rui, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, MultipartBody.Part part) {
            MultipartBody.Part part2 = part;
            if (part2 != null) {
                rui.i.addPart(part2);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class n extends hse<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final Method f5209a;
        public final int b;

        public n(Method method, int i) {
            this.f5209a = method;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, Object obj) {
            if (obj != null) {
                rui.c = obj.toString();
                return;
            }
            int i = this.b;
            throw x9n.j(this.f5209a, i, "@Url parameter is null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes3.dex */
    public static final class o<T> extends hse<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Class<T> f5210a;

        public o(Class<T> cls) {
            this.f5210a = cls;
        }

        @Override // com.oplus.aiunit.vision.hse
        public final void a(rui rui, T t) {
            rui.e.tag(this.f5210a, t);
        }
    }

    public abstract void a(rui rui, T t);
}
