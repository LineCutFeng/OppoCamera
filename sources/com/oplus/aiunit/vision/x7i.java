package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;

/* compiled from: ProviderUtils.java */
/* loaded from: classes6.dex */
public final class x7i {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f12003a = true;
    public static boolean b = true;
    public static boolean c = true;

    public static void a(String str) {
        if (f12003a && c) {
            Log.d("mcssdk---", "MCS-->" + str);
        }
    }

    public static boolean b(ITimeline iTimeline) {
        if (iTimeline == null || iTimeline.getVideoTrackCount() <= 0 || iTimeline.getVideoTrack(0) == null || iTimeline.getVideoTrack(0).s() == null) {
            return true;
        }
        return iTimeline.getVideoTrack(0).s().isEmpty();
    }

    public static void c(String str) {
        if (b && c) {
            Log.e("mcssdk---", "MCS-->" + str);
        }
    }

    public static void d(String str) {
        if (b && c) {
            Log.e("mcssdk---", "MCS-->" + str);
        }
    }

    public static final e60 e() {
        return new e60(3, -1);
    }

    public static ArrayList f() {
        ArrayList arrayList = new ArrayList();
        f8i f8i = new f8i();
        f8i.f4038a = "MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEvE0DoqARwzQKOb/b0cx7B0BQ4Ux8mTdND8rX9KHproZAuOP/M049VdcJ53sjVujUF1URD4IGMtkId2QYwXoDHw==";
        f8i.b = IndexProtocol.INDEX_STATE_OK;
        arrayList.add(f8i);
        return arrayList;
    }

    public static boolean g(String str, Signature signature, byte[] bArr, byte[] bArr2) {
        PublicKey publicKey;
        try {
            publicKey = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(str)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
            soe.c("convertPublicKey get exception - " + e.getMessage());
            publicKey = null;
        }
        if (publicKey == null) {
            return false;
        }
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }
}
