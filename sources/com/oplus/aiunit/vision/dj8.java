package com.oplus.aiunit.vision;

import android.util.Xml;
import com.oplus.aiunit.vision.ht8;
import java.io.InputStream;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: GalleryCommonListConfig.java */
/* loaded from: classes8.dex */
public final class dj8 extends rk {
    public static volatile dj8 n;
    public b j = new b();
    public a l = new a();
    public c k = new c();
    public pie m = pie.a();

    /* compiled from: GalleryCommonListConfig.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f3299a;
    }

    /* compiled from: GalleryCommonListConfig.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f3300a = 0;
        public int b = 0;
        public int c = 0;

        public final String toString() {
            StringBuilder sb = new StringBuilder("ComponentConfig{mFaceComponentVersionInRomUpdate=");
            sb.append(this.f3300a);
            sb.append(", mLabelComponentVersionInRomUpdate=");
            sb.append(this.b);
            sb.append(", mLabelListVersionInRomUpdate=");
            return kj1.a(sb, this.c, '}');
        }
    }

    /* compiled from: GalleryCommonListConfig.java */
    /* loaded from: classes8.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public float f3301a;
        public float b;
        public float c;
        public float d;
        public int e;

        public final String toString() {
            StringBuilder sb = new StringBuilder("SlimRemindConfig{mMemLowThreshold=");
            sb.append(this.f3301a);
            sb.append(", mMemVeryLowThreshold=");
            sb.append(this.b);
            sb.append(", mImageSpaceHighThreshold=");
            sb.append(this.c);
            sb.append(", mImageSpaceVeryHighThreshold=");
            sb.append(this.d);
            sb.append(", mRemindTimeSpace=");
            return kj1.a(sb, this.e, '}');
        }
    }

    public dj8() {
        super("gallery_common_config_list", "default_gallery_common_list_config.xml", "");
        e();
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "GalleryCommonListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        return o(a());
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return o(b());
    }

    public final boolean o(InputStream inputStream) {
        ht8.a aVar;
        try {
            aVar = new ht8.a();
            ArrayList arrayList = new ArrayList();
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setInput(inputStream, null);
            newPullParser.nextTag();
            int eventType = newPullParser.getEventType();
            while (true) {
                char c2 = 1;
                if (eventType == 1) {
                    return true;
                }
                if (2 == eventType) {
                    String name = newPullParser.getName();
                    switch (name.hashCode()) {
                        case -2084603409:
                            if (name.equals("target_size")) {
                                c2 = 11;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -2082625781:
                            if (name.equals("label_component_version")) {
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1739648410:
                            if (name.equals("threshold_long_side")) {
                                c2 = '\f';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1555000629:
                            if (name.equals("image_space_high_threshold")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -987401143:
                            if (name.equals("ratio_middle")) {
                                c2 = 15;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -928074513:
                            if (name.equals("slim_size_threshold")) {
                                c2 = 23;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -909854041:
                            if (name.equals("force_slim_battery_small")) {
                                c2 = 21;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -757553010:
                            if (name.equals("remind_time_space")) {
                                c2 = '\b';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -748293983:
                            if (name.equals("mem_very_low_threshold")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -554475896:
                            if (name.equals("threshold_big_image")) {
                                c2 = 14;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -514226090:
                            if (name.equals("mem_low_threshold")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -499347570:
                            if (name.equals("threshold_short_side")) {
                                c2 = '\r';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -255483630:
                            if (name.equals("super_low_mem_threshold")) {
                                c2 = 24;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -171651678:
                            if (name.equals("label_list_version")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -151760961:
                            if (name.equals("auto_slim_page_size")) {
                                c2 = 22;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -115006108:
                            if (name.equals("aspect_ratio")) {
                                c2 = '\n';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -41186656:
                            if (name.equals("force_slim_battery_big")) {
                                c2 = 20;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 135332611:
                            if (name.equals("force_slim_page_size")) {
                                c2 = 18;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 224311672:
                            if (name.equals("festival")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 345243340:
                            if (name.equals("ratio_big")) {
                                c2 = 16;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 432143770:
                            if (name.equals("image_space_very_high_threshold")) {
                                c2 = 7;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 622717455:
                            if (name.equals("force_slim_threshold_time")) {
                                c2 = 17;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1002866660:
                            if (name.equals("force_slim_capacity_limit")) {
                                c2 = 19;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1544050228:
                            if (name.equals("face_component_version")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1657955086:
                            if (name.equals("cloud_sync_remind_dialog_batch_delete_num")) {
                                c2 = '\t';
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            this.j.f3300a = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 1:
                            this.j.b = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 2:
                            this.j.c = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 3:
                            arrayList.add(newPullParser.nextText());
                            continue;
                        case 4:
                            this.k.f3301a = Float.parseFloat(newPullParser.nextText());
                            continue;
                        case 5:
                            this.k.b = Float.parseFloat(newPullParser.nextText());
                            continue;
                        case 6:
                            this.k.c = Float.parseFloat(newPullParser.nextText());
                            continue;
                        case 7:
                            this.k.d = Float.parseFloat(newPullParser.nextText());
                            continue;
                        case '\b':
                            this.k.e = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case '\t':
                            this.l.f3299a = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case '\n':
                            aVar.f5220a = Float.parseFloat(newPullParser.nextText());
                            continue;
                        case 11:
                            aVar.b = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case '\f':
                            aVar.c = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case '\r':
                            aVar.d = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 14:
                            aVar.e = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 15:
                            aVar.f = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 16:
                            aVar.g = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 17:
                            aVar.h = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 18:
                            aVar.i = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 19:
                            aVar.j = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 20:
                            aVar.k = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 21:
                            aVar.l = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 22:
                            aVar.m = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 23:
                            aVar.n = Integer.parseInt(newPullParser.nextText());
                            continue;
                        case 24:
                            aVar.o = Float.parseFloat(newPullParser.nextText());
                            continue;
                        default:
                            this.m.d(newPullParser);
                            continue;
                    }
                }
                eventType = newPullParser.next();
            }
        } catch (Exception e) {
            kg8.K("GalleryCommonListConfig", "parseConfigValueFromXml, Exception is " + e, null);
            return false;
        } finally {
            yfa.a(inputStream);
            ht8.a().c(aVar);
        }
    }
}
