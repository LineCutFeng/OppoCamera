package okhttp3.internal.ws;

import com.oplus.aiunit.vision.c21;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebSocketExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003JN\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lokhttp3/internal/ws/WebSocketExtensions;", "", "perMessageDeflate", "", "clientMaxWindowBits", "", "clientNoContextTakeover", "serverMaxWindowBits", "serverNoContextTakeover", "unknownValues", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V", "Ljava/lang/Integer;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)Lokhttp3/internal/ws/WebSocketExtensions;", "equals", "other", "hashCode", "noContextTakeover", "clientOriginated", "toString", "", "Companion", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class WebSocketExtensions {
    public static final Companion Companion = new Companion(null);
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";
    @JvmField
    public final Integer clientMaxWindowBits;
    @JvmField
    public final boolean clientNoContextTakeover;
    @JvmField
    public final boolean perMessageDeflate;
    @JvmField
    public final Integer serverMaxWindowBits;
    @JvmField
    public final boolean serverNoContextTakeover;
    @JvmField
    public final boolean unknownValues;

    /* compiled from: WebSocketExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lokhttp3/internal/ws/WebSocketExtensions$Companion;", "", "()V", "HEADER_WEB_SOCKET_EXTENSION", "", "parse", "Lokhttp3/internal/ws/WebSocketExtensions;", "responseHeaders", "Lokhttp3/Headers;", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0056, code lost:
            if (r6 != false) goto L_0x0058;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0058, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0059, code lost:
            if (r14 >= r12) goto L_0x00c7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x005b, code lost:
            r2 = okhttp3.internal.Util.delimiterOffset(r5, ';', r14, r12);
            r3 = okhttp3.internal.Util.delimiterOffset(r5, '=', r14, r2);
            r6 = okhttp3.internal.Util.trimSubstring(r5, r14, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0069, code lost:
            if (r3 >= r2) goto L_0x0076;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x006b, code lost:
            r3 = kotlin.text.StringsKt__StringsKt.removeSurrounding(okhttp3.internal.Util.trimSubstring(r5, r3 + 1, r2), (java.lang.CharSequence) "\"");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0076, code lost:
            r3 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0077, code lost:
            r14 = r2 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x007f, code lost:
            if (kotlin.text.StringsKt__StringsJVMKt.equals(r6, "client_max_window_bits", true) == false) goto L_0x0090;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0081, code lost:
            if (r7 == null) goto L_0x0084;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0083, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
            if (r3 == null) goto L_0x008c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0086, code lost:
            r7 = kotlin.text.StringsKt.toIntOrNull(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x008c, code lost:
            r7 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x008d, code lost:
            if (r7 != null) goto L_0x0059;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0096, code lost:
            if (kotlin.text.StringsKt__StringsJVMKt.equals(r6, "client_no_context_takeover", true) == false) goto L_0x00a0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0098, code lost:
            if (r8 == false) goto L_0x009b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x009a, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x009b, code lost:
            if (r3 == null) goto L_0x009e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x009d, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x009e, code lost:
            r8 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a6, code lost:
            if (kotlin.text.StringsKt__StringsJVMKt.equals(r6, "server_max_window_bits", true) == false) goto L_0x00b7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a8, code lost:
            if (r9 == null) goto L_0x00ab;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00aa, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ab, code lost:
            if (r3 == null) goto L_0x00b3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ad, code lost:
            r9 = kotlin.text.StringsKt.toIntOrNull(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b3, code lost:
            r9 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b4, code lost:
            if (r9 != null) goto L_0x0059;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00bd, code lost:
            if (kotlin.text.StringsKt__StringsJVMKt.equals(r6, "server_no_context_takeover", true) == false) goto L_0x0058;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00bf, code lost:
            if (r10 == false) goto L_0x00c2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c1, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c2, code lost:
            if (r3 == null) goto L_0x00c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c4, code lost:
            r11 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c5, code lost:
            r10 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00c7, code lost:
            r6 = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final okhttp3.internal.ws.WebSocketExtensions parse(okhttp3.Headers r20) {
            /*
            // Method dump skipped, instructions count: 216
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.WebSocketExtensions.Companion.parse(okhttp3.Headers):okhttp3.internal.ws.WebSocketExtensions");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions webSocketExtensions, boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = webSocketExtensions.perMessageDeflate;
        }
        if ((i & 2) != 0) {
            num = webSocketExtensions.clientMaxWindowBits;
        }
        if ((i & 4) != 0) {
            z2 = webSocketExtensions.clientNoContextTakeover;
        }
        if ((i & 8) != 0) {
            num2 = webSocketExtensions.serverMaxWindowBits;
        }
        if ((i & 16) != 0) {
            z3 = webSocketExtensions.serverNoContextTakeover;
        }
        if ((i & 32) != 0) {
            z4 = webSocketExtensions.unknownValues;
        }
        return webSocketExtensions.copy(z, num, z2, num2, z3, z4);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    public final WebSocketExtensions copy(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        return new WebSocketExtensions(z, num, z2, num2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        if (this.perMessageDeflate == webSocketExtensions.perMessageDeflate && Intrinsics.areEqual(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && Intrinsics.areEqual(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        boolean z = this.perMessageDeflate;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = i3 * 31;
        Integer num = this.clientMaxWindowBits;
        int i7 = 0;
        if (num != null) {
            i = num.hashCode();
        } else {
            i = 0;
        }
        int i8 = (i6 + i) * 31;
        boolean z2 = this.clientNoContextTakeover;
        if (z2) {
            z2 = true;
        }
        int i9 = z2 ? 1 : 0;
        int i10 = z2 ? 1 : 0;
        int i11 = z2 ? 1 : 0;
        int i12 = (i8 + i9) * 31;
        Integer num2 = this.serverMaxWindowBits;
        if (num2 != null) {
            i7 = num2.hashCode();
        }
        int i13 = (i12 + i7) * 31;
        boolean z3 = this.serverNoContextTakeover;
        if (z3) {
            z3 = true;
        }
        int i14 = z3 ? 1 : 0;
        int i15 = z3 ? 1 : 0;
        int i16 = z3 ? 1 : 0;
        int i17 = (i13 + i14) * 31;
        boolean z4 = this.unknownValues;
        if (!z4) {
            i2 = z4 ? 1 : 0;
        }
        return i17 + i2;
    }

    public final boolean noContextTakeover(boolean z) {
        if (z) {
            return this.clientNoContextTakeover;
        }
        return this.serverNoContextTakeover;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb.append(this.perMessageDeflate);
        sb.append(", clientMaxWindowBits=");
        sb.append(this.clientMaxWindowBits);
        sb.append(", clientNoContextTakeover=");
        sb.append(this.clientNoContextTakeover);
        sb.append(", serverMaxWindowBits=");
        sb.append(this.serverMaxWindowBits);
        sb.append(", serverNoContextTakeover=");
        sb.append(this.serverNoContextTakeover);
        sb.append(", unknownValues=");
        return c21.b(sb, this.unknownValues, ")");
    }

    public WebSocketExtensions(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        this.perMessageDeflate = z;
        this.clientMaxWindowBits = num;
        this.clientNoContextTakeover = z2;
        this.serverMaxWindowBits = num2;
        this.serverNoContextTakeover = z3;
        this.unknownValues = z4;
    }

    public /* synthetic */ WebSocketExtensions(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }
}
