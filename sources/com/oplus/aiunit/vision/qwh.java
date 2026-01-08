package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyAuthorizingAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nPrivacyAuthorizingAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyAuthorizingAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/authorizing/PrivacyAuthorizingAbilityImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n1855#2,2:204\n1855#2,2:206\n1855#2,2:208\n1855#2,2:210\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 PrivacyAuthorizingAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/authorizing/PrivacyAuthorizingAbilityImpl\n*L\n107#1:204,2\n113#1:206,2\n116#1:208,2\n128#1:210,2\n133#1:212,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qwh extends fl implements bja {
    public static final List<String> d = CollectionsKt.listOf((Object[]) new String[]{"authorize_request_server_update_and_download", "authorize_cloud_editor", "authorize_location_resolve", "authorize_ai_repair", "authorize_ai_id_photo", "authorize_get_usual_location", "authorize_share_album", "authorize_enhance_text", "authorize_text_ocr_service", "authorize_cloud_sync", "authorize_aihd", "authorize_ai_graffiti", "authorize_ai_deglare"});
    public static final List<String> e = CollectionsKt.listOf((Object[]) new String[]{"authorize_face_scan", "authorize_travel_scan", "authorize_gallery_map"});
    public final qwh b = this;
    public m7a c;

    @Override // com.oplus.aiunit.vision.bja
    public final Boolean A1(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return Boolean.valueOf(tcd.a(str, false));
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void C1() {
        for (String str : d) {
            tcd.d(Boolean.TRUE, str);
        }
    }

    @Override // com.oplus.aiunit.vision.bja
    public final Boolean F5() {
        for (String str : d) {
            if (tcd.a(str, false)) {
                return Boolean.TRUE;
            }
        }
        for (String str2 : e) {
            if (tcd.a(str2, false)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void K6(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (d.contains(str) || e.contains(str)) {
            tcd.d(Boolean.FALSE, str);
        }
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void R0() {
        ynm.c(kom.b, "2006023001", "2006023", null, false, u2i.INSTANCE, 12);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void R1(Context context, dn9 dn9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        String[] strArr = tcd.f10289a;
        et4.b(context, dn9);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final Integer S1() {
        Integer d4;
        m7a m7a = this.c;
        if (m7a == null || (d4 = m7a.d4(-1, "privacy_statement_version")) == null) {
            return -1;
        }
        return d4;
    }

    @Override // com.oplus.aiunit.vision.bja
    public final Integer U7() {
        return Integer.valueOf((int) GalleryProvider.VERSION_1305);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final Boolean b3() {
        boolean z;
        Integer d4;
        m7a m7a = this.c;
        int i = -1;
        if (!(m7a == null || (d4 = m7a.d4(-1, "privacy_statement_version")) == null)) {
            i = d4.intValue();
        }
        if (U7().intValue() > i) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void g4() {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(U7().intValue(), "privacy_statement_version");
        }
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void i4(int i) {
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.z1(i, "privacy_statement_version");
        }
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void k4() {
        ynm.c(kom.b, "2006023001", "2006023", null, false, v2i.INSTANCE, 12);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void l2() {
        ynm.c(kom.b, "2006023004", "2006023", null, false, w2i.INSTANCE, 12);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void r8(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (d.contains(str) || e.contains(str)) {
            tcd.d(Boolean.TRUE, str);
        }
        Intrinsics.checkNotNullParameter(str, "functionType");
        ynm.c(kom.b, "2006023002", "2006023", null, false, new t2i(str), 12);
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        m7a m7a = this.c;
        if (m7a != null) {
            m7a.close();
        }
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void s0() {
        for (String str : d) {
            tcd.d(Boolean.FALSE, str);
        }
        for (String str2 : e) {
            tcd.d(Boolean.FALSE, str2);
        }
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void u8(Context context, String str, dn9 dn9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "privacyType");
        Intrinsics.checkNotNullParameter(dn9, "observer");
        tcd.c(context, str, dn9);
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void v7(boolean z) {
        tcd.d(Boolean.valueOf(z), "authorization_reconfirmed");
    }

    @Override // com.oplus.aiunit.vision.bja
    public final void w8() {
        ynm.c(kom.b, "2006023004", "2006023", null, false, x2i.INSTANCE, 12);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
