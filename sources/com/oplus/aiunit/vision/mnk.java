package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SimpleAuth.java */
/* loaded from: classes.dex */
public final class mnk extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public nnk f7251a;

    @Override // com.oplus.aiunit.vision.yd1
    public final void a(w3a w3a) {
        if (w3a instanceof nnk) {
            this.f7251a = (nnk) w3a;
        }
    }

    @Override // com.oplus.aiunit.vision.yd1
    public final String b(String str) {
        try {
            nnk nnk = this.f7251a;
            if (nnk == null || nnk.f7677a == null) {
                throw new InvalidArgumentException("secret is null");
            }
            int nextInt = new SecureRandom().nextInt(Integer.MAX_VALUE);
            String encodeToString = Base64.encodeToString(pz9.f(str.getBytes(StandardCharsets.UTF_8), tt0.g((this.f7251a.f7677a + nextInt).getBytes(StandardCharsets.UTF_8))), 2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("random", nextInt);
            jSONObject.put(BuildHeader.SIGN, encodeToString);
            return jSONObject.toString();
        } catch (InvalidArgumentException | NoSuchAlgorithmException | JSONException e) {
            throw new EncryptException(e);
        }
    }
}
