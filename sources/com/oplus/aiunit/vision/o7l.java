package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.gallery.framework.abilities.hardware.hdr.b;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Vector;

/* compiled from: StateMachine.java */
/* loaded from: classes9.dex */
public class o7l {

    /* renamed from: a  reason: collision with root package name */
    public String f7923a = "MultiBrightenAreaStateMachine";
    public c b;
    public HandlerThread c;

    /* compiled from: StateMachine.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public o7l f7924a;
        public long b = System.currentTimeMillis();
        public int c;
        public String d;
        public vma e;
        public vma f;
        public vma g;

        public a(o7l o7l, Message message, String str, k7l k7l, k7l k7l2, k7l k7l3) {
            int i;
            this.f7924a = o7l;
            if (message != null) {
                i = message.what;
            } else {
                i = 0;
            }
            this.c = i;
            this.d = str;
            this.e = k7l;
            this.f = k7l2;
            this.g = k7l3;
        }

        public final String toString() {
            String str;
            String str2;
            String str3;
            StringBuilder sb = new StringBuilder("time=");
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(this.b);
            sb.append(String.format("%tm-%td %tH:%tM:%tS.%tL", instance, instance, instance, instance, instance, instance));
            sb.append(" processed=");
            vma vma = this.e;
            String str4 = "<null>";
            if (vma == null) {
                str = str4;
            } else {
                str = vma.getName();
            }
            sb.append(str);
            sb.append(" org=");
            vma vma2 = this.f;
            if (vma2 == null) {
                str2 = str4;
            } else {
                str2 = vma2.getName();
            }
            sb.append(str2);
            sb.append(" dest=");
            vma vma3 = this.g;
            if (vma3 != null) {
                str4 = vma3.getName();
            }
            sb.append(str4);
            sb.append(" what=");
            o7l o7l = this.f7924a;
            if (o7l != null) {
                o7l.getClass();
                str3 = null;
            } else {
                str3 = "";
            }
            if (TextUtils.isEmpty(str3)) {
                sb.append(this.c);
                sb.append("(0x");
                sb.append(Integer.toHexString(this.c));
                sb.append(")");
            } else {
                sb.append(str3);
            }
            if (!TextUtils.isEmpty(this.d)) {
                sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                sb.append(this.d);
            }
            return sb.toString();
        }
    }

    /* compiled from: StateMachine.java */
    /* loaded from: classes9.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final Vector<a> f7925a = new Vector<>();
        public final int b = 20;
        public int c = 0;
    }

    /* compiled from: StateMachine.java */
    /* loaded from: classes9.dex */
    public static class c extends Handler {
        public static final Object r = new Object();
        public Message b;
        public boolean d;
        public C0365c[] e;
        public C0365c[] g;
        public int h;
        public final a i;
        public final b j;
        public o7l k;
        public k7l n;
        public k7l o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f7926a = false;
        public final b c = new b();
        public int f = -1;
        public final Message l = Message.obtain();
        public final HashMap<k7l, C0365c> m = new HashMap<>();
        public boolean p = false;
        public final ArrayList<Message> q = new ArrayList<>();

        /* compiled from: StateMachine.java */
        /* loaded from: classes9.dex */
        public class a extends k7l {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.k7l
            public final boolean c(Message message) {
                c.this.k.getClass();
                return true;
            }
        }

        /* compiled from: StateMachine.java */
        /* loaded from: classes9.dex */
        public class b extends k7l {
        }

        /* compiled from: StateMachine.java */
        /* renamed from: com.oplus.aiunit.vision.o7l$c$c  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public class C0365c {

            /* renamed from: a  reason: collision with root package name */
            public k7l f7927a;
            public C0365c b;
            public boolean c;

            public final String toString() {
                String str;
                StringBuilder sb = new StringBuilder("state=");
                sb.append(this.f7927a.getName());
                sb.append(",active=");
                sb.append(this.c);
                sb.append(",parent=");
                C0365c cVar = this.b;
                if (cVar == null) {
                    str = "null";
                } else {
                    str = cVar.f7927a.getName();
                }
                sb.append(str);
                return sb.toString();
            }
        }

        public c(Looper looper, o7l o7l) {
            super(looper);
            a aVar = new a();
            this.i = aVar;
            b bVar = new b();
            this.j = bVar;
            this.k = o7l;
            b(aVar, null);
            b(bVar, null);
        }

        public static k7l a(c cVar) {
            int i = cVar.f;
            if (i >= 0) {
                return cVar.e[i].f7927a;
            }
            o7l o7l = cVar.k;
            Log.d(o7l.f7923a, onb.a("tyl tmpIndex = ", i, " index out of bound!!"));
            return cVar.e[0].f7927a;
        }

        public final C0365c b(k7l k7l, b.a aVar) {
            HashMap<k7l, C0365c> hashMap = this.m;
            C0365c cVar = null;
            if (aVar != null) {
                C0365c cVar2 = hashMap.get(aVar);
                if (cVar2 == null) {
                    cVar = b(aVar, null);
                } else {
                    cVar = cVar2;
                }
            }
            C0365c cVar3 = hashMap.get(k7l);
            if (cVar3 == null) {
                cVar3 = new C0365c();
                hashMap.put(k7l, cVar3);
            }
            C0365c cVar4 = cVar3.b;
            if (cVar4 == null || cVar4 == cVar) {
                cVar3.f7927a = k7l;
                cVar3.b = cVar;
                cVar3.c = false;
                return cVar3;
            }
            throw new RuntimeException("state already added");
        }

        public final void c(int i) {
            int i2 = i;
            while (true) {
                int i3 = this.f;
                if (i2 <= i3) {
                    if (i == i3) {
                        this.p = false;
                    }
                    this.e[i2].f7927a.a();
                    this.e[i2].c = true;
                    i2++;
                } else {
                    this.p = false;
                    return;
                }
            }
        }

        public final int d() {
            int i = this.f + 1;
            int i2 = i;
            for (int i3 = this.h - 1; i3 >= 0; i3--) {
                this.e[i2] = this.g[i3];
                i2++;
            }
            this.f = i2 - 1;
            return i;
        }

        public final void e(k7l k7l) {
            if (this.p) {
                String str = this.k.f7923a;
                Log.wtf(str, "transitionTo called while transition already in progress to " + this.o + ", new target state=" + k7l);
            }
            this.o = k7l;
        }

        /* JADX WARN: Type inference failed for: r3v6, types: [com.oplus.aiunit.vision.k7l, android.os.Message, com.oplus.aiunit.vision.o7l$c$c[], com.oplus.aiunit.vision.o7l, com.oplus.aiunit.vision.o7l$c] */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r18) {
            /*
            // Method dump skipped, instructions count: 449
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o7l.c.handleMessage(android.os.Message):void");
        }
    }

    public o7l(Looper looper) {
        this.b = new c(looper, this);
    }

    public final void a(b.a aVar, b.a aVar2) {
        c cVar = this.b;
        Object obj = c.r;
        cVar.b(aVar, aVar2);
    }

    public final void b(Message message) {
        c cVar = this.b;
        Object obj = c.r;
        Message obtainMessage = cVar.obtainMessage();
        obtainMessage.copyFrom(message);
        cVar.q.add(obtainMessage);
    }

    public final k7l c() {
        c cVar = this.b;
        if (cVar == null) {
            return null;
        }
        return c.a(cVar);
    }

    public String d(Message message) {
        throw null;
    }

    public final void e(int i) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.sendMessage(Message.obtain(cVar, i));
        }
    }

    public final void f(int i, Object obj) {
        c cVar = this.b;
        if (cVar != null) {
            cVar.sendMessage(Message.obtain(cVar, i, obj));
        }
    }

    public final void g(b.a aVar) {
        c cVar = this.b;
        Object obj = c.r;
        cVar.e(aVar);
    }

    public final String toString() {
        String str;
        String str2 = "(null)";
        try {
            String str3 = this.f7923a.toString();
            try {
                str2 = c.a(this.b).getName().toString();
            } catch (ArrayIndexOutOfBoundsException | NullPointerException unused) {
            }
            str = str2;
            str2 = str3;
        } catch (ArrayIndexOutOfBoundsException | NullPointerException unused2) {
            str = str2;
        }
        return k03.b("name=", str2, " state=", str);
    }
}
