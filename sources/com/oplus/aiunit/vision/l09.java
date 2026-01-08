package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.sharealbum.bean.CommonGalleryResponse;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetDnsProtocol.kt */
/* loaded from: classes11.dex */
public final class l09 extends CommonGalleryResponse<b> {

    /* compiled from: GetDnsProtocol.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        @SerializedName("regionCode")

        /* renamed from: a  reason: collision with root package name */
        private String f6566a;

        public a(String str) {
            this.f6566a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f6566a, ((a) obj).f6566a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f6566a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("GetDnsRequest(regionCode="), this.f6566a, ')');
        }
    }

    /* compiled from: GetDnsProtocol.kt */
    /* loaded from: classes11.dex */
    public static final class b {
        @SerializedName("atlasUrlDNS")

        /* renamed from: a  reason: collision with root package name */
        private String f6567a;

        public final String a() {
            return this.f6567a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.areEqual(this.f6567a, ((b) obj).f6567a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f6567a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("GetDnsResult(atlasUrlDNS="), this.f6567a, ')');
        }
    }
}
