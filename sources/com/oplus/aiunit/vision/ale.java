package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.pdb;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtherAlbumSetOrderCompatible.kt */
/* loaded from: classes8.dex */
public final class ale {

    /* renamed from: a  reason: collision with root package name */
    public static final ale f1978a = new ale();
    public static final String b;
    public static List<a> c;

    /* compiled from: OtherAlbumSetOrderCompatible.kt */
    /* loaded from: classes8.dex */
    public static final class a extends pdb.a {
        @SerializedName("bucket_id")

        /* renamed from: a  reason: collision with root package name */
        private final int f1979a;
        @SerializedName("attribute")
        private final int b;

        public a(int i, int i2) {
            this.f1979a = i;
            this.b = i2;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.f1979a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f1979a == aVar.f1979a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f1979a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OtherAlbumSetItem(bucketId=");
            sb.append(this.f1979a);
            sb.append(", attribute=");
            return kj1.a(sb, this.b, ')');
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsoluteFile().toString());
        sb.append("/other_album_set_list");
        b = sb.toString();
        c = new ArrayList();
    }
}
