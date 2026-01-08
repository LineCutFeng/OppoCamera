package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt;
import com.oplus.gallery.foundation.ui.R$id;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Collection;
import kotlin.Result;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataSpaceExt.kt */
@SourceDebugExtension({"SMAP\nDataSpaceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSpaceExt.kt\ncom/oplus/gallery/foundation/util/ext/DataSpaceExt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes9.dex */
public final class e65 {
    @JvmStatic
    public static final mw1 a(int i, String str, boolean z) {
        byte[] bArr;
        int i2;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (TextUtils.isEmpty(str)) {
            kg8.o("SuperTextImageUtils", "hasMagicNumber filePath is null", null);
            bArr = new byte[0];
        } else {
            try {
                Result.Companion companion = Result.Companion;
                if (z) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    i2 = FileExtendedContainerExt.getOriginDataLength(context, str, i);
                } else {
                    i2 = (int) new File(str).length();
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
                bArr = t0d.a(randomAccessFile, i2);
                CloseableKt.closeFinally(randomAccessFile, null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    kg8.o("SuperTextImageUtils", "hasMagicNumber", c);
                }
                bArr = new byte[0];
            }
        }
        if (xw4.a(bArr, cjl.h)) {
            return new n97(str, bArr);
        }
        return new nil(str, bArr);
    }

    public static /* synthetic */ mw1 b(String str, int i, int i2) {
        boolean z;
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        return a(i, str, z);
    }

    public static final int c(FragmentActivity fragmentActivity) {
        View view;
        if (fragmentActivity != null) {
            view = fragmentActivity.findViewById(R$id.full_fragment_container);
        } else {
            view = null;
        }
        if (view != null) {
            return R$id.full_fragment_container;
        }
        return com.oplus.gallery.basebiz.R$id.base_fragment_container;
    }

    public static final int d(Activity activity) {
        View view;
        if (activity != null) {
            view = activity.findViewById(R$id.map_fragment_container);
        } else {
            view = null;
        }
        if (view != null) {
            return R$id.map_fragment_container;
        }
        return com.oplus.gallery.basebiz.R$id.base_fragment_container;
    }

    public static boolean e(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        return false;
    }

    public static byte[] f(@NonNull byte[] bArr, @NonNull byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static int g(int i, int i2) {
        boolean z;
        boolean z2 = true;
        if ((130023424 & i) == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if ((939524096 & i2) != i2) {
                z2 = false;
            }
            if (z2) {
                return i | 655360 | i2;
            }
            throw new IllegalArgumentException(bic.a("Invalid range ", i2).toString());
        }
        throw new IllegalArgumentException(bic.a("Invalid transfer ", i).toString());
    }
}
