package com.oplus.aiunit.vision;

import android.net.Uri;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.exit.a;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: DefaultLaunchPageRule.kt */
/* loaded from: classes8.dex */
public final class oa5 implements jia {
    public static String c() {
        if (jbn.a()) {
            return "com.oplus.appplatform";
        }
        return RemoteTransfer.APP_PLATFORM_PACKAGE_NAME;
    }

    public static boolean d(Uri uri) {
        if (uri == null || !"content".equals(uri.getScheme()) || !"media".equals(uri.getAuthority())) {
            return false;
        }
        return true;
    }

    public static String e(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(str.length() * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append('0');
                }
                sb.append(Integer.toString(i, 16));
            }
            return sb.toString();
        } catch (Exception e) {
            dve.b(e.getMessage());
            return "";
        }
    }

    @Override // com.oplus.aiunit.vision.jia
    public void a(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
    }

    @Override // com.oplus.aiunit.vision.jia
    public a b(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        return a.f14613a.getValue();
    }
}
