package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import com.oplus.aiunit.vision.onb;
import com.oplus.aiunit.vision.p15;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f845a;
    public final int b;
    public final byte[][] c = new byte[11];

    public v(int i, t1 t1Var) {
        this.f845a = t1Var;
        this.b = i;
    }

    public final d a() {
        int read = this.f845a.read();
        if (read == -1) {
            return null;
        }
        InputStream inputStream = this.f845a;
        boolean z = false;
        if (inputStream instanceof q1) {
            q1 q1Var = (q1) inputStream;
            q1Var.f = false;
            q1Var.c();
        }
        int b = i.b(read, this.f845a);
        if ((read & 32) != 0) {
            z = true;
        }
        int a2 = i.a(this.b, this.f845a);
        if (a2 >= 0) {
            o1 o1Var = new o1(a2, this.f845a);
            if ((read & 64) != 0) {
                return new k0(z, b, o1Var.c());
            }
            if ((read & 128) != 0) {
                return new i0(z, b, new v(u1.a(o1Var), o1Var));
            }
            if (z) {
                if (b == 4) {
                    return new c0(new v(u1.a(o1Var), o1Var));
                }
                if (b == 8) {
                    return new o0(new v(u1.a(o1Var), o1Var));
                }
                if (b == 16) {
                    return new a1(new v(u1.a(o1Var), o1Var));
                }
                if (b == 17) {
                    return new c1(new v(u1.a(o1Var), o1Var));
                }
                throw new IOException(onb.a("unknown tag ", b, " encountered"));
            } else if (b == 4) {
                return new w0(o1Var);
            } else {
                try {
                    return i.a(b, o1Var, this.c);
                } catch (IllegalArgumentException e) {
                    throw new g("corrupted stream detected", e);
                }
            }
        } else if (z) {
            v vVar = new v(this.b, new q1(this.b, this.f845a));
            if ((read & 64) != 0) {
                return new z(b, vVar);
            }
            if ((read & 128) != 0) {
                return new i0(true, b, vVar);
            }
            if (b == 4) {
                return new c0(vVar);
            }
            if (b == 8) {
                return new o0(vVar);
            }
            if (b == 16) {
                return new e0(vVar);
            }
            if (b == 17) {
                return new g0(vVar);
            }
            throw new g(p15.a(b, b.a("unknown BER object encountered: 0x")));
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    public final e b() {
        r rVar;
        e eVar = new e();
        while (true) {
            d a2 = a();
            if (a2 == null) {
                return eVar;
            }
            if (a2 instanceof p1) {
                rVar = ((p1) a2).a();
            } else {
                rVar = a2.c();
            }
            eVar.f811a.addElement(rVar);
        }
    }

    public final w a(boolean z, int i) {
        if (!z) {
            return new e1(false, i, new v0(((o1) this.f845a).c()));
        }
        e b = b();
        if (this.f845a instanceof q1) {
            if (b.f811a.size() == 1) {
                return new h0(true, i, b.a(0));
            }
            d0 d0Var = a0.f803a;
            if (b.f811a.size() >= 1) {
                d0Var = new d0(b);
            }
            return new h0(false, i, d0Var);
        } else if (b.f811a.size() == 1) {
            return new e1(true, i, b.a(0));
        } else {
            d dVar = p0.f832a;
            if (b.f811a.size() >= 1) {
                dVar = new l1(b);
            }
            return new e1(false, i, dVar);
        }
    }
}
