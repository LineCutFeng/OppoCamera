package com.oplus.gallery.photo_page.viewmodel.track.producttracker.template;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hmm;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PictureTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate;", "Lcom/oplus/gallery/foundation/tracing/template/DcsSingleTrackTemplate;", "Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;", "pictureTrackEntry", "", "value", "<init>", "(Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/template/PictureTrackTemplate$a;Ljava/lang/String;)V", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class PictureTrackTemplate extends DcsSingleTrackTemplate {
    public final a c;
    public final String d;

    /* compiled from: PictureTrackTemplate.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f14648a;
        public final qlc b;
        public final String c;
        public final String d;

        public a(String str, qlc qlc, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str3, "trackWindowState");
            this.f14648a = str;
            this.b = qlc;
            this.c = str2;
            this.d = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14648a, aVar.f14648a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3 = 0;
            String str = this.f14648a;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = i * 31;
            qlc qlc = this.b;
            if (qlc == null) {
                i2 = 0;
            } else {
                i2 = qlc.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            String str2 = this.c;
            if (str2 != null) {
                i3 = str2.hashCode();
            }
            return this.d.hashCode() + ((i5 + i3) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PictureTrackEntry(trackBackTitle=");
            sb.append(this.f14648a);
            sb.append(", trackMediaItem=");
            sb.append(this.b);
            sb.append(", trackCallPage=");
            sb.append(this.c);
            sb.append(", trackWindowState=");
            return q15.a(sb, this.d, ')');
        }
    }

    public PictureTrackTemplate(a aVar, String str) {
        Intrinsics.checkNotNullParameter(aVar, "pictureTrackEntry");
        this.c = aVar;
        this.d = str;
    }

    @Override // com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate
    public final hmm a(String str, String str2, String str3, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "trackId");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, TrackHelper.KEY_ENTRY);
        hmm a2 = super.a(str, str2, str3, map);
        qlc qlc = this.c.b;
        if (qlc != null) {
            b(qlc, a2.c);
        }
        return a2;
    }

    public abstract void b(qlc qlc, Map map);
}
