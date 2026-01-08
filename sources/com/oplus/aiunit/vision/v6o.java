package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.HashMap;
import java.util.regex.Pattern;

/* compiled from: XMPSchemaRegistryImpl.java */
/* loaded from: classes.dex */
public final class v6o {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f11116a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Pattern d = Pattern.compile("[/*?\\[\\]]");

    /* compiled from: XMPSchemaRegistryImpl.java */
    /* loaded from: classes.dex */
    public class a implements e6o {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f11117a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ lo0 d;

        public a(String str, String str2, String str3, lo0 lo0) {
            this.f11117a = str;
            this.b = str2;
            this.c = str3;
            this.d = lo0;
        }

        @Override // com.oplus.aiunit.vision.e6o
        public final String a() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.e6o
        public final lo0 b() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.e6o
        public final String c() {
            return this.f11117a;
        }

        @Override // com.oplus.aiunit.vision.e6o
        public final String d() {
            return this.b;
        }

        public final String toString() {
            return this.b + this.c + " NS(" + this.f11117a + "), FORM (" + this.d + ")";
        }
    }

    public v6o() {
        try {
            f();
            e();
        } catch (XMPException unused) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    public final synchronized String a(String str) {
        return (String) this.f11116a.get(str);
    }

    public final synchronized String b(String str) {
        if (str != null) {
            if (!str.endsWith(EventType.EventAssociationExtra.JOINT)) {
                str = str.concat(EventType.EventAssociationExtra.JOINT);
            }
        }
        return (String) this.b.get(str);
    }

    public final synchronized void c(String str, String str2, String str3, String str4, lo0 lo0) {
        lo0 lo02;
        bse.c(str);
        bse.b(str2);
        bse.c(str3);
        bse.b(str4);
        if (lo0 != null) {
            lo02 = new lo0(su2.j(new n7i(lo0.f11278a), null).f11278a);
        } else {
            lo02 = new lo0();
        }
        if (this.d.matcher(str2).find() || this.d.matcher(str4).find()) {
            throw new XMPException("Alias and actual property names must be simple", 102);
        }
        String a2 = a(str);
        String a3 = a(str3);
        if (a2 == null) {
            throw new XMPException("Alias namespace is not registered", 101);
        } else if (a3 != null) {
            String concat = a2.concat(str2);
            if (this.c.containsKey(concat)) {
                throw new XMPException("Alias is already existing", 4);
            } else if (!this.c.containsKey(a3.concat(str4))) {
                this.c.put(concat, new a(str3, a3, str4, lo02));
            } else {
                throw new XMPException("Actual property is already an alias, use the base property", 4);
            }
        } else {
            throw new XMPException("Actual namespace is not registered", 101);
        }
    }

    public final synchronized String d(String str, String str2) {
        bse.c(str);
        if (str2 == null || str2.length() == 0) {
            throw new XMPException("Empty prefix", 4);
        }
        if (str2.charAt(str2.length() - 1) != ':') {
            str2 = str2.concat(EventType.EventAssociationExtra.JOINT);
        }
        if (p9n.d(str2.substring(0, str2.length() - 1))) {
            String str3 = (String) this.f11116a.get(str);
            String str4 = (String) this.b.get(str2);
            if (str3 != null) {
                return str3;
            }
            if (str4 != null) {
                String str5 = str2;
                int i = 1;
                while (this.b.containsKey(str5)) {
                    str5 = str2.substring(0, str2.length() - 1) + "_" + i + "_:";
                    i++;
                }
                str2 = str5;
            }
            this.b.put(str2, str);
            this.f11116a.put(str, str2);
            return str2;
        }
        throw new XMPException("The prefix is a bad XML name", 201);
    }

    public final void e() {
        lo0 lo0 = new lo0();
        lo0.e(1536, true);
        lo0 lo02 = new lo0();
        lo02.e(7680, true);
        c("http://ns.adobe.com/xap/1.0/", "Author", "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, lo0);
        c("http://ns.adobe.com/xap/1.0/", "Authors", "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, null);
        c("http://ns.adobe.com/xap/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", null);
        c("http://ns.adobe.com/xap/1.0/", "Format", "http://purl.org/dc/elements/1.1/", "format", null);
        c("http://ns.adobe.com/xap/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        c("http://ns.adobe.com/xap/1.0/", "Locale", "http://purl.org/dc/elements/1.1/", "language", null);
        c("http://ns.adobe.com/xap/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", null);
        c("http://ns.adobe.com/xap/1.0/rights/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", null);
        c("http://ns.adobe.com/pdf/1.3/", "Author", "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, lo0);
        c("http://ns.adobe.com/pdf/1.3/", "BaseURL", "http://ns.adobe.com/xap/1.0/", "BaseURL", null);
        c("http://ns.adobe.com/pdf/1.3/", "CreationDate", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        c("http://ns.adobe.com/pdf/1.3/", "Creator", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        c("http://ns.adobe.com/pdf/1.3/", "ModDate", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        c("http://ns.adobe.com/pdf/1.3/", "Subject", "http://purl.org/dc/elements/1.1/", "description", lo02);
        c("http://ns.adobe.com/pdf/1.3/", "Title", "http://purl.org/dc/elements/1.1/", "title", lo02);
        c("http://ns.adobe.com/photoshop/1.0/", "Author", "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, lo0);
        c("http://ns.adobe.com/photoshop/1.0/", "Caption", "http://purl.org/dc/elements/1.1/", "description", lo02);
        c("http://ns.adobe.com/photoshop/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", lo02);
        c("http://ns.adobe.com/photoshop/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        c("http://ns.adobe.com/photoshop/1.0/", "Marked", "http://ns.adobe.com/xap/1.0/rights/", "Marked", null);
        c("http://ns.adobe.com/photoshop/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", lo02);
        c("http://ns.adobe.com/photoshop/1.0/", "WebStatement", "http://ns.adobe.com/xap/1.0/rights/", "WebStatement", null);
        c("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_ARTIST, "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, lo0);
        c("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", null);
        c("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_DATETIME, "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        c("http://ns.adobe.com/exif/1.0/", ExifInterface.TAG_DATETIME_DIGITIZED, "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        c("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_IMAGE_DESCRIPTION, "http://purl.org/dc/elements/1.1/", "description", null);
        c("http://ns.adobe.com/tiff/1.0/", ExifInterface.TAG_SOFTWARE, "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        c("http://ns.adobe.com/png/1.0/", "Author", "http://purl.org/dc/elements/1.1/", PluginConfig.XML_ATTR_CREATOR, lo0);
        c("http://ns.adobe.com/png/1.0/", ExifInterface.TAG_COPYRIGHT, "http://purl.org/dc/elements/1.1/", "rights", lo02);
        c("http://ns.adobe.com/png/1.0/", "CreationTime", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        c("http://ns.adobe.com/png/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", lo02);
        c("http://ns.adobe.com/png/1.0/", "ModificationTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        c("http://ns.adobe.com/png/1.0/", ExifInterface.TAG_SOFTWARE, "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        c("http://ns.adobe.com/png/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", lo02);
    }

    public final void f() {
        d("http://www.w3.org/XML/1998/namespace", "xml");
        d("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "rdf");
        d("http://purl.org/dc/elements/1.1/", "dc");
        d("http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/", "Iptc4xmpCore");
        d("http://iptc.org/std/Iptc4xmpExt/2008-02-29/", "Iptc4xmpExt");
        d("http://ns.adobe.com/DICOM/", "DICOM");
        d("http://ns.useplus.org/ldf/xmp/1.0/", "plus");
        d("adobe:ns:meta/", "x");
        d("http://ns.adobe.com/iX/1.0/", "iX");
        d("http://ns.adobe.com/xap/1.0/", "xmp");
        d("http://ns.adobe.com/xap/1.0/rights/", "xmpRights");
        d("http://ns.adobe.com/xap/1.0/mm/", "xmpMM");
        d("http://ns.adobe.com/xap/1.0/bj/", "xmpBJ");
        d("http://ns.adobe.com/xmp/note/", "xmpNote");
        d("http://ns.adobe.com/pdf/1.3/", "pdf");
        d("http://ns.adobe.com/pdfx/1.3/", "pdfx");
        d("http://www.npes.org/pdfx/ns/id/", "pdfxid");
        d("http://www.aiim.org/pdfa/ns/schema#", "pdfaSchema");
        d("http://www.aiim.org/pdfa/ns/property#", "pdfaProperty");
        d("http://www.aiim.org/pdfa/ns/type#", "pdfaType");
        d("http://www.aiim.org/pdfa/ns/field#", "pdfaField");
        d("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
        d("http://www.aiim.org/pdfa/ns/extension/", "pdfaExtension");
        d("http://ns.adobe.com/photoshop/1.0/", "photoshop");
        d("http://ns.adobe.com/album/1.0/", FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        d("http://ns.adobe.com/exif/1.0/", "exif");
        d("http://cipa.jp/exif/1.0/", "exifEX");
        d("http://ns.adobe.com/exif/1.0/aux/", "aux");
        d("http://ns.adobe.com/tiff/1.0/", "tiff");
        d("http://ns.adobe.com/png/1.0/", NveEffectUtil.FILTER_PNG_SUFFIX);
        d("http://ns.adobe.com/jpeg/1.0/", "jpeg");
        d("http://ns.adobe.com/jp2k/1.0/", "jp2k");
        d("http://ns.adobe.com/camera-raw-settings/1.0/", "crs");
        d("http://ns.adobe.com/StockPhoto/1.0/", "bmsp");
        d("http://ns.adobe.com/creatorAtom/1.0/", "creatorAtom");
        d("http://ns.adobe.com/asf/1.0/", "asf");
        d("http://ns.adobe.com/xmp/wav/1.0/", "wav");
        d("http://ns.adobe.com/bwf/bext/1.0/", "bext");
        d("http://ns.adobe.com/riff/info/", "riffinfo");
        d("http://ns.adobe.com/xmp/1.0/Script/", "xmpScript");
        d("http://ns.adobe.com/TransformXMP/", "txmp");
        d("http://ns.adobe.com/swf/1.0/", "swf");
        d("http://ns.adobe.com/ccv/1.0/", "ccv");
        d("http://ns.adobe.com/xmp/1.0/DynamicMedia/", "xmpDM");
        d("http://ns.adobe.com/xmp/transient/1.0/", "xmpx");
        d("http://ns.adobe.com/xap/1.0/t/", "xmpT");
        d("http://ns.adobe.com/xap/1.0/t/pg/", "xmpTPg");
        d("http://ns.adobe.com/xap/1.0/g/", "xmpG");
        d("http://ns.adobe.com/xap/1.0/g/img/", "xmpGImg");
        d("http://ns.adobe.com/xap/1.0/sType/Font#", "stFnt");
        d("http://ns.adobe.com/xap/1.0/sType/Dimensions#", "stDim");
        d("http://ns.adobe.com/xap/1.0/sType/ResourceEvent#", "stEvt");
        d("http://ns.adobe.com/xap/1.0/sType/ResourceRef#", "stRef");
        d("http://ns.adobe.com/xap/1.0/sType/Version#", "stVer");
        d("http://ns.adobe.com/xap/1.0/sType/Job#", "stJob");
        d("http://ns.adobe.com/xap/1.0/sType/ManifestItem#", "stMfs");
        d("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq");
    }
}
