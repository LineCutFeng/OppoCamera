package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.cra;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: Path.java */
/* loaded from: classes8.dex */
public final class fue {
    public static final fue g = new fue(null, "ROOT");

    /* renamed from: a  reason: collision with root package name */
    public final fue f4286a;
    public final String b;
    public volatile String c;
    public String d;
    public WeakReference<MediaObject> e;
    public cra<String, fue> f;

    public fue(fue fue, String str) {
        this.f4286a = fue;
        this.b = str;
    }

    public static fue b(String str) {
        fue fue;
        synchronized (fue.class) {
            String[] l = l(str);
            fue = g;
            for (String str2 : l) {
                fue = fue.e(str2);
            }
        }
        return fue;
    }

    public static String[] l(String str) {
        if (str == null || str.length() == 0) {
            return new String[0];
        }
        int length = str.length();
        if (str.charAt(0) == '/') {
            ArrayList arrayList = new ArrayList();
            int i = 1;
            while (i < length) {
                int i2 = 0;
                int i3 = i;
                while (i3 < length) {
                    char charAt = str.charAt(i3);
                    if (charAt != '{') {
                        if (charAt != '}') {
                            if (i2 == 0 && charAt == '/') {
                                break;
                            }
                        } else {
                            i2--;
                        }
                    } else {
                        i2++;
                    }
                    i3++;
                }
                if (i2 != 0) {
                    kg8.K("Path", "", new RuntimeException("unbalanced brace in path:".concat(str)));
                }
                arrayList.add(str.substring(i, i3));
                i = i3 + 1;
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            return strArr;
        }
        throw new IllegalArgumentException("malformed path:".concat(str));
    }

    public static String[] m(String str) {
        int length = str.length();
        if (str.charAt(0) == '{') {
            int i = 1;
            int i2 = length - 1;
            if (str.charAt(i2) == '}') {
                ArrayList arrayList = new ArrayList();
                while (i < i2) {
                    int i3 = 0;
                    int i4 = i;
                    while (i4 < i2) {
                        char charAt = str.charAt(i4);
                        if (charAt != '{') {
                            if (charAt != '}') {
                                if (i3 == 0 && charAt == ',') {
                                    break;
                                }
                            } else {
                                i3--;
                            }
                        } else {
                            i3++;
                        }
                        i4++;
                    }
                    if (i3 != 0) {
                        kg8.K("Path", "", new RuntimeException("unbalanced brace in path:".concat(str)));
                    }
                    arrayList.add(str.substring(i, i4));
                    i = i4 + 1;
                }
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                return strArr;
            }
        }
        throw new IllegalArgumentException("bad sequence: ".concat(str));
    }

    public final fue a(String... strArr) {
        StringBuilder sb = new StringBuilder("{");
        if (strArr.length == 0) {
            sb.append("}");
        } else {
            for (String str : strArr) {
                sb.append(str + ",");
            }
            sb.replace(sb.length() - 1, sb.length(), "}");
        }
        return e(sb.toString());
    }

    public final fue c(int i) {
        return e(String.valueOf(i));
    }

    public final fue d(long j) {
        return e(String.valueOf(j));
    }

    public final fue e(String str) {
        fue fue;
        synchronized (fue.class) {
            cra<String, fue> cra = this.f;
            if (cra == null) {
                this.f = new cra<>();
            } else {
                synchronized (cra) {
                    cra.a();
                    cra.a<String, fue> aVar = cra.f2960a.get(str);
                    if (aVar == null) {
                        fue = null;
                    } else {
                        fue = aVar.get();
                    }
                }
                fue fue2 = fue;
                if (fue2 != null) {
                    return fue2;
                }
            }
            fue fue3 = new fue(this, str);
            cra<String, fue> cra2 = this.f;
            synchronized (cra2) {
                cra2.a();
                cra.a<String, fue> put = cra2.f2960a.put(str, new cra.a<>(str, fue3, cra2.b));
                if (put != null) {
                    put.get();
                }
            }
            return fue3;
        }
    }

    public final MediaObject f() {
        MediaObject mediaObject;
        synchronized (fue.class) {
            WeakReference<MediaObject> weakReference = this.e;
            if (weakReference == null) {
                mediaObject = null;
            } else {
                mediaObject = weakReference.get();
            }
        }
        return mediaObject;
    }

    public final fue g() {
        fue fue;
        synchronized (fue.class) {
            fue = this.f4286a;
        }
        return fue;
    }

    public final String h() {
        String str;
        synchronized (fue.class) {
            fue fue = g;
            if (this == fue) {
                return "";
            }
            synchronized (fue.class) {
                if (this != fue) {
                    while (true) {
                        fue fue2 = this.f4286a;
                        if (fue2 != g) {
                            this = fue2;
                        } else {
                            str = this.b;
                        }
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return str;
        }
    }

    public final void i() {
        kg8.d("Path", "resetObjectFromFileManager:" + this);
        synchronized (fue.class) {
            this.e = null;
        }
    }

    public final void j(MediaObject mediaObject) {
        synchronized (fue.class) {
            WeakReference<MediaObject> weakReference = this.e;
            if (weakReference == null || weakReference.get() == null) {
                this.e = new WeakReference<>(mediaObject);
            }
        }
    }

    public final String[] k() {
        String[] strArr;
        synchronized (fue.class) {
            int i = 0;
            for (fue fue = this; fue != g; fue = fue.f4286a) {
                i++;
            }
            strArr = new String[i];
            int i2 = i - 1;
            while (this != g) {
                strArr[i2] = this.b;
                this = this.f4286a;
                i2--;
            }
        }
        return strArr;
    }

    public final String toString() {
        if (this.c == null) {
            synchronized (fue.class) {
                if (this.c == null) {
                    StringBuilder sb = new StringBuilder();
                    String[] k = k();
                    for (String str : k) {
                        sb.append("/");
                        sb.append(str);
                    }
                    this.c = sb.toString();
                }
            }
        }
        return this.c;
    }
}
