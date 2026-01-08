package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import java.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIdPhotoReqeust.kt */
@SourceDebugExtension({"SMAP\nAiIdPhotoReqeust.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIdPhotoReqeust.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/net/IdPhotoPortraitRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes10.dex */
public final class wqa extends rqa {
    public final a f;
    public final String g;
    public final String h = "IdPhotoPortraitRequest";

    /* compiled from: AiIdPhotoReqeust.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("requestId")

        /* renamed from: a  reason: collision with root package name */
        private final String f11812a;
        @SerializedName("picString")
        private final String b;
        @SerializedName("token")
        private final String c;
        @SerializedName("sdkVersion")
        private final String d;
        @SerializedName("picMd5")
        private final String e;

        public a(String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(str, "requestId");
            Intrinsics.checkNotNullParameter(str2, "picString");
            Intrinsics.checkNotNullParameter(str3, "token");
            Intrinsics.checkNotNullParameter(str4, "sdkVersion");
            Intrinsics.checkNotNullParameter(str5, "picMd5");
            this.f11812a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11812a, aVar.f11812a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.e.hashCode() + nl.b(this.d, nl.b(this.c, nl.b(this.b, this.f11812a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RequestPortraitForm(requestId=");
            sb.append(this.f11812a);
            sb.append(", picString=");
            sb.append(this.b);
            sb.append(", token=");
            sb.append(this.c);
            sb.append(", sdkVersion=");
            sb.append(this.d);
            sb.append(", picMd5=");
            return q15.a(sb, this.e, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wqa(Context context, a aVar, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "requestPortraitForm");
        Intrinsics.checkNotNullParameter(str, "aesKey");
        this.f = aVar;
        this.g = str;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.h;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<String> getRequestParam() {
        String h = ydb.h(this.f);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        Intrinsics.checkNotNullParameter(h, "data");
        String str = this.g;
        Intrinsics.checkNotNullParameter(str, "secretKey");
        byte[] decode = Base64.getDecoder().decode(str);
        Intrinsics.checkNotNull(decode);
        String c = v51.c(h, "AES/CTR/NoPadding", decode);
        if (c != null) {
            return new udb(c);
        }
        return null;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        if (e01.b().a() != null) {
            return "https://album-idcard.heytapmobi.com".concat("/v2/idcard/idCardAnalysis");
        }
        return null;
    }
}
