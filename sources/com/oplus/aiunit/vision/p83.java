package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CborArray.java */
/* loaded from: classes.dex */
public final class p83 extends z83 {
    public final ArrayList<z83> c;
    public boolean d;

    public p83() {
        this(-1);
    }

    @Override // com.oplus.aiunit.vision.z83
    public final boolean equals(Object obj) {
        if (!(obj instanceof p83)) {
            return false;
        }
        p83 p83 = (p83) obj;
        if (this.d != p83.d || !super.equals(obj) || !this.c.equals(p83.c)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.z83
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.d), this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.d) {
            sb.append("_ ");
        }
        sb.append(Arrays.toString(this.c.toArray()).substring(1));
        return sb.toString();
    }

    public p83(long j) {
        super(4, j);
        this.d = false;
        this.c = new ArrayList<>();
    }

    public p83(JSONArray jSONArray) {
        this();
        z83 z83;
        z83 x83;
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.isNull(i)) {
                z83 = new c93(CborSimpleValueEnum.NULL);
            } else {
                Object opt = jSONArray.opt(i);
                if (opt instanceof JSONArray) {
                    x83 = new p83((JSONArray) opt);
                } else if (opt instanceof JSONObject) {
                    x83 = new x83((JSONObject) opt);
                } else {
                    try {
                        z83 = w83.c(opt);
                    } catch (CborException e) {
                        a0c.b("CborArray", "CborArray analyze error. " + e);
                    }
                }
                z83 = x83;
            }
            this.c.add(z83);
        }
    }
}
