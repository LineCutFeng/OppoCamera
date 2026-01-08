package com.oplus.aiunit.vision;

import android.hardware.DataSpace;
import androidx.profileinstaller.ProfileVerifier;
import com.oplus.aiunit.vision.qyc;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.misc.IMediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MetadataAccessor.kt */
/* loaded from: classes8.dex */
public final class ogn {

    /* renamed from: a  reason: collision with root package name */
    public qyc f8046a;

    public ogn(qyc qyc) {
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        this.f8046a = qyc;
    }

    public final int a() {
        Integer num;
        int i;
        Integer num2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Object a2 = this.f8046a.a(IMediaFormat.KEY_COLOR_STANDARD);
        Integer num3 = null;
        if (a2 instanceof Integer) {
            num = (Integer) a2;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 1;
        }
        Object a3 = this.f8046a.a(IMediaFormat.KEY_COLOR_TRANSFER);
        if (a3 instanceof Integer) {
            num2 = (Integer) a3;
        } else {
            num2 = null;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 3;
        }
        Object a4 = this.f8046a.a(IMediaFormat.KEY_COLOR_RANGE);
        if (a4 instanceof Integer) {
            num3 = (Integer) a4;
        }
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 2;
        }
        switch (i & 63) {
            case 2:
                i4 = 131072;
                break;
            case 3:
                i4 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                break;
            case 4:
                i4 = 262144;
                break;
            case 5:
                i4 = 327680;
                break;
            case 6:
                i4 = 393216;
                break;
            case 7:
                i4 = 458752;
                break;
            case 8:
                i4 = 524288;
                break;
            case 9:
                i4 = 589824;
                break;
            case 10:
                i4 = 655360;
                break;
            default:
                i4 = 65536;
                break;
        }
        switch (i2 & 31) {
            case 1:
                i5 = 4194304;
                break;
            case 2:
                i5 = 8388608;
                break;
            case 3:
            default:
                i5 = 12582912;
                break;
            case 4:
                i5 = 16777216;
                break;
            case 5:
                i5 = 25165824;
                break;
            case 6:
                i5 = 29360128;
                break;
            case 7:
                i5 = CastModeFlagInfo.MODE_SINGLE_APP_CAST;
                break;
            case 8:
                i5 = 20971520;
                break;
        }
        int i7 = i3 & 7;
        if (i7 == 1 || i7 != 2) {
            i6 = 134217728;
        } else {
            i6 = 268435456;
        }
        return DataSpace.pack(i4, i5, i6);
    }

    public /* synthetic */ ogn() {
        this(qyc.a.f9213a);
    }
}
