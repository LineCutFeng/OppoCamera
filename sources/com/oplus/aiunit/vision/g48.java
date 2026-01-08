package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Xml;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ebi;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.function.Consumer;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: FolderNoteConfig.java */
/* loaded from: classes8.dex */
public final class g48 extends rk {
    public static final String[] p = {"bucket_id", "folder_path", "name_en", "name_ch", "name_tw", "custom_name", "rename_time"};
    public static volatile g48 q;
    public final Context j = zt4.f13129a;
    public final Hashtable<Long, a> k = new Hashtable<>();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public int n;
    public int o;

    /* compiled from: FolderNoteConfig.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4412a;
        public String b;
        public String c;
        public String d;
        public String e;
        public long f;

        public a(String str) {
            this.f4412a = str;
        }

        public final String a() {
            String str;
            if (xxb.j(zt4.f13129a)) {
                str = this.c;
            } else if (xxb.k(zt4.f13129a)) {
                str = this.d;
            } else {
                str = null;
            }
            if (str != null) {
                return str;
            }
            return this.b;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Note{mFolder='");
            sb.append(this.f4412a);
            sb.append("', mAppFixedNameDefault='");
            sb.append(this.b);
            sb.append("', mAppFixedNameZhrCN='");
            sb.append(this.c);
            sb.append("', mAppFixedNameZhrTW='");
            sb.append(this.d);
            sb.append("', mCustomName='");
            sb.append(gm5.f4648a.a(this.e));
            sb.append("', mRenameTime'");
            return mu7.a(sb, this.f, '}');
        }
    }

    public g48() {
        super("med_gallery_specifiedalbumname_list", "folder_note_config.xml", "specified_albumname_list_version");
        e();
    }

    public static g48 p() {
        if (q == null) {
            synchronized (g48.class) {
                if (q == null) {
                    q = new g48();
                }
            }
        }
        return q;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "FolderNoteConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final void d() {
        int i;
        super.d();
        String[] a2 = OplusEnvironment.a();
        StringBuilder sb = new StringBuilder();
        for (String str : a2) {
            sb.append(str);
        }
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(sb2)) {
            i = sb2.toLowerCase().hashCode();
        } else {
            i = 0;
        }
        this.n = i;
        this.o = PreferenceManager.getDefaultSharedPreferences(this.j).getInt("folder_note_root_path_prefix", 0);
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        return r(a());
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean g() {
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        Exception e;
        try {
            cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 2;
                aVar.b = 5;
                aVar.f = p;
                aVar.m = new e93();
                cursor = (Cursor) aVar.b().a();
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = cursor2;
        }
        try {
            if (cursor == null) {
                kg8.n("FolderNoteConfig", "loadSpecifiedAlbumNameList, query returns null!");
            } else {
                int count = cursor.getCount();
                kg8.B("FolderNoteConfig", "loadSpecifiedAlbumNameList, query cursor counts:" + count);
                if (count > 0) {
                    while (cursor.moveToNext()) {
                        long j = cursor.getLong(0);
                        a aVar2 = new a(cursor.getString(1));
                        aVar2.b = cursor.getString(2);
                        aVar2.c = cursor.getString(3);
                        aVar2.d = cursor.getString(4);
                        aVar2.e = cursor.getString(5);
                        aVar2.f = cursor.getLong(6);
                        this.k.put(Long.valueOf(j), aVar2);
                    }
                    yfa.a(cursor);
                    return true;
                }
            }
            yfa.a(cursor);
            return false;
        } catch (Exception e3) {
            e = e3;
            cursor2 = cursor;
            kg8.K("FolderNoteConfig", "loadSpecifiedAlbumNameList, query Exception: ", e);
            yfa.a(cursor2);
            return false;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(cursor);
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return r(b());
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean i() {
        boolean z;
        if (!super.i()) {
            return false;
        }
        int i = this.n;
        int i2 = this.o;
        if (i == i2 || i2 == 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.d("FolderNoteConfig", "isRootPathChange: result=true");
        }
        if (!z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final void l() {
        kg8.d("FolderNoteConfig", "resetLocalConfig");
        this.g = -1;
        n(-1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x011f A[RETURN] */
    @Override // com.oplus.aiunit.vision.rk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m() {
        /*
        // Method dump skipped, instructions count: 288
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g48.m():boolean");
    }

    public final String o(long j) {
        a aVar = this.k.get(Long.valueOf(j));
        if (aVar != null) {
            return aVar.e;
        }
        return null;
    }

    public final String q(long j) {
        a aVar = this.k.get(Long.valueOf(j));
        if (aVar == null) {
            return null;
        }
        String str = aVar.e;
        if (str != null) {
            return str;
        }
        return aVar.a();
    }

    /* JADX INFO: finally extract failed */
    public final boolean r(InputStream inputStream) {
        try {
            try {
                String[] a2 = OplusEnvironment.a();
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(inputStream, null);
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    if (2 == eventType) {
                        if (MapController.ITEM_LAYER_TAG.equals(newPullParser.getName())) {
                            s(newPullParser, a2);
                        }
                    }
                }
                yfa.a(inputStream);
                return true;
            } catch (Exception e) {
                kg8.d("FolderNoteConfig", "parseBlock, error: " + e);
                yfa.a(inputStream);
                return false;
            }
        } catch (Throwable th) {
            yfa.a(inputStream);
            throw th;
        }
    }

    public final void s(XmlPullParser xmlPullParser, String[] strArr) {
        HashMap hashMap = new HashMap();
        String attributeValue = xmlPullParser.getAttributeValue(null, "folder");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, BusinessConstants.AI_RECALL_RESOURCE_NOTE);
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "note-zh-rCN");
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "note-zh-rTW");
        for (String str : strArr) {
            ContentValues contentValues = new ContentValues();
            int e = com.oplus.gallery.standard_lib.file.utils.a.e(str + attributeValue);
            contentValues.put("bucket_id", Integer.valueOf(e));
            contentValues.put("folder_path", attributeValue);
            contentValues.put("name_en", attributeValue2);
            contentValues.put("name_ch", attributeValue3);
            contentValues.put("name_tw", attributeValue4);
            hashMap.put(Integer.valueOf(e), contentValues);
        }
        hashMap.keySet().forEach(new Consumer(hashMap) { // from class: com.oplus.aiunit.vision.f48
            public final /* synthetic */ HashMap b;

            {
                this.b = r2;
            }

            /* JADX WARNING: Removed duplicated region for block: B:23:0x00cf  */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x00dd  */
            @Override // java.util.function.Consumer
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void accept(java.lang.Object r14) {
                /*
                // Method dump skipped, instructions count: 236
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f48.accept(java.lang.Object):void");
            }
        });
    }

    public final void t(long j, long j2, @Nullable String str, String str2) {
        Hashtable<Long, a> hashtable = this.k;
        a aVar = hashtable.get(Long.valueOf(j));
        if (aVar == null) {
            aVar = new a(str2);
        }
        aVar.e = str;
        aVar.f = j2;
        hashtable.put(Long.valueOf(j), aVar);
    }
}
