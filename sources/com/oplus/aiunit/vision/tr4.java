package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.Rational;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.meicam.sdk.NvsRational;
import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditShortcutAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Constants.kt */
/* loaded from: classes11.dex */
public final class tr4 implements x8a {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f10480a = {VideoUtils.AUDIO_MP3, VideoUtils.AUDIO_MPEG3, "audio/mpeg", VideoUtils.AUDIO_MPG, "audio/mp4", VideoUtils.AUDIO_AAC, VideoUtils.AUDIO_AAC_ADT, "audio/ogg", "audio/x-wav"};

    public static PublicKey c(String str, byte[] bArr) {
        if (bArr != null) {
            return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArr));
        }
        throw new InvalidArgumentException("publicKeyBytes is null");
    }

    public static SecretKeySpec d(byte[] bArr) {
        if (bArr != null) {
            return new SecretKeySpec(bArr, "AES");
        }
        throw new InvalidArgumentException("secretKeyBytes is null");
    }

    public static final ColorSpace e(int i, int i2) {
        ColorSpace colorSpace;
        if (i == 2 && i2 == 2) {
            colorSpace = yk4.a();
        } else if (i == 2 && i2 == 1) {
            colorSpace = yk4.b();
        } else if (i == 3 && i2 == 0) {
            colorSpace = yk4.c();
        } else {
            colorSpace = null;
        }
        if (colorSpace == null) {
            return yk4.j();
        }
        return colorSpace;
    }

    public static Object f(Object obj, String str, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(obj.getClass().getName()).getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("invokeMethod exception "), "CloudReflectUtil");
            return null;
        }
    }

    public static Object g(String str, String str2, Class[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("invokeStaticMethod1 exception "), "CloudReflectUtil");
            return null;
        }
    }

    public static Object h(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("newInstance exception "), "CloudReflectUtil");
            return null;
        }
    }

    public static final Rational i(NvsRational nvsRational) {
        Intrinsics.checkNotNullParameter(nvsRational, "<this>");
        return new Rational(nvsRational.num, nvsRational.den);
    }

    @Override // com.oplus.aiunit.vision.x8a
    public boolean a(int i, uln uln) {
        return ((AlbumViewData) uln) instanceof EditShortcutAlbumViewData;
    }

    @Override // com.oplus.aiunit.vision.x8a
    public boolean b(int i, uln uln) {
        return ((AlbumViewData) uln) instanceof EditShortcutAlbumViewData;
    }
}
