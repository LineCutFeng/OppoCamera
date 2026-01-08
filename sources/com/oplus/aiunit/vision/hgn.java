package com.oplus.aiunit.vision;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.ExceptionsKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: VideoLabelListConfig.kt */
@SourceDebugExtension({"SMAP\nVideoLabelListConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoLabelListConfig.kt\ncom/oplus/gallery/framework/abilities/scan/label/VideoLabelListConfig\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,122:1\n66#2:123\n52#2,21:124\n66#2:145\n52#2,21:146\n*S KotlinDebug\n*F\n+ 1 VideoLabelListConfig.kt\ncom/oplus/gallery/framework/abilities/scan/label/VideoLabelListConfig\n*L\n53#1:123\n53#1:124,21\n61#1:145\n61#1:146,21\n*E\n"})
/* loaded from: classes9.dex */
public final class hgn extends rk {
    public static final hgn j;
    public static final ArrayList k = new ArrayList();
    public static final ArrayList l = new ArrayList();

    /* compiled from: VideoLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadDefaultConfig result:" + this.$this_apply;
        }
    }

    /* compiled from: VideoLabelListConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadRemoteConfig result:" + this.$this_apply;
        }
    }

    static {
        hgn hgn = new hgn();
        j = hgn;
        hgn.e();
    }

    public hgn() {
        super("app_gallery_video_label_lists_config", "default_video_label_lists_config.xml", "local_video_label_version");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "VideoLabelListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        Boolean bool;
        InputStream a2 = a();
        if (a2 == null) {
            return false;
        }
        Throwable th = null;
        try {
            boolean o = j.o(a2);
            kg8.i("VideoLabelListConfig", new a(o), 2);
            bool = Boolean.valueOf(o);
            try {
                a2.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                a2.close();
            } catch (Throwable th4) {
                ExceptionsKt.addSuppressed(th3, th4);
            }
            bool = null;
            th = th3;
        }
        if (th == null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        throw th;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        Boolean bool;
        ByteArrayInputStream b2 = b();
        if (b2 == null) {
            return false;
        }
        Throwable th = null;
        try {
            boolean o = j.o(b2);
            kg8.i("VideoLabelListConfig", new b(o), 2);
            bool = Boolean.valueOf(o);
            try {
                b2.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                b2.close();
            } catch (Throwable th4) {
                ExceptionsKt.addSuppressed(th3, th4);
            }
            bool = null;
            th = th3;
        }
        if (th == null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        throw th;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean m() {
        return true;
    }

    public final boolean o(InputStream inputStream) {
        if ((!k.isEmpty()) && (!l.isEmpty())) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            p(inputStream);
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return false;
            }
            kg8.K("VideoLabelListConfig", "checkConfig asset read ", c);
            return false;
        }
    }

    public final void p(InputStream inputStream) {
        long currentTimeMillis = System.currentTimeMillis();
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(inputStream, null);
        newPullParser.next();
        int eventType = newPullParser.getEventType();
        while (true) {
            ArrayList arrayList = l;
            ArrayList arrayList2 = k;
            if (eventType != 1) {
                String name = newPullParser.getName();
                if (eventType == 3 && Intrinsics.areEqual(name, "label")) {
                    String attributeValue = newPullParser.getAttributeValue(null, "id");
                    Intrinsics.checkNotNullExpressionValue(attributeValue, "getAttributeValue(...)");
                    int parseInt = Integer.parseInt(attributeValue);
                    newPullParser.getAttributeValue(null, "name");
                    String attributeValue2 = newPullParser.getAttributeValue(null, "reject");
                    Intrinsics.checkNotNullExpressionValue(attributeValue2, "getAttributeValue(...)");
                    int parseInt2 = Integer.parseInt(attributeValue2);
                    if (parseInt2 == 0 && !arrayList2.contains(Integer.valueOf(parseInt))) {
                        arrayList2.add(Integer.valueOf(parseInt));
                    } else if (parseInt2 == 1 && !arrayList.contains(Integer.valueOf(parseInt))) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
                eventType = newPullParser.next();
            } else {
                kg8.e("VideoLabelListConfig", "parseBlock listLabelWhite.size:" + arrayList2.size() + " listLabelBlack.size:" + arrayList.size() + " cost=" + (System.currentTimeMillis() - currentTimeMillis), null);
                return;
            }
        }
    }
}
