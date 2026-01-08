package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import javolution.context.LocalContext;
import javolution.text.Text;
import javolution.text.TextBuilder;

/* compiled from: TextFormat.java */
/* loaded from: classes4.dex */
public abstract class zvl<T> {

    /* compiled from: TextFormat.java */
    /* loaded from: classes4.dex */
    public static class a extends LocalContext.a {
        public a(zvl zvl) {
            super(zvl);
        }
    }

    /* compiled from: TextFormat.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final d f13159a = new d();

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class a extends zvl {
            public a() {
                super(Double.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                double d;
                boolean z;
                double d2;
                double doubleValue = ((Double) obj).doubleValue();
                byte[] bArr = sgc.f9919a;
                int i = (doubleValue > 0.0d ? 1 : (doubleValue == 0.0d ? 0 : -1));
                if (i < 0) {
                    d = -doubleValue;
                } else {
                    d = doubleValue;
                }
                if (d < 1.0E7d) {
                    if (i < 0) {
                        d2 = -doubleValue;
                    } else {
                        d2 = doubleValue;
                    }
                    if (d2 >= 0.001d) {
                        z = false;
                        return jz9.a(doubleValue, -1, z, textBuilder);
                    }
                }
                z = true;
                return jz9.a(doubleValue, -1, z, textBuilder);
            }
        }

        /* compiled from: TextFormat.java */
        /* renamed from: com.oplus.aiunit.vision.zvl$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0613b extends zvl {
            public C0613b() {
                super(Class.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return textBuilder.append((CharSequence) ((Class) obj).getName());
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class c extends zvl {
            public c() {
                super(Text.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return textBuilder.append((CharSequence) ((Text) obj));
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class d extends zvl {
            public d() {
                super(Object.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                textBuilder.append((CharSequence) obj.getClass().getName());
                textBuilder.append('#');
                return jz9.b(System.identityHashCode(obj), textBuilder);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class e extends zvl {
            public e() {
                super(String.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return textBuilder.append((CharSequence) obj);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class f extends zvl {
            public f() {
                super(Boolean.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                String str;
                if (((Boolean) obj).booleanValue()) {
                    str = GalleryOpenProvider.STRING_TRUE;
                } else {
                    str = GalleryOpenProvider.STRING_FALSE;
                }
                return textBuilder.append((CharSequence) str);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class g extends zvl {
            public g() {
                super(Character.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return textBuilder.append(((Character) obj).charValue());
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class h extends zvl {
            public h() {
                super(Byte.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return jz9.b(((Byte) obj).byteValue(), textBuilder);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class i extends zvl {
            public i() {
                super(Short.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return jz9.b(((Short) obj).shortValue(), textBuilder);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class j extends zvl {
            public j() {
                super(Integer.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                return jz9.b(((Integer) obj).intValue(), textBuilder);
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class k extends zvl {
            public k() {
                super(Long.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                long longValue = ((Long) obj).longValue();
                if (textBuilder instanceof TextBuilder) {
                    return textBuilder.append(longValue);
                }
                TextBuilder newInstance = TextBuilder.newInstance();
                try {
                    newInstance.append(longValue);
                    return textBuilder.append((CharSequence) newInstance);
                } finally {
                    TextBuilder.recycle(newInstance);
                }
            }
        }

        /* compiled from: TextFormat.java */
        /* loaded from: classes4.dex */
        public static class l extends zvl {
            public l() {
                super(Float.class);
            }

            @Override // com.oplus.aiunit.vision.zvl
            public final Appendable a(Object obj, TextBuilder textBuilder) {
                float f;
                boolean z;
                float floatValue = ((Float) obj).floatValue();
                double d = (double) floatValue;
                byte[] bArr = sgc.f9919a;
                int i = (floatValue > 0.0f ? 1 : (floatValue == 0.0f ? 0 : -1));
                if (i < 0) {
                    f = -floatValue;
                } else {
                    f = floatValue;
                }
                if (((double) f) < 1.0E7d) {
                    if (i < 0) {
                        floatValue = -floatValue;
                    }
                    if (((double) floatValue) >= 0.001d) {
                        z = false;
                        return jz9.a(d, 10, z, textBuilder);
                    }
                }
                z = true;
                return jz9.a(d, 10, z, textBuilder);
            }
        }

        static {
            new e();
            new f();
            new g();
            new h();
            new i();
            new j();
            new k();
            new l();
            new a();
            new C0613b();
            new c();
        }
    }

    public zvl(Class<T> cls) {
        if (cls != null) {
            wmi.f11764a.i(new a(this), cls, a.class);
        }
    }

    public abstract Appendable a(Object obj, TextBuilder textBuilder);
}
