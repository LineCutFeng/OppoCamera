package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.accessory.nfc.sdk.logger.b;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes6.dex */
public final class ljd {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6798a;
    public final b b = new b("OAF.NFC.SDKNfcManagerImpl", new com.heytap.accessory.nfc.sdk.logger.a());

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes6.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ a[] b;
        private static final /* synthetic */ EnumEntries c;

        /* renamed from: a  reason: collision with root package name */
        private final int f6799a;
        public static final a ON_ERROR = new a("ON_ERROR", 0, 0);
        public static final a ON_REGISTERED = new a("ON_REGISTERED", 1, 1);
        public static final a ON_SAME_ACCOUNT = new a("ON_SAME_ACCOUNT", 2, 2);
        public static final a ON_TRANSMIT_READY = new a("ON_TRANSMIT_READY", 3, 3);
        public static final a ON_NFC_CONTRACT_EVENT = new a("ON_NFC_CONTRACT_EVENT", 4, 4);

        static {
            a[] a2 = a();
            b = a2;
            c = EnumEntriesKt.enumEntries(a2);
        }

        private a(String str, int i, int i2) {
            this.f6799a = i2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{ON_ERROR, ON_REGISTERED, ON_SAME_ACCOUNT, ON_TRANSMIT_READY, ON_NFC_CONTRACT_EVENT};
        }

        public static EnumEntries<a> getEntries() {
            return c;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }

        public final int getValue() {
            return this.f6799a;
        }
    }

    public ljd(Context context) {
        this.f6798a = context;
    }
}
