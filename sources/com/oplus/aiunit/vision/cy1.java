package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

/* compiled from: BaseUriItem.java */
/* loaded from: classes8.dex */
public abstract class cy1 extends qlc {
    public final boolean V;
    public final Uri W;
    public ec5 X;

    /* compiled from: BaseUriItem.java */
    /* loaded from: classes8.dex */
    public class a implements ecb<InputStream> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final InputStream e(fcb fcb) {
            cy1 cy1 = cy1.this;
            Uri uri = cy1.W;
            if (uri == null) {
                return null;
            }
            try {
                return cy1.c.getContentResolver().openInputStream(uri);
            } catch (Exception e) {
                kg8.l("BaseUriItem", 3, "getInputStream error", e);
                return null;
            }
        }
    }

    public cy1(Context context, fue fue, Uri uri, String str) {
        super(MediaObject.k());
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        this.c = context;
        int G = G();
        if (uri != null) {
            Uri uri2 = this.W;
            if (uri2 == null) {
                z = false;
            } else {
                z = BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri2.getScheme());
            }
            if (z) {
                String path = uri.getPath();
                String str3 = com.oplus.gallery.standard_lib.file.utils.a.f15554a;
                if (TextUtils.isEmpty(path)) {
                    z2 = false;
                } else {
                    if (!TextUtils.isEmpty(path)) {
                        Matcher matcher = com.oplus.gallery.standard_lib.file.utils.a.h.matcher(path);
                        if (matcher.matches()) {
                            str2 = matcher.group(1);
                            z2 = com.oplus.gallery.standard_lib.file.utils.a.n.contains(str2);
                        }
                    }
                    str2 = "";
                    z2 = com.oplus.gallery.standard_lib.file.utils.a.n.contains(str2);
                }
                if (z2) {
                    tt7 tt7 = new tt7(uri.getPath());
                    if (1 == G) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Boolean valueOf = Boolean.valueOf(z3);
                    Context context2 = this.c;
                    String f = tt7.f();
                    uri = wnc.i(context2, f, null, wnc.q(context2, valueOf, f));
                }
            }
        }
        this.W = uri;
        this.o = str;
        this.m = -1;
        this.V = false;
        if (uri != null) {
            String scheme = uri.getScheme();
            if ("content".equals(scheme) || "android.resource".equals(scheme) || BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(scheme)) {
                this.V = true;
                i0();
                InputStream g0 = g0();
                if (g0 == null) {
                    kg8.l("BaseUriItem", 3, "updateFileSize inputStream is null.", null);
                } else {
                    try {
                        try {
                            this.k = (long) g0.available();
                        } catch (Exception e) {
                            kg8.l("BaseUriItem", 3, "updateFileSize", e);
                        }
                    } finally {
                        yfa.a(g0);
                    }
                }
                if (h0()) {
                    j0();
                }
            }
        }
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qlc
    @SuppressLint({"getLastPathSegmentRisk"})
    public final String J() {
        Uri uri = this.W;
        if (uri == null) {
            return null;
        }
        return uri.getLastPathSegment();
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean S() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean W() {
        if (this.W != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        return this.W;
    }

    public final InputStream g0() {
        boolean j = s6o.j();
        Uri uri = this.W;
        if (j) {
            if (this.X == null) {
                this.X = tb5.b;
            }
            try {
                return (InputStream) this.X.h(new a()).get(4, TimeUnit.SECONDS);
            } catch (Exception e) {
                kg8.l("BaseUriItem", 3, "getInputStream: uri = " + uri, e);
                return null;
            }
        } else if (uri == null) {
            return null;
        } else {
            try {
                return this.c.getContentResolver().openInputStream(uri);
            } catch (Exception e2) {
                kg8.l("BaseUriItem", 3, "getInputStream error", e2);
                return null;
            }
        }
    }

    public boolean h0() {
        return false;
    }

    public abstract void i0();

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseUriItem{mUri=");
        sb.append(this.W);
        sb.append(", mFileSize=");
        sb.append(this.k);
        sb.append(", mRotation=");
        sb.append(this.q);
        sb.append(", mWidth=");
        sb.append(this.x);
        sb.append(", mHeight=");
        return kj1.a(sb, this.y, '}');
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String w() {
        Uri uri = this.W;
        if (uri == null) {
            return null;
        }
        return uri.getPath();
    }

    public void j0() {
    }

    public void k0(InputStream inputStream) {
    }
}
