package com.oplus.aiunit.vision;

/* compiled from: StringSqlSimplifier.kt */
/* loaded from: classes9.dex */
public final class gel extends iw1 {
    public final boolean e;

    public gel(String str, boolean z) {
        super(str);
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.iw1
    public final boolean b(char c) {
        boolean z;
        boolean z2;
        if (this.e) {
            Character valueOf = Character.valueOf(c);
            if (valueOf != null && valueOf.charValue() == '\'') {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return true;
            }
        } else {
            Character valueOf2 = Character.valueOf(c);
            if (valueOf2 != null && valueOf2.charValue() == '\"') {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.iw1
    public final int c(char c, int i) {
        this.c.append(c);
        return i;
    }
}
