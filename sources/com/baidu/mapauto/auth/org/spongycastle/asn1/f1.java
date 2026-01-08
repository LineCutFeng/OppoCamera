package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.d;
import com.google.common.base.Ascii;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import okio.Utf8;

/* loaded from: classes.dex */
public final class f1 extends r {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f814a;

    public f1(byte[] bArr) {
        this.f814a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f814a, 12);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f814a.length) + 1 + this.f814a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f814a);
    }

    public final String toString() {
        char c;
        int i;
        byte b;
        byte[] bArr = this.f814a;
        int i2 = d.f856a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < bArr.length) {
            i5++;
            byte b2 = bArr[i4];
            if ((b2 & 240) == 240) {
                i5++;
                i4 += 4;
            } else if ((b2 & 224) == 224) {
                i4 += 3;
            } else if ((b2 & 192) == 192) {
                i4 += 2;
            } else {
                i4++;
            }
        }
        char[] cArr = new char[i5];
        int i6 = 0;
        while (i3 < bArr.length) {
            byte b3 = bArr[i3];
            if ((b3 & 240) == 240) {
                int i7 = (((((b3 & 3) << 18) | ((bArr[i3 + 1] & Utf8.REPLACEMENT_BYTE) << 12)) | ((bArr[i3 + 2] & Utf8.REPLACEMENT_BYTE) << 6)) | (bArr[i3 + 3] & Utf8.REPLACEMENT_BYTE)) - 65536;
                c = (char) ((i7 & AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES) | Utf8.LOG_SURROGATE_HEADER);
                cArr[i6] = (char) ((i7 >> 10) | 55296);
                i3 += 4;
                i6++;
            } else if ((b3 & 224) == 224) {
                c = (char) (((b3 & Ascii.SI) << 12) | ((bArr[i3 + 1] & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i3 + 2] & Utf8.REPLACEMENT_BYTE));
                i3 += 3;
            } else {
                if ((b3 & 208) == 208) {
                    i = (b3 & Ascii.US) << 6;
                    b = bArr[i3 + 1];
                } else if ((b3 & 192) == 192) {
                    i = (b3 & Ascii.US) << 6;
                    b = bArr[i3 + 1];
                } else {
                    c = (char) (b3 & 255);
                    i3++;
                }
                c = (char) (i | (b & Utf8.REPLACEMENT_BYTE));
                i3 += 2;
            }
            cArr[i6] = c;
            i6++;
        }
        return new String(cArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof f1)) {
            return false;
        }
        return a.a(this.f814a, ((f1) rVar).f814a);
    }
}
