package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.lui;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequestData.kt */
/* loaded from: classes10.dex */
public final class tui {

    /* renamed from: a  reason: collision with root package name */
    public final long f10527a;
    public final long b;
    public final uui c;
    public final a d;
    public final Bitmap e;
    public final Uri f;
    public final boolean g;

    /* compiled from: RequestData.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f10528a;
        public final Bitmap b;
        public final UHdrMetadataPack c;

        public a(Bitmap bitmap, Bitmap bitmap2, UHdrMetadataPack uHdrMetadataPack) {
            Intrinsics.checkNotNullParameter(bitmap, "originalBitmap");
            this.f10528a = bitmap;
            this.b = bitmap2;
            this.c = uHdrMetadataPack;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f10528a, aVar.f10528a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f10528a.hashCode() * 31;
            int i2 = 0;
            Bitmap bitmap = this.b;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            UHdrMetadataPack uHdrMetadataPack = this.c;
            if (uHdrMetadataPack != null) {
                i2 = uHdrMetadataPack.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "OriginalInfo(originalBitmap=" + this.f10528a + ", originGainMap=" + this.b + ", originUHdrMetadataPack=" + this.c + ')';
        }
    }

    /* compiled from: RequestData.kt */
    /* loaded from: classes10.dex */
    public static final class b implements lui.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tui f10529a;

        public b(tui tui) {
            this.f10529a = tui;
        }

        @Override // com.oplus.aiunit.vision.lui.a
        public final void a(long j, fme fme) {
            Intrinsics.checkNotNullParameter(fme, "outputData");
            uui uui = this.f10529a.c;
            if (uui != null) {
                uui.a(j, fme);
            }
        }
    }

    public tui(long j, uui uui, a aVar, Bitmap bitmap, Uri uri, boolean z, int i) {
        long j2;
        if ((i & 2) != 0) {
            j2 = System.currentTimeMillis();
        } else {
            j2 = 0;
        }
        uui = (i & 4) != 0 ? null : uui;
        z = (i & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(aVar, "originalInfo");
        Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.f10527a = j;
        this.b = j2;
        this.c = uui;
        this.d = aVar;
        this.e = bitmap;
        this.f = uri;
        this.g = z;
    }

    public static lui a(tui tui, Function0 function0) {
        Intrinsics.checkNotNullParameter(tui, "requestData");
        return new lui(tui.f10527a, tui, new b(tui), function0);
    }

    public final Bitmap b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tui)) {
            return false;
        }
        tui tui = (tui) obj;
        if (this.f10527a == tui.f10527a && this.b == tui.b && Intrinsics.areEqual(this.c, tui.c) && Intrinsics.areEqual(this.d, tui.d) && Intrinsics.areEqual(this.e, tui.e) && Intrinsics.areEqual(this.f, tui.f) && this.g == tui.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.b, Long.hashCode(this.f10527a) * 31, 31);
        uui uui = this.c;
        if (uui == null) {
            i = 0;
        } else {
            i = uui.hashCode();
        }
        int hashCode = this.d.hashCode();
        int a3 = mi.a(this.e, (hashCode + ((a2 + i) * 31)) * 31, 31);
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + a3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequestData(id=");
        sb.append(this.f10527a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", callBack=");
        sb.append(this.c);
        sb.append(", originalInfo=");
        sb.append(this.d);
        sb.append(", inputBitmap=");
        sb.append(this.e);
        sb.append(", imageUri=");
        sb.append(this.f);
        sb.append(", isUhdrPhoto=");
        return lg2.c(sb, this.g, ')');
    }
}
