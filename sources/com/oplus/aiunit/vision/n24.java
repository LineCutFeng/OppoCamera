package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.abnormal.IllegalFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxError.kt */
/* loaded from: classes8.dex */
public abstract class n24 implements ry3 {

    /* renamed from: a  reason: collision with root package name */
    public final b71 f7412a;
    public final String b;

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b71 b71) {
            super(b71, "AssetBrokenError");
            Intrinsics.checkNotNullParameter(b71, "brokenAsset");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(b71 b71, IllegalFormat illegalFormat) {
            super(b71, "AssetDecodeError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
            Intrinsics.checkNotNullParameter(illegalFormat, "illegalFormat");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(b71 b71) {
            super(b71, "AssetDecoderInitError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(b71 b71) {
            super(b71, "AssetDecodeError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(b71 b71) {
            super(b71, "AssetDecoderInitError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(b71 b71) {
            super(b71, "IllegalAssetFormatError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
            Intrinsics.checkNotNullParameter(null, "illegalFormat");
        }
    }

    /* compiled from: CoBoxError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends n24 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(b71 b71) {
            super(b71, "IllegalAssetSpecificationError");
            Intrinsics.checkNotNullParameter(b71, "illegalAsset");
            Intrinsics.checkNotNullParameter(null, "illegalSpecification");
        }
    }

    public n24(b71 b71, String str) {
        this.f7412a = b71;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.dx3
    public final String a() {
        return this.b;
    }
}
