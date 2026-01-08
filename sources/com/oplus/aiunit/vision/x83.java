package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CborMap.java */
/* loaded from: classes.dex */
public final class x83 extends z83 {
    public final LinkedHashMap<z83, z83> c;
    public boolean d;

    public x83() {
        this(-1);
    }

    public final boolean b(String str) {
        return this.c.containsKey(new f93(str));
    }

    public final z83 c(String str) {
        return this.c.get(new f93(str));
    }

    public final void d(String str, z83 z83) {
        this.c.put(new f93(str), z83);
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x83)) {
            return false;
        }
        x83 x83 = (x83) obj;
        if (this.d != x83.d || !this.c.equals(x83.c) || !super.equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.d), this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d) {
            sb.append("{_ ");
        } else {
            sb.append("{");
        }
        LinkedHashMap<z83, z83> linkedHashMap = this.c;
        for (z83 z83 : linkedHashMap.keySet()) {
            sb.append(z83.toString());
            sb.append(": ");
            sb.append(linkedHashMap.get(z83).toString());
            sb.append(", ");
        }
        if (sb.toString().endsWith(", ")) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("}");
        return sb.toString();
    }

    public x83(long j) {
        super(5, j);
        this.d = false;
        this.c = new LinkedHashMap<>();
    }

    public x83(JSONObject jSONObject) {
        this();
        z83 c93;
        z83 p83;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (jSONObject.isNull(next)) {
                c93 = new c93(CborSimpleValueEnum.NULL);
            } else {
                Object opt = jSONObject.opt(next);
                if (opt != null) {
                    if (opt instanceof JSONArray) {
                        p83 = new p83((JSONArray) opt);
                    } else if (opt instanceof JSONObject) {
                        p83 = new x83((JSONObject) opt);
                    } else {
                        try {
                            c93 = w83.c(opt);
                        } catch (CborException e) {
                            a0c.b("CborMap", "CborMap analyze error. " + e);
                        }
                    }
                    c93 = p83;
                }
            }
            this.c.put(new f93(next), c93);
        }
    }
}
