package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.cloud.DownloadSpec;

/* compiled from: ParallelDownloadCountStrategy.kt */
/* loaded from: classes7.dex */
public final class sre {

    /* renamed from: a  reason: collision with root package name */
    public int f10049a = 3;
    public DownloadSpec b = DownloadSpec.COMPRESSED;
    public long c;

    /* compiled from: ParallelDownloadCountStrategy.kt */
    /* loaded from: classes7.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10050a;

        static {
            int[] iArr = new int[DownloadSpec.values().length];
            try {
                iArr[DownloadSpec.ORIGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadSpec.COMPRESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10050a = iArr;
        }
    }
}
