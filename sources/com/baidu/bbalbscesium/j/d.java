package com.baidu.bbalbscesium.j;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.content.UriPermission;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Process;
import com.baidu.bbalbscesium.h;
import com.baidu.bbalbscesium.i.i;
import com.baidu.bbalbscesium.j.a;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.eq;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d extends a {
    private static final boolean i = false;
    private static final String j = "Cesium";
    private static final int k = 1;
    private static final int l = 2;
    private static final int m = 2;
    private static final long n = 5;
    private static final int o = 6;
    private static final int p = 16;
    private Context g;
    private g h;

    /* loaded from: classes.dex */
    public static final class a implements Comparable {
        private static final String[] b = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* renamed from: a  reason: collision with root package name */
        private final int f513a;

        private a(int i) {
            this.f513a = i;
        }

        public byte a() {
            return (byte) this.f513a;
        }

        public String b() {
            return b[this.f513a];
        }

        @Override // java.lang.Object
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass() && this.f513a == ((a) obj).f513a) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Object
        public int hashCode() {
            return this.f513a;
        }

        /* renamed from: a */
        public int compareTo(a aVar) {
            return this.f513a - aVar.f513a;
        }

        public static a a(byte b2, boolean z) {
            int i = b2 & 255;
            return a(z ? i >> 4 : i & 15);
        }

        public static a a(int i) {
            if (i >= 0 && i < 16) {
                return new a(i);
            }
            throw new IllegalArgumentException(bic.a("invalid idx ", i));
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Map f514a = new HashMap();

        /* loaded from: classes.dex */
        class a implements Comparator {
            public a() {
            }

            /* renamed from: a */
            public int compare(Map.Entry entry, Map.Entry entry2) {
                int intValue = ((Integer) entry2.getValue()).intValue() - ((Integer) entry.getValue()).intValue();
                if (intValue != 0) {
                    return intValue;
                }
                return ((a) entry.getKey()).compareTo((a) entry2.getKey());
            }
        }

        public List a() {
            ArrayList arrayList = new ArrayList(this.f514a.entrySet());
            Collections.sort(arrayList, new a());
            ArrayList arrayList2 = new ArrayList(6);
            int min = Math.min(6, arrayList.size());
            for (int i = 0; i < min; i++) {
                Map.Entry entry = (Map.Entry) arrayList.get(i);
                if (((Integer) entry.getValue()).intValue() > 1) {
                    arrayList2.add(entry.getKey());
                }
            }
            return arrayList2;
        }

        public void a(a aVar) {
            Integer num = (Integer) this.f514a.get(aVar);
            this.f514a.put(aVar, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
        }
    }

    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private int f516a;
        private a[] b;
        private int c;

        public c() {
            this.f516a = 33;
            this.b = new a[33];
        }

        public int a() {
            return this.c;
        }

        public a b(int i) {
            if (i < this.c) {
                return this.b[i];
            }
            StringBuilder a2 = be8.a("idx ", i, " size ");
            a2.append(this.c);
            throw new IndexOutOfBoundsException(a2.toString());
        }

        public c(byte[] bArr) {
            this.f516a = 33;
            this.b = new a[33];
            if (bArr != null && bArr.length > 0) {
                for (int i = 0; i < bArr.length; i++) {
                    a a2 = a.a(bArr[i], false);
                    a a3 = a.a(bArr[i], true);
                    a(a2);
                    a(a3);
                }
            }
        }

        private void a(int i) {
            a[] aVarArr = this.b;
            if (i - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i2 = length + (length >> 1);
                if (i2 - i >= 0) {
                    i = i2;
                }
                this.b = (a[]) Arrays.copyOf(aVarArr, i);
            }
        }

        public void a(a aVar) {
            a(this.c + 1);
            a[] aVarArr = this.b;
            int i = this.c;
            this.c = i + 1;
            aVarArr[i] = aVar;
        }

        public byte[] b() {
            int i;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i2 = 0;
            while (true) {
                i = this.c;
                if (i2 >= i / 2) {
                    break;
                }
                int i3 = i2 * 2;
                byteArrayOutputStream.write((byte) (((b(i3 + 1).a() & 255) << 4) | (b(i3).a() & 255)));
                i2++;
            }
            if (i % 2 != 0) {
                byteArrayOutputStream.write((byte) (b(i - 1).a() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* renamed from: com.baidu.bbalbscesium.j.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0013d {

        /* renamed from: a  reason: collision with root package name */
        private List f517a = new ArrayList();

        /* access modifiers changed from: package-private */
        /* renamed from: com.baidu.bbalbscesium.j.d$d$a */
        /* loaded from: classes.dex */
        public class a implements Comparator {
            public a() {
            }

            /* renamed from: a */
            public int compare(b bVar, b bVar2) {
                return bVar.f519a - bVar2.f519a;
            }
        }

        /* renamed from: com.baidu.bbalbscesium.j.d$d$b */
        /* loaded from: classes.dex */
        public static class b {

            /* renamed from: a  reason: collision with root package name */
            private int f519a;
            private a b;

            public b(a aVar) {
                this.b = aVar;
            }

            public a a() {
                return this.b;
            }

            public void b() {
                this.f519a++;
            }
        }

        public List a() {
            ArrayList arrayList = new ArrayList(this.f517a);
            Collections.sort(arrayList, new a());
            return arrayList;
        }

        public void a(a aVar) {
            this.f517a.add(new b(aVar));
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        byte[] f520a;
        byte b;
        byte[] c;

        public e(byte[] bArr, byte b, byte[] bArr2) {
            this.f520a = bArr;
            this.b = b;
            this.c = bArr2;
        }

        public h.a a() {
            try {
                String a2 = com.baidu.bbalbscesium.m.c.a(this.f520a, "", true);
                String str = new String(new byte[]{this.b}, "UTF-8");
                byte[] bArr = this.c;
                return h.a(a2, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }

        public static e a(h.a aVar) {
            try {
                byte[] c = d.c(aVar.b());
                if (c.length > 16) {
                    return null;
                }
                return new e(c, aVar.e().getBytes("UTF-8")[0], aVar.c() != null ? aVar.c().getBytes("UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f521a;
        public int b;
        public int c = 16;

        public String toString() {
            return "";
        }
    }

    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private Method f522a;
        private Method b;
        private Method c;
        private Method d;
        private Method e;

        public int a(Context context, Uri uri, int i, int i2, int i3) {
            try {
                return ((Integer) this.f522a.invoke(context, uri, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3))).intValue();
            } catch (Exception e) {
                throw new i.a(e);
            }
        }

        public void b(ContentResolver contentResolver, Uri uri, int i) {
            try {
                this.c.invoke(contentResolver, uri, Integer.valueOf(i));
            } catch (Exception e) {
                throw new i.a(e);
            }
        }

        public void a() {
            try {
                String a2 = i.a(com.baidu.bbalbscesium.i.h.a());
                Class cls = Integer.TYPE;
                this.f522a = i.a(Context.class, a2, new Class[]{Uri.class, cls, cls, cls});
                this.b = i.a(Context.class, i.a(com.baidu.bbalbscesium.i.h.d()), new Class[]{String.class, Uri.class, cls});
                this.c = i.a(ContentResolver.class, i.a(com.baidu.bbalbscesium.i.h.g()), new Class[]{Uri.class, cls});
                this.d = i.a(Context.class, i.a(com.baidu.bbalbscesium.i.h.f()), new Class[]{Uri.class, cls});
                this.e = i.a(ContentResolver.class, i.a(com.baidu.bbalbscesium.i.h.e()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }

        public void a(ContentResolver contentResolver, Uri uri, int i) {
            try {
                this.e.invoke(contentResolver, uri, Integer.valueOf(i));
            } catch (Exception e) {
                throw new i.a(e);
            }
        }

        public void a(Context context, Uri uri, int i) {
            try {
                this.d.invoke(context, uri, Integer.valueOf(i));
            } catch (Exception e) {
                throw new i.a(e);
            }
        }

        public void a(Context context, String str, Uri uri, int i) {
            try {
                this.b.invoke(context, str, uri, Integer.valueOf(i));
            } catch (Exception e) {
                throw new i.a(e);
            }
        }
    }

    public d() {
        super(b.c, b.d);
        g gVar = new g();
        this.h = gVar;
        gVar.a();
    }

    private String b(String str) {
        return eq.a(str, ".cesium");
    }

    /* access modifiers changed from: private */
    public static byte[] c(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                int digit = Character.digit(str.charAt(i3), 16);
                int digit2 = Character.digit(str.charAt(i3 + 1), 16);
                if (digit == -1 || digit2 == -1) {
                    throw new IllegalArgumentException("input is not hexadecimal");
                }
                bArr[i2] = (byte) ((digit * 16) + digit2);
            }
            return bArr;
        }
        throw new IllegalArgumentException("Expected a string of even length");
    }

    @Override // com.baidu.bbalbscesium.j.a
    public a.f a(a.e eVar, h.a aVar) {
        return a.f.d();
    }

    @Override // com.baidu.bbalbscesium.j.a
    public a.h a(String str, a.g gVar) {
        int i2;
        byte[] bArr;
        boolean z;
        Byte b2;
        try {
            i2 = this.g.getPackageManager().getPackageUid(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            i2 = -1;
        }
        if (i2 < 0) {
            return a.h.a();
        }
        f fVar = new f();
        c cVar = new c();
        C0013d dVar = new C0013d();
        C0013d dVar2 = new C0013d();
        for (int i3 = 0; i3 < 16; i3++) {
            a a2 = a.a(i3);
            if (a(str, a2, i2)) {
                dVar.a(a2);
            } else {
                dVar2.a(a2);
            }
        }
        for (int i4 = 0; i4 < 32; i4++) {
            a a3 = a(str, i4, dVar.a(), i2, fVar);
            if (a3 == null) {
                a3 = a(str, i4, dVar2.a(), i2, fVar);
            }
            if (a3 == null) {
                return a.h.a();
            }
            cVar.a(a3);
        }
        byte[] b3 = cVar.b();
        int i5 = 3;
        boolean z2 = true;
        byte[] bArr2 = {"0".getBytes()[0], "O".getBytes()[0], "V".getBytes()[0]};
        int i6 = 0;
        while (true) {
            bArr = null;
            if (i6 >= i5) {
                z = z2;
                b2 = null;
                break;
            }
            byte b4 = bArr2[i6];
            a a4 = a.a(b4, false);
            z = z2;
            if (a(str, 32, a4, i2, fVar)) {
                a a5 = a.a(b4, z);
                if (a(str, 33, a5, i2, fVar)) {
                    c cVar2 = new c();
                    cVar2.a(a4);
                    cVar2.a(a5);
                    b2 = Byte.valueOf(cVar2.b()[0]);
                    break;
                }
            }
            i6++;
            z2 = z;
            bArr2 = bArr2;
            i5 = 3;
        }
        if (b2 == null) {
            c cVar3 = new c();
            int i7 = 32;
            for (int i8 = 34; i7 < i8; i8 = 34) {
                a a6 = a(str, i7, dVar.a(), i2, fVar);
                if (a6 == null) {
                    a6 = a(str, i7, dVar2.a(), i2, fVar);
                }
                if (a6 == null) {
                    return a.h.a();
                }
                cVar3.a(a6);
                i7++;
                cVar3 = cVar3;
            }
            b2 = Byte.valueOf(cVar3.b()[0]);
        } else {
            z = false;
        }
        if (z) {
            c cVar4 = new c();
            for (int i9 = 34; i9 < 94; i9++) {
                a a7 = a(str, i9, dVar.a(), i2, fVar);
                if (a7 == null) {
                    a7 = a(str, i9, dVar2.a(), i2, fVar);
                }
                if (a7 == null) {
                    break;
                }
                cVar4.a(a7);
            }
            if (cVar4.a() > 0) {
                bArr = cVar4.b();
            }
        }
        return a.h.a(new e(b3, b2.byteValue(), bArr).a());
    }

    private a a(String str, int i2, List list, int i3, f fVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0013d.b bVar = (C0013d.b) it.next();
            if (a(str, i2, bVar.b, i3, fVar)) {
                bVar.b();
                return bVar.b;
            }
        }
        return null;
    }

    private String a(String str, int i2, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", b(str), Integer.valueOf(i2), aVar.b());
    }

    private String a(String str, a aVar) {
        return String.format("content://%s/dic/v1/%s", b(str), aVar.b());
    }

    private void a(UriMatcher uriMatcher) {
        uriMatcher.addURI(b(this.g.getPackageName()), "dat/v1/*/*", 1);
        uriMatcher.addURI(b(this.g.getPackageName()), "dic/v1/*", 2);
    }

    @Override // com.baidu.bbalbscesium.j.a
    public void a(a.d dVar) {
        this.g = this.f504a.f505a;
    }

    private boolean a(int i2, a aVar) {
        return a(Uri.parse(a(this.g.getPackageName(), i2, aVar)));
    }

    private boolean a(Uri uri) {
        Context context = this.g;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            this.h.a(context, context.getPackageName(), uri, 65);
            this.h.b(contentResolver, uri, 1);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(Uri uri, int i2) {
        Context context = this.g;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            this.h.a(context, uri, i2);
            this.h.a(contentResolver, uri, i2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(a aVar) {
        return a(Uri.parse(a(this.g.getPackageName(), aVar)));
    }

    private boolean a(c cVar, List list) {
        int i2;
        ContentResolver contentResolver = this.g.getContentResolver();
        UriMatcher uriMatcher = new UriMatcher(-1);
        a(uriMatcher);
        List<UriPermission> persistedUriPermissions = contentResolver.getPersistedUriPermissions();
        if (persistedUriPermissions == null || persistedUriPermissions.size() == 0) {
            persistedUriPermissions = contentResolver.getOutgoingPersistedUriPermissions();
        }
        if (persistedUriPermissions == null || persistedUriPermissions.size() == 0) {
            return true;
        }
        Iterator<UriPermission> it = persistedUriPermissions.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            UriPermission next = it.next();
            Uri uri = next.getUri();
            int match = uriMatcher.match(uri);
            List<String> pathSegments = uri.getPathSegments();
            int i3 = 3;
            if ((match == 1 || match == 2) && next.isWritePermission()) {
                if (!next.isReadPermission()) {
                    i3 = 2;
                }
                a(uri, i3);
            } else if (match == 1) {
                try {
                    i2 = Integer.valueOf(pathSegments.get(2).substring(1)).intValue();
                } catch (Exception unused) {
                    i2 = -1;
                }
                if (i2 >= 0 && i2 < cVar.a()) {
                    if (!cVar.b(i2).b().equals(pathSegments.get(3))) {
                    }
                }
                a(uri, 1);
            } else if (match == 2) {
                String str = pathSegments.get(2);
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((a) it2.next()).b().equals(str)) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z) {
                    a(uri, 1);
                }
            }
        }
        int a2 = cVar.a();
        for (int i4 = 0; i4 < a2; i4++) {
            if (!a(this.g.getPackageName(), i4, cVar.b(i4), Process.myUid(), (f) null)) {
                return true;
            }
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!a(this.g.getPackageName(), (a) list.get(i5), Process.myUid())) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str, int i2, a aVar, int i3, f fVar) {
        int i4;
        Uri parse = Uri.parse(a(str, i2, aVar));
        int i5 = 0;
        while (true) {
            if (i5 >= 2) {
                i4 = -1;
                break;
            }
            if (fVar != null) {
                try {
                    fVar.f521a++;
                } catch (Throwable unused) {
                    try {
                        Thread.sleep(5);
                    } catch (Exception unused2) {
                    }
                    i5++;
                }
            }
            i4 = this.h.a(this.g, parse, 0, i3, 1);
            break;
        }
        if (i4 == 0) {
            return true;
        }
        if (fVar != null) {
            fVar.b++;
        }
        return false;
    }

    private boolean a(String str, a aVar, int i2) {
        int i3;
        Uri parse = Uri.parse(a(str, aVar));
        int i4 = 0;
        while (true) {
            if (i4 >= 2) {
                i3 = -1;
                break;
            }
            try {
                i3 = this.h.a(this.g, parse, 0, i2, 1);
                break;
            } catch (Throwable unused) {
                try {
                    Thread.sleep(5);
                } catch (Exception unused2) {
                }
                i4++;
            }
        }
        return i3 == 0;
    }
}
