package com.oplus.aiunit.vision;

import java.net.HttpURLConnection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ICloudHttpClient.kt */
/* loaded from: classes6.dex */
public interface p6a {

    /* compiled from: ICloudHttpClient.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0382a f8356a = new C0382a();

        /* compiled from: ICloudHttpClient.kt */
        /* renamed from: com.oplus.aiunit.vision.p6a$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C0382a implements p6a {

            /* compiled from: ICloudHttpClient.kt */
            /* renamed from: com.oplus.aiunit.vision.p6a$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes6.dex */
            public static final class C0383a extends Lambda implements Function0<byte[]> {
                final /* synthetic */ byte[] $byteArray;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0383a(byte[] bArr) {
                    super(0);
                    this.$byteArray = bArr;
                }

                @Override // kotlin.jvm.functions.Function0
                public final byte[] invoke() {
                    return this.$byteArray;
                }
            }

            /* compiled from: ICloudHttpClient.kt */
            /* renamed from: com.oplus.aiunit.vision.p6a$a$a$b */
            /* loaded from: classes6.dex */
            public static final class b extends Lambda implements Function0<Long> {
                final /* synthetic */ HttpURLConnection $connection;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(HttpURLConnection httpURLConnection) {
                    super(0);
                    this.$connection = httpURLConnection;
                }

                /* Return type fixed from 'long' to match base method */
                /* JADX WARN: Type inference failed for: r0v0, types: [long, java.lang.Long] */
                @Override // kotlin.jvm.functions.Function0
                public final Long invoke() {
                    return (long) this.$connection.getContentLength();
                }
            }

            /* compiled from: ICloudHttpClient.kt */
            /* renamed from: com.oplus.aiunit.vision.p6a$a$a$c */
            /* loaded from: classes6.dex */
            public static final class c extends Lambda implements Function0<byte[]> {
                public static final c INSTANCE = new c();

                public c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final byte[] invoke() {
                    return new byte[0];
                }
            }

            /* compiled from: ICloudHttpClient.kt */
            /* renamed from: com.oplus.aiunit.vision.p6a$a$a$d */
            /* loaded from: classes6.dex */
            public static final class d extends Lambda implements Function0<Long> {
                public static final d INSTANCE = new d();

                public d() {
                    super(0);
                }

                /* Return type fixed from 'long' to match base method */
                @Override // kotlin.jvm.functions.Function0
                public final Long invoke() {
                    return null;
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:48:0x012e  */
            @Override // com.oplus.aiunit.vision.p6a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final com.oplus.aiunit.vision.eka a(com.oplus.aiunit.vision.yja r15) {
                /*
                // Method dump skipped, instructions count: 445
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p6a.a.C0382a.a(com.oplus.aiunit.vision.yja):com.oplus.aiunit.vision.eka");
            }
        }
    }

    eka a(yja yja);
}
