package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.Renderer;
import com.oplus.tblplayer.monitor.ErrorCode;

/* compiled from: AiIDStatus.kt */
/* loaded from: classes10.dex */
public final class e60 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3556a;
    public final int b;
    public final int c;
    public final boolean d;

    public e60(int i, int i2) {
        int i3;
        this.f3556a = i;
        this.b = i2;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                switch (i2) {
                    case 1001:
                        i3 = Renderer.MSG_ENABLE_VIDEO_RENDER_STUCK_DETECTOR;
                        break;
                    case 1002:
                        i3 = Renderer.MSG_SURFACE_VIEW_DESTROY;
                        break;
                    case 1003:
                        i3 = 11003;
                        break;
                    case 1004:
                        i3 = 11004;
                        break;
                    case 1005:
                        i3 = 11005;
                        break;
                    case 1006:
                        i3 = 11006;
                        break;
                    case 1007:
                        i3 = 11007;
                        break;
                    default:
                        i3 = 11000;
                        break;
                }
            } else if (i != 2) {
                if (i == 3) {
                    switch (i2) {
                        case 3001:
                            i3 = 13001;
                            break;
                        case 3002:
                            i3 = 13002;
                            break;
                        case 3003:
                            i3 = 13003;
                            break;
                        case 3004:
                            i3 = 13004;
                            break;
                        case 3005:
                            i3 = 13005;
                            break;
                        case 3006:
                            i3 = 13006;
                            break;
                        case 3007:
                            i3 = 13007;
                            break;
                        case 3008:
                            i3 = 13008;
                            break;
                        case 3009:
                            i3 = 13009;
                            break;
                        case 3010:
                            i3 = 13010;
                            break;
                        case 3011:
                            i3 = 13011;
                            break;
                        default:
                            i3 = ErrorCode.REASON_DS_SCHEME;
                            break;
                    }
                } else {
                    i3 = i;
                }
            } else if (i2 == 2000) {
                i3 = ErrorCode.REASON_TEE;
            } else if (i2 == 2001) {
                i3 = 12001;
            } else if (i2 != 2003) {
                i3 = 12002;
            } else {
                i3 = 12003;
            }
        } else {
            i3 = 10000;
        }
        this.c = i3;
        if (!(i == 0 || i == 1)) {
            z = false;
        }
        this.d = z;
    }

    public final boolean equals(Object obj) {
        e60 e60;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e60) && this.f3556a == (e60 = (e60) obj).f3556a && this.b == e60.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f3556a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiIDStatus(status=");
        sb.append(this.f3556a);
        sb.append(", tips=");
        return kj1.a(sb, this.b, ')');
    }
}
