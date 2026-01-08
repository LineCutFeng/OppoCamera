package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import java.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIdPhotoReqeust.kt */
@SourceDebugExtension({"SMAP\nAiIdPhotoReqeust.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIdPhotoReqeust.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/net/IdPhotoTokenRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
/* loaded from: classes10.dex */
public final class yqa extends rqa {
    public final a f;
    public final String g;
    public final String h = "IdPhotoTokenRequest";

    /* compiled from: AiIdPhotoReqeust.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("requestId")

        /* renamed from: a  reason: collision with root package name */
        private final String f12671a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "requestId");
            this.f12671a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f12671a, ((a) obj).f12671a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f12671a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("RequestTokenForm(requestId="), this.f12671a, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(Context context, a aVar, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "requestTokenForm");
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
            return "https://album-idcard.heytapmobi.com".concat("/v2/idcard/getToken");
        }
        return null;
    }
}
