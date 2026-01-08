package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.LocalAlbumSet;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.model.data.local.set.e;
import com.oplus.gallery.business_lib.model.data.local.set.f;
import com.oplus.gallery.business_lib.model.data.local.set.g;
import com.oplus.gallery.business_lib.model.data.local.set.h;
import com.oplus.gallery.business_lib.model.data.local.set.i;
import com.oplus.gallery.business_lib.model.data.local.set.j;
import com.oplus.gallery.business_lib.model.data.local.set.k;
import com.oplus.gallery.business_lib.model.data.local.set.l;
import com.oplus.gallery.business_lib.model.data.local.set.m;
import com.oplus.gallery.business_lib.model.data.local.set.n;
import com.oplus.gallery.business_lib.model.data.local.set.o;
import com.oplus.gallery.business_lib.model.data.local.set.p;
import com.oplus.gallery.business_lib.model.data.local.set.q;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.business_lib.model.data.local.set.s;
import com.oplus.gallery.business_lib.model.data.local.set.t;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalSource.java */
/* loaded from: classes8.dex */
public final class vwb extends ymc {
    public final UriMatcher g;

    /* compiled from: LocalSource.java */
    /* loaded from: classes8.dex */
    public static class b implements Comparator<lue>, Serializable {
        private b() {
        }

        public int compare(lue lue, lue lue2) {
            lue.getClass();
            throw null;
        }
    }

    static {
        new b();
    }

    public vwb() {
        super("local");
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.g = uriMatcher;
        uriMatcher.addURI("media", "*/images/media/#", 85);
        uriMatcher.addURI("media", "*/video/media/#", 86);
        uriMatcher.addURI("media", "*/images/media", 18);
        uriMatcher.addURI("media", "*/video/media", 19);
        uriMatcher.addURI("media", "*/file", 17);
        ArrayMap<fue, Integer> arrayMap = this.b;
        arrayMap.put(t1l.f10180a, 0);
        arrayMap.put(t1l.b, 1);
        arrayMap.put(t1l.c, 2);
        arrayMap.put(t1l.d, 3);
        arrayMap.put(t1l.e, 4);
        arrayMap.put(t1l.f, 5);
        arrayMap.put(t1l.g, 6);
        arrayMap.put(t1l.h, 7);
        ArrayMap<fue, Integer> arrayMap2 = this.c;
        arrayMap2.put(t1l.i, 8);
        arrayMap.put(t1l.j, 9);
        arrayMap.put(t1l.k, 10);
        arrayMap.put(t1l.m, 11);
        arrayMap.put(t1l.n, 12);
        arrayMap.put(t1l.o, 13);
        arrayMap.put(t1l.p, 102);
        arrayMap.put(t1l.q, 104);
        arrayMap.put(t1l.G, 105);
        arrayMap.put(t1l.r, 106);
        arrayMap.put(t1l.t, 108);
        arrayMap.put(t1l.s, 107);
        arrayMap.put(t1l.u, 115);
        arrayMap.put(t1l.v, 102);
        arrayMap.put(t1l.w, 110);
        arrayMap.put(t1l.x, 111);
        arrayMap.put(t1l.y, 112);
        arrayMap.put(t1l.z, 113);
        arrayMap.put(t1l.A, 114);
        arrayMap.put(t1l.B, 110);
        arrayMap.put(t1l.C, 109);
        arrayMap.put(t1l.D, 102);
        arrayMap.put(t1l.E, 102);
        arrayMap.put(t1l.F, 142);
        arrayMap.put(t1l.T, 118);
        arrayMap.put(t1l.U, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_AC3));
        arrayMap.put(t1l.e0, 139);
        arrayMap.put(t1l.f0, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP));
        arrayMap.put(t1l.g0, 143);
        arrayMap.put(t1l.h0, 145);
        arrayMap.put(t1l.H, 119);
        arrayMap.put(t1l.L, 120);
        arrayMap.put(t1l.M, 121);
        arrayMap.put(t1l.N, 122);
        arrayMap.put(t1l.O, 123);
        arrayMap.put(t1l.P, 124);
        arrayMap.put(t1l.Q, 125);
        arrayMap.put(t1l.R, 126);
        arrayMap.put(t1l.S, 127);
        arrayMap.put(t1l.I, 128);
        arrayMap.put(t1l.J, 103);
        arrayMap.put(t1l.K, 103);
        arrayMap.put(t1l.V, 130);
        arrayMap.put(t1l.W, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL));
        arrayMap.put(t1l.X, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL));
        arrayMap.put(t1l.Y, Integer.valueOf((int) AIProtocol.PROTOCOL_VERSION_AIGC_EXP));
        arrayMap.put(t1l.Z, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_SPLICE_INFO));
        arrayMap.put(t1l.a0, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_E_AC3));
        arrayMap.put(t1l.b0, 136);
        arrayMap.put(t1l.c0, 137);
        arrayMap.put(t1l.d0, Integer.valueOf((int) TsExtractor.TS_STREAM_TYPE_DTS));
        fue fue = t1l.i0;
        arrayMap.put(fue, 14);
        fue fue2 = t1l.j0;
        arrayMap.put(fue2, 15);
        fue fue3 = t1l.k0;
        arrayMap.put(fue3, 16);
        arrayMap2.put(fue, 17);
        arrayMap2.put(fue2, 18);
        arrayMap2.put(fue3, 19);
        fue fue4 = t1l.l0;
        arrayMap.put(fue4, 20);
        arrayMap2.put(fue4, 21);
        fue fue5 = t1l.n0;
        arrayMap.put(fue5, 22);
        arrayMap2.put(fue5, 23);
        arrayMap2.put(t1l.p0, 24);
        arrayMap2.put(t1l.q0, 116);
        arrayMap2.put(t1l.r0, 25);
        arrayMap2.put(t1l.s0, 26);
        arrayMap.put(t1l.t0, 27);
        arrayMap.put(t1l.u0, 28);
        arrayMap.put(t1l.v0, 29);
        arrayMap2.put(t1l.w0, 87);
        arrayMap2.put(t1l.x0, 88);
        arrayMap.put(t1l.y0, 30);
        arrayMap2.put(t1l.z0, 31);
        arrayMap.put(t1l.A0, 32);
        arrayMap.put(t1l.B0, 33);
        arrayMap.put(t1l.C0, 34);
        arrayMap.put(t1l.D0, 35);
        arrayMap.put(t1l.E0, 36);
        arrayMap.put(t1l.F0, 37);
        arrayMap.put(t1l.G0, 38);
        arrayMap.put(t1l.H0, 39);
        arrayMap.put(t1l.I0, 40);
        arrayMap.put(t1l.J0, 41);
        arrayMap.put(t1l.K0, 42);
        fue fue6 = t1l.l1;
        arrayMap.put(fue6, 44);
        arrayMap.put(t1l.k1, 43);
        fue fue7 = t1l.m1;
        arrayMap.put(fue7, 45);
        fue fue8 = t1l.n1;
        arrayMap.put(fue8, 46);
        arrayMap2.put(fue6, 47);
        arrayMap2.put(fue7, 48);
        arrayMap2.put(fue8, 49);
        arrayMap.put(t1l.o1, 50);
        arrayMap.put(t1l.p1, 51);
        arrayMap.put(t1l.q1, 52);
        arrayMap.put(t1l.r1, 53);
        arrayMap.put(t1l.s1, 54);
        arrayMap.put(t1l.t1, 55);
        arrayMap.put(t1l.u1, 56);
        arrayMap.put(t1l.x1, 57);
        arrayMap.put(t1l.y1, 58);
        arrayMap.put(t1l.z1, 59);
        arrayMap.put(t1l.A1, 60);
        arrayMap.put(t1l.B1, 61);
        arrayMap.put(t1l.C1, 62);
        arrayMap.put(t1l.v1, 63);
        arrayMap.put(t1l.m0, 64);
        arrayMap.put(t1l.o0, 65);
        arrayMap.put(t1l.L0, 66);
        arrayMap.put(t1l.M0, 98);
        arrayMap.put(t1l.w1, 99);
        arrayMap2.put(t1l.N0, 67);
        arrayMap.put(t1l.O0, 68);
        arrayMap.put(t1l.P0, 69);
        arrayMap.put(t1l.Q0, 70);
        arrayMap.put(t1l.R0, 20);
        arrayMap.put(t1l.S0, 22);
        arrayMap.put(t1l.T0, 71);
        arrayMap.put(t1l.U0, 72);
        arrayMap.put(t1l.V0, 73);
        arrayMap.put(t1l.W0, 74);
        arrayMap.put(t1l.X0, 75);
        arrayMap.put(t1l.Y0, 76);
        arrayMap.put(t1l.a1, 101);
        fue fue9 = t1l.Z0;
        arrayMap.put(fue9, 100);
        arrayMap2.put(fue9, 100);
        arrayMap2.put(t1l.c1, 78);
        arrayMap2.put(t1l.d1, 79);
        arrayMap.put(t1l.e1, 80);
        arrayMap2.put(t1l.f1, 81);
        arrayMap2.put(t1l.g1, 82);
        arrayMap2.put(t1l.h1, 83);
        arrayMap2.put(t1l.i1, 84);
        arrayMap2.put(t1l.j1, 144);
        arrayMap.put(t1l.D1, 89);
        arrayMap.put(t1l.E1, 90);
        arrayMap.put(t1l.F1, 91);
        arrayMap.put(t1l.b1, 77);
        arrayMap.put(t1l.G1, 92);
        arrayMap.put(t1l.H1, 93);
        arrayMap.put(t1l.I1, 94);
        arrayMap.put(t1l.J1, 95);
        arrayMap2.put(t1l.K1, 96);
        arrayMap2.put(t1l.L1, 97);
        arrayMap2.put(uvb.q0, 85);
        arrayMap2.put(lxb.n0, 86);
        g();
    }

    public static fue h(int i, Uri uri) {
        String queryParameter = uri.getQueryParameter("mediaTypes");
        if (queryParameter != null) {
            try {
                int parseInt = Integer.parseInt(queryParameter);
                if ((parseInt & 3) != 0) {
                    i = parseInt;
                }
            } catch (NumberFormatException e) {
                kg8.K("LocalSource", "getMediaType, invalid type: ".concat(queryParameter), e);
            }
        }
        String queryParameter2 = uri.getQueryParameter("bucketId");
        if (queryParameter2 == null || TextUtils.isEmpty(queryParameter2)) {
            return null;
        }
        try {
            int parseInt2 = Integer.parseInt(queryParameter2);
            int i2 = i & 3;
            if (i2 == 1) {
                return t1l.j0.c(parseInt2);
            }
            if (i2 == 2) {
                return t1l.k0.c(parseInt2);
            }
            return t1l.i0.c(parseInt2);
        } catch (NumberFormatException e2) {
            kg8.K("LocalSource", "getAlbumPath, invalid bucket id: ".concat(queryParameter2), e2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r3.getCount() == 0) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.fue i(int r8, android.net.Uri r9) {
        /*
            java.lang.String r0 = "_id"
            long r1 = android.content.ContentUris.parseId(r9)
            r9 = 0
            java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: all -> 0x0065
            android.database.Cursor r3 = com.oplus.aiunit.vision.fwb.c(r3, r1)     // Catch: all -> 0x0065
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0019
            int r6 = r3.getCount()     // Catch: all -> 0x0062
            if (r6 != 0) goto L_0x002f
        L_0x0019:
            com.oplus.aiunit.vision.yfa.a(r3)     // Catch: all -> 0x0062
            com.oplus.gallery.business_lib.api.IMediaDBSyncDM r6 = com.oplus.aiunit.vision.e01.f()     // Catch: all -> 0x0062
            long[] r7 = new long[r4]     // Catch: all -> 0x0062
            r7[r5] = r1     // Catch: all -> 0x0062
            r6.m(r7)     // Catch: all -> 0x0062
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: all -> 0x0062
            android.database.Cursor r3 = com.oplus.aiunit.vision.fwb.c(r0, r1)     // Catch: all -> 0x0062
        L_0x002f:
            if (r3 == 0) goto L_0x0057
            boolean r0 = r3.moveToNext()     // Catch: all -> 0x0062
            if (r0 == 0) goto L_0x0057
            int r0 = r3.getInt(r5)     // Catch: all -> 0x0062
            if (r0 >= 0) goto L_0x0041
            com.oplus.aiunit.vision.yfa.a(r3)
            return r9
        L_0x0041:
            if (r4 != r8) goto L_0x004d
            com.oplus.aiunit.vision.fue r8 = com.oplus.aiunit.vision.uvb.q0     // Catch: all -> 0x0062
            com.oplus.aiunit.vision.fue r8 = r8.c(r0)     // Catch: all -> 0x0062
            com.oplus.aiunit.vision.yfa.a(r3)
            return r8
        L_0x004d:
            com.oplus.aiunit.vision.fue r8 = com.oplus.aiunit.vision.lxb.n0     // Catch: all -> 0x0062
            com.oplus.aiunit.vision.fue r8 = r8.c(r0)     // Catch: all -> 0x0062
            com.oplus.aiunit.vision.yfa.a(r3)
            return r8
        L_0x0057:
            com.oplus.aiunit.vision.yfa.a(r3)
            java.lang.String r8 = "LocalSource"
            java.lang.String r0 = "getItemPath, fail, cursor is null or empty"
            com.oplus.aiunit.vision.kg8.e(r8, r0, r9)
            return r9
        L_0x0062:
            r8 = move-exception
            r9 = r3
            goto L_0x0066
        L_0x0065:
            r8 = move-exception
        L_0x0066:
            com.oplus.aiunit.vision.yfa.a(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vwb.i(int, android.net.Uri):com.oplus.aiunit.vision.fue");
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        int b2 = this.d.b(fue);
        Context context = this.f12615a;
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 6:
            case 7:
                return new LocalAlbumSet(context, fue, false);
            case 3:
            case 4:
            case 5:
                return new LocalAlbumSet(context, fue, true);
            case 8:
                return new wke(context, fue);
            case 9:
                return new cyb(context, fue);
            case 10:
                return new etc(context, fue);
            case 11:
                return new t(context, fue);
            case 12:
                return new ehb(fue);
            case 13:
                return new kk5(context, fue);
            case 14:
            case 43:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(3, context, fue, false);
            case 15:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(1, context, fue, false);
            case 16:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(2, context, fue, false);
            case 17:
            case 47:
                return new r(3, context, fue);
            case 18:
            case 48:
                return new r(1, context, fue);
            case 19:
            case 49:
                return new r(2, context, fue);
            case 20:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(256, context, fue, false);
            case 21:
                return new r(256, context, fue);
            case 22:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(1024, context, fue, false);
            case 23:
                return new r(1024, context, fue);
            case 24:
                return new kl7(context, fue);
            case 25:
                return new nl7(context, fue);
            case 26:
                return new ql7(context, fue);
            case 27:
                return new il7(context);
            case 28:
                return new sl7(context);
            case 29:
                return new ml7(context);
            case 30:
                return new e(context, fue, false);
            case 31:
                return new hr2(context, fue);
            case 32:
                return new g(context, fue, false);
            case 33:
                return new j(context, fue, false);
            case 34:
                return new h(context, fue, false);
            case 35:
                return new f(context, fue);
            case 36:
                return new k(context, fue, false);
            case 37:
                return new m(context, fue, false);
            case 38:
                return new n(context, fue, false);
            case 39:
                return new i(context, fue);
            case 40:
                return new q(3, context, fue, false);
            case 41:
                return new q(1, context, fue, false);
            case 42:
                return new q(2, context, fue, false);
            case 44:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(3, context, fue, true);
            case 45:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(1, context, fue, true);
            case 46:
                return new com.oplus.gallery.business_lib.model.data.local.set.a(2, context, fue, true);
            case 50:
                return new e(context, fue, true);
            case 51:
                return new g(context, fue, true);
            case 52:
                return new j(context, fue, true);
            case 53:
                return new h(context, fue, true);
            case 54:
                return new k(context, fue, true);
            case 55:
                return new m(context, fue, true);
            case 56:
                return new n(context, fue, true);
            case 57:
                return new q(3, context, fue, true);
            case 58:
                return new q(1, context, fue, true);
            case 59:
                return new q(2, context, fue, true);
            case 60:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(3, context, fue, true);
            case 61:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(1, context, fue, true);
            case 62:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(2, context, fue, true);
            case 63:
                return new p(context, fue, true);
            case 64:
                return new q(256, context, fue, false);
            case 65:
                return new q(1024, context, fue, false);
            case 66:
                return new p(context, fue, false);
            case 67:
                return new ssc(context, fue);
            case 68:
                return new abm(3, context, fue);
            case 69:
                return new abm(1, context, fue);
            case 70:
                return new abm(2, context, fue);
            case 71:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(3, context, fue, false);
            case 72:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(1, context, fue, false);
            case 73:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(2, context, fue, false);
            case 74:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(256, context, fue, false);
            case 75:
                return new com.oplus.gallery.business_lib.model.data.local.set.b(1024, context, fue, false);
            case 76:
                return new xx4(context, fue);
            case 77:
                return new aim(fue, context, null);
            case 78:
                return new tkj(context, fue);
            case 79:
                return new ckj(context, fue);
            case 80:
                return new ikj(context, fue);
            case 81:
                return new byb(context, fue);
            case 82:
                return new g7c(context, fue);
            case 83:
                return new r6c(context, fue);
            case 84:
                return new ngb(context, fue);
            case 85:
                return new uvb(context, fue, false);
            case 86:
                return new lxb(context, fue, false);
            case 87:
                return new tqa(context, fue);
            case 88:
                return new qv7(context, fue);
            case 89:
                return new o(context, fue);
            case 90:
                return new s(context, fue, false);
            case 91:
                return new s(context, fue, true);
            case 92:
                return new c(3, context, fue, false);
            case 93:
                return new c(1, context, fue, false);
            case 94:
                return new c(3, context, fue, true);
            case 95:
                return new c(1, context, fue, true);
            case 96:
                return new v1o(context, fue);
            case 97:
                return new i2o(context, fue);
            case 98:
                return new l(context, fue, false);
            case 99:
                return new l(context, fue, true);
            case 100:
            case 101:
                return new l67(context, fue);
            case 102:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 115:
                return new kgd(fue);
            case 103:
                return new kp0(fue, false);
            case 109:
                return new kp0(fue, true);
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
                return new cle(context, fue);
            case 116:
                return new ll7(context, fue);
            case 117:
            case AIProtocol.PROTOCOL_VERSION_RECORD_SUMMARY:
            default:
                throw new IllegalArgumentException("createMediaObject bad path: " + fue);
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case TsExtractor.TS_STREAM_TYPE_AC3:
                return new vjk(fue);
            case 130:
            case AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL:
            case AIProtocol.PROTOCOL_VERSION_AIGC_SUMMARY_LOCAL:
            case AIProtocol.PROTOCOL_VERSION_AIGC_EXP:
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO:
            case TsExtractor.TS_STREAM_TYPE_E_AC3:
            case 136:
            case 137:
            case TsExtractor.TS_STREAM_TYPE_DTS:
            case 139:
                return new xoc(fue);
            case AIProtocol.PROTOCOL_VERSION_GLOBAL_DEP:
                return new k6h(fue);
            case 142:
                return new w3d(fue);
            case 143:
                return new l3c(fue);
            case 144:
                return new qel(fue);
            case 145:
                return new j66(fue);
        }
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final fue b(Uri uri, String str) {
        try {
            int match = this.g.match(uri);
            if (match == 16) {
                return h(3, uri);
            }
            if (match == 18) {
                return h(1, uri);
            }
            if (match == 19) {
                return h(2, uri);
            }
            if (match == 85) {
                return i(1, uri);
            }
            if (match != 86) {
                return null;
            }
            return i(2, uri);
        } catch (NumberFormatException e) {
            kg8.K("LocalSource", "uri: " + uri, e);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final fue c(fue fue) {
        Cursor cursor;
        MediaObject g = j45.g(fue);
        if (!(g instanceof qwb)) {
            return null;
        }
        int i = ((qwb) g).r;
        if (i == 0) {
            kg8.d("LocalSource", "getDefaultSetOf, bucket id is 0, load from db");
            String str = dg2.f3253a;
            String str2 = fue.b;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"bucket_id"};
                aVar.g = m65.G(1, "_id");
                aVar.h = new String[]{str2};
                aVar.m = new e93();
                cursor = (Cursor) aVar.b().a();
            } catch (Exception e) {
                kg8.o("BucketHelper", "getBucketIdByPath, error = ", e);
            }
            if (cursor == null || !cursor.moveToNext()) {
                if (cursor != null) {
                    cursor.close();
                }
                i = -1;
            } else {
                int i2 = cursor.getInt(0);
                cursor.close();
                i = i2;
            }
        }
        List<Integer> r = zb0.q().r(Integer.valueOf(i));
        if (!r.isEmpty()) {
            for (Integer num : r) {
                fue c = t1l.i0.c(num.intValue());
                Uri uri = j45.f5743a;
                Intrinsics.checkNotNullParameter(c, "path");
                if (c.f() != null) {
                    return c;
                }
            }
        }
        return t1l.i0.c(i);
    }

    @Override // com.oplus.aiunit.vision.ymc
    public final boolean d(fue fue) {
        if (fue == null) {
            return false;
        }
        int b2 = this.d.b(fue);
        if (b2 == 28 || b2 == 29 || b2 == 68 || b2 == 71 || b2 == 72 || b2 == 92 || b2 == 93) {
            return true;
        }
        switch (b2) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                return true;
            default:
                return false;
        }
    }
}
