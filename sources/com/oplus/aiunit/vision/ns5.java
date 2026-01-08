package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DowloadSpecExt.kt */
/* loaded from: classes9.dex */
public final class ns5 {

    /* compiled from: DowloadSpecExt.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7744a;

        static {
            int[] iArr = new int[DownloadSpec.values().length];
            try {
                iArr[DownloadSpec.THUMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadSpec.COMPRESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadSpec.ORIGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7744a = iArr;
        }
    }

    public static final boolean a(DownloadSpec downloadSpec) {
        Intrinsics.checkNotNullParameter(downloadSpec, "<this>");
        int i = a.f7744a[downloadSpec.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2 || i == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
