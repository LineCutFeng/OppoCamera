package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LazyHeaders.java */
/* loaded from: classes5.dex */
public final class ylb implements gv9 {
    public final Map<String, List<xlb>> b;
    public volatile Map<String, String> c;

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes5.dex */
    public static final class a {
        public static final Map<String, List<xlb>> b;

        /* renamed from: a  reason: collision with root package name */
        public final Map<String, List<xlb>> f12600a = b;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb = new StringBuilder(property.length());
                for (int i = 0; i < length; i++) {
                    char charAt = property.charAt(i);
                    if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                        sb.append(charAt);
                    } else {
                        sb.append('?');
                    }
                }
                property = sb.toString();
            }
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                hashMap.put(HttpHeaders.USER_AGENT, Collections.singletonList(new b(property)));
            }
            b = Collections.unmodifiableMap(hashMap);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes5.dex */
    public static final class b implements xlb {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final String f12601a;

        public b(@NonNull String str) {
            this.f12601a = str;
        }

        @Override // com.oplus.aiunit.vision.xlb
        public final String a() {
            return this.f12601a;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f12601a.equals(((b) obj).f12601a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f12601a.hashCode();
        }

        public final String toString() {
            return vdo.a(new StringBuilder("StringHeaderFactory{value='"), this.f12601a, "'}");
        }
    }

    public ylb(Map<String, List<xlb>> map) {
        this.b = Collections.unmodifiableMap(map);
    }

    @Override // com.oplus.aiunit.vision.gv9
    public final Map<String, String> a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.c;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<xlb>> entry : this.b.entrySet()) {
            List<xlb> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String a2 = value.get(i).a();
                if (!TextUtils.isEmpty(a2)) {
                    sb.append(a2);
                    if (i != value.size() - 1) {
                        sb.append(FileHighlighter.PARAMS_DIVIDER);
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ylb) {
            return this.b.equals(((ylb) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return q15.b(new StringBuilder("LazyHeaders{headers="), this.b, '}');
    }
}
