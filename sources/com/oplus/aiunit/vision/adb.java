package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JpegSection.kt */
/* loaded from: classes9.dex */
public final class adb {

    /* renamed from: a  reason: collision with root package name */
    public int f1875a;
    public int b;
    public int c;
    public byte[] d;

    public final byte[] a() {
        byte[] bArr = this.d;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("data");
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("JpegSection(marker=");
        int i = this.f1875a;
        if (i == 196) {
            str = "DHT";
        } else if (i != 254) {
            switch (i) {
                case EventType.SCENE_MODE_BT_DEVICE:
                    str = "SOI";
                    break;
                case EventType.SCENE_MODE_LEARNING:
                    str = "EOI";
                    break;
                case EventType.SCENE_MODE_NAVIGATION:
                    str = "SOS";
                    break;
                case EventType.SCENE_MODE_VPN:
                    str = "DQT";
                    break;
                default:
                    switch (i) {
                        case 224:
                            str = "APP0";
                            break;
                        case 225:
                            str = "APP1";
                            break;
                        case 226:
                            str = "APP2";
                            break;
                        case 227:
                            str = "APP3";
                            break;
                        case 228:
                            str = "APP4";
                            break;
                        case 229:
                            str = "APP5";
                            break;
                        case 230:
                            str = "APP6";
                            break;
                        case 231:
                            str = "APP7";
                            break;
                        case 232:
                            str = "APP8";
                            break;
                        case CloudHttpStatusCode.HTTP_DATA_ERROR:
                            str = "APP9";
                            break;
                        case 234:
                            str = "APPA";
                            break;
                        case 235:
                            str = "APPB";
                            break;
                        case 236:
                            str = "APPC";
                            break;
                        case 237:
                            str = "APPD";
                            break;
                        case 238:
                            str = "APPE";
                            break;
                        case CloudHttpStatusCode.HTTP_IO_SPEED_DOWN:
                            str = "APPF";
                            break;
                        default:
                            str = "Unknown Marker";
                            break;
                    }
            }
        } else {
            str = "COM";
        }
        sb.append((Object) str);
        sb.append(", length=");
        sb.append(this.b);
        sb.append(", offset=");
        return cic.a(sb, this.c, "})");
    }
}
