package com.oplus.aiunit.vision;

import android.app.Application;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvAsset.kt */
/* loaded from: classes9.dex */
public abstract class sg1 implements IAvAsset {

    /* renamed from: a  reason: collision with root package name */
    public final Application f9915a;
    public final Uri b;
    public final String c;
    public final IAvAsset.AvAssetType d;
    public final fhm e = fhm.c;
    public final ug1 f;

    /* compiled from: AvAsset.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<String, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return str;
        }
    }

    public sg1(Application application, Uri uri, String str, IAvAsset.AvAssetType avAssetType) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        Intrinsics.checkNotNullParameter(avAssetType, "type");
        this.f9915a = application;
        this.b = uri;
        this.c = str;
        this.d = avAssetType;
        ug1 ug1 = new ug1(application, uri, d());
        if (bi8.t() && bi8.b0()) {
            f(ug1);
        }
        this.f = ug1;
    }

    public static String c(String... strArr) {
        return ArraysKt___ArraysKt.joinToString$default(strArr, "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.INSTANCE, 30, (Object) null);
    }

    @Override // com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public void a(IAvAsset iAvAsset) {
        Intrinsics.checkNotNullParameter(iAvAsset, "otherAsset");
        this.f.i = iAvAsset.b();
    }

    @Override // com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public z3a b() {
        return this.f;
    }

    public final String d() {
        String b = t0d.b(this.c, null);
        if (b != null) {
            return b;
        }
        String c = t0d.c(this.f9915a, this.b);
        if (c == null) {
            return "";
        }
        return c;
    }

    public int e() {
        return 0;
    }

    public void f(ug1 ug1) {
        Intrinsics.checkNotNullParameter(ug1, "metadataAccessor");
    }

    @Override // com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public final Uri getSource() {
        return this.b;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.asset.IAvAsset
    public final IAvAsset.AvAssetType getType() {
        return this.d;
    }
}
