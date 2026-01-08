package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;

/* compiled from: RegisterPubAuth.java */
/* loaded from: classes.dex */
public final class oni extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public pni f8129a;

    @Override // com.oplus.aiunit.vision.yd1
    public final void a(w3a w3a) {
        if (w3a instanceof pni) {
            this.f8129a = (pni) w3a;
        }
    }

    @Override // com.oplus.aiunit.vision.yd1
    public final String b(String str) {
        try {
            pni pni = this.f8129a;
            if (pni != null) {
                pni.getClass();
            }
            throw new InvalidArgumentException("The key used for signing is null");
        } catch (InvalidArgumentException | InvalidKeyException e) {
            throw new EncryptException(e);
        }
    }
}
